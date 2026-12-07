package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Contact;
import com.miitotravel.service.crm.CrmSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bson.Document;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/contacts")
public class ContactController {

    private final MongoSupport mongo;

    public ContactController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch(@RequestParam(required = false) String search) {
        String pattern = CrmSupport.regExp(search);
        Document regex = new Document("$regex", pattern).append("$options", "i");
        List<Document> pipeline = List.of(
                new Document("$lookup", new Document("from", "replycontacts")
                        .append("localField", "_id")
                        .append("foreignField", "contact")
                        .append("as", "replyContacts")
                        .append("pipeline", List.of(new Document("$lookup", new Document("from", "users")
                                .append("localField", "admin")
                                .append("foreignField", "_id")
                                .append("as", "users"))))),
                new Document("$match", new Document("$or", List.of(
                        new Document("subject", regex),
                        new Document("message", new Document("$regex", pattern).append("$options", "i"))))),
                new Document("$sort", new Document("createdAt", -1)));
        return CrmSupport.aggregate(mongo.template(), "contacts", pipeline);
    }

    @GetMapping("/read/{id}")
    public Object setRead(@PathVariable String id) {
        try {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("isRead", true);
            CrmSupport.patch(mongo, Contact.class, id, data);
            return Responses.of("status", true);
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        try {
            return mongo.findById(Contact.class, id);
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            mongo.deleteById(Contact.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
