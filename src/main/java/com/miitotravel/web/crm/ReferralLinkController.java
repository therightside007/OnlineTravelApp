package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.ReferralLink;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/referral-links")
public class ReferralLinkController {

    private final MongoSupport mongo;

    public ReferralLinkController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(ReferralLink.class);
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        return mongo.findById(ReferralLink.class, id);
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, ReferralLink.class, id, body);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
