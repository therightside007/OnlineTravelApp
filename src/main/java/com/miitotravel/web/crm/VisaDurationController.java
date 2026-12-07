package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.AgentVisaPrice;
import com.miitotravel.domain.Application;
import com.miitotravel.domain.VisaDuration;
import com.miitotravel.domain.VisaPrice;
import com.miitotravel.domain.VisaType;
import com.miitotravel.service.crm.CrmSupport;
import java.util.List;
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
@RequestMapping("/api/v1/crms/visa-durations")
public class VisaDurationController {

    private final MongoSupport mongo;

    public VisaDurationController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(VisaDuration.class);
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            mongo.create(VisaDuration.class, CrmSupport.body(body));
            return Responses.ok("Successfully created.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, VisaDuration.class, id, body);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            ObjectId durationId = new ObjectId(id);
            List<VisaType> visaTypes = mongo.find(
                    VisaType.class, Query.query(Criteria.where("stay_duration").is(durationId)));
            for (VisaType visaType : visaTypes) {
                ObjectId typeId = new ObjectId(visaType.id);
                mongo.template().remove(
                        Query.query(Criteria.where("persons.visaType").is(typeId)), Application.class);
                mongo.template().remove(Query.query(Criteria.where("visaType").is(typeId)), VisaPrice.class);
                mongo.template().remove(Query.query(Criteria.where("visaType").is(typeId)), AgentVisaPrice.class);
            }
            mongo.template().remove(Query.query(Criteria.where("stay_duration").is(durationId)), VisaType.class);
            mongo.deleteById(VisaDuration.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
