package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Country;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/countries")
public class CountryController {

    private final MongoSupport mongo;

    public CountryController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch(@RequestParam(required = false) String search) {
        Query query = Query.query(Criteria.where("name").regex(CrmSupport.regExp(search), "i"))
                .with(Sort.by(Sort.Direction.ASC, "name"));
        return mongo.find(Country.class, query);
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        return mongo.findById(Country.class, id);
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            Country exist = mongo.findOne(Country.class, Query.query(new Criteria().orOperator(
                    Criteria.where("name").is(data.get("name")),
                    Criteria.where("abbreviation").is(data.get("abbreviation")))));
            if (exist == null) {
                mongo.create(Country.class, data);
                return Responses.ok("Successfully created.");
            }
            return Responses.fail("The country already exists.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    public Object updateStatus(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = new java.util.LinkedHashMap<>();
            data.put("status", CrmSupport.body(body).get("status"));
            CrmSupport.patch(mongo, Country.class, id, data);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            Country exist = mongo.findOne(Country.class, Query.query(new Criteria().andOperator(
                    Criteria.where("_id").ne(new ObjectId(id)),
                    new Criteria().orOperator(
                            Criteria.where("name").is(data.get("name")),
                            Criteria.where("abbreviation").is(data.get("abbreviation"))))));
            if (exist == null) {
                CrmSupport.patch(mongo, Country.class, id, data);
                return Responses.ok("Successfully updated.");
            }
            return Responses.fail("The country already exists.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            mongo.deleteById(Country.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
