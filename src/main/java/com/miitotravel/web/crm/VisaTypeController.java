package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.VisaType;
import com.miitotravel.service.crm.CrmSupport;
import java.util.LinkedHashMap;
import java.util.Map;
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
@RequestMapping("/api/v1/crms/visa-types")
public class VisaTypeController {

    private final MongoSupport mongo;

    public VisaTypeController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.populateAll(
                mongo.find(VisaType.class, Query.query(Criteria.where("status").is(true))), "stay_duration");
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            mongo.create(VisaType.class, CrmSupport.body(body));
            return Responses.ok("Successfully created.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, VisaType.class, id, body);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("status", false);
            CrmSupport.patch(mongo, VisaType.class, id, data);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
