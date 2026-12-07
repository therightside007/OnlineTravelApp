package com.miitotravel.web.crm;

import com.miitotravel.common.MailService;
import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.Contact;
import com.miitotravel.domain.ReplyContact;
import com.miitotravel.domain.Setting;
import com.miitotravel.service.crm.CrmSupport;
import java.util.Map;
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
@RequestMapping("/api/v1/crms/reply-contacts")
public class ReplyContactController {

    private final MongoSupport mongo;
    private final MailService mail;

    public ReplyContactController(MongoSupport mongo, MailService mail) {
        this.mongo = mongo;
        this.mail = mail;
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            Map<String, Object> data = CrmSupport.body(body);
            ReplyContact result = mongo.create(ReplyContact.class, data);
            Setting setting = mongo.findOne(Setting.class, new Query());
            Contact contact = mongo.findById(Contact.class, String.valueOf(data.get("contact")));
            mail.send(setting, contact.email, "➥undefined", "<div>" + data.get("message") + "</div>");
            return Responses.of("status", true, "msg", "Successfully created.", "result", result);
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @GetMapping
    public Object fetch() {
        return mongo.findAll(ReplyContact.class);
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        return mongo.findById(ReplyContact.class, id);
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            ReplyContact result = mongo.findById(ReplyContact.class, id);
            CrmSupport.patch(mongo, ReplyContact.class, id, body);
            return Responses.of("status", true, "result", result, "msg", "Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            mongo.deleteById(ReplyContact.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
