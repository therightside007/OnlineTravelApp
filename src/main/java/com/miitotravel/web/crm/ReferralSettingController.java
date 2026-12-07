package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.ReferralSetting;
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
@RequestMapping("/api/v1/crms/referral-settings")
public class ReferralSettingController {

    private final MongoSupport mongo;

    public ReferralSettingController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(ReferralSetting.class);
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        return mongo.findById(ReferralSetting.class, id);
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            ReferralSetting exist = mongo.findOne(
                    ReferralSetting.class, Query.query(Criteria.where("country").is(data.get("country"))));
            if (exist != null) {
                return Responses.fail("The setting already exists.");
            }
            mongo.create(ReferralSetting.class, data);
            return Responses.ok("Successfully created.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            ReferralSetting exist = mongo.findOne(ReferralSetting.class, Query.query(new Criteria().andOperator(
                    Criteria.where("_id").ne(new ObjectId(id)),
                    Criteria.where("country").is(data.get("country")))));
            if (exist != null) {
                return Responses.fail("The setting already exists.");
            }
            CrmSupport.patch(mongo, ReferralSetting.class, id, data);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            mongo.deleteById(ReferralSetting.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
