package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Notification;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/notifications")
public class NotificationController {

    private final MongoSupport mongo;

    public NotificationController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch(@RequestParam(required = false) String userId) {
        Query query = Query.query(Criteria.where("receiver").is(CrmSupport.oid(userId)).and("isRead").is(false))
                .with(Sort.by(Sort.Direction.DESC, "createdAt"))
                .limit(20);
        return mongo.populateAll(mongo.find(Notification.class, query), "sender");
    }

    @PutMapping("/{id}/read-all")
    public Object setReadAll(@PathVariable String id) {
        try {
            mongo.template().updateMulti(
                    Query.query(Criteria.where("receiver").is(CrmSupport.oid(id))),
                    CrmSupport.touch(Notification.class, new Update().set("isRead", true)),
                    Notification.class);
            return Responses.of("status", true);
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, Notification.class, id, body);
            return Responses.of("status", true);
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
