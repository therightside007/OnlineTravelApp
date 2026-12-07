package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Setting;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/setting")
public class SettingController {

    private final MongoSupport mongo;

    public SettingController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.findOne(Setting.class, new Query());
    }

    @PostMapping
    public Object update(@RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            Setting existing = mongo.findOne(Setting.class, new Query());
            if (existing == null) {
                mongo.create(Setting.class, data);
            } else {
                mongo.patch(Setting.class, existing.id, data);
            }
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
