package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Application;
import com.miitotravel.domain.Occupation;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/occupations")
public class OccupationController {

    private final MongoSupport mongo;

    public OccupationController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(Occupation.class);
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            mongo.create(Occupation.class, CrmSupport.body(body));
            return Responses.ok("Successfully created.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, Occupation.class, id, body);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            mongo.template().remove(
                    Query.query(Criteria.where("persons.occupation").is(new ObjectId(id))), Application.class);
            mongo.deleteById(Occupation.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
