package com.miitotravel.web.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.common.Responses;
import com.miitotravel.domain.AgentVisaPrice;
import com.miitotravel.domain.Application;
import com.miitotravel.domain.Category;
import com.miitotravel.domain.User;
import com.miitotravel.service.crm.CrmSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/crms/categories")
public class CategoryController {

    private final MongoSupport mongo;

    public CategoryController(MongoSupport mongo) {
        this.mongo = mongo;
    }

    @GetMapping
    public Object fetch() {
        return mongo.find(Category.class, new Query().with(Sort.by(Sort.Direction.ASC, "name")));
    }

    @GetMapping("/other-categories/{id}")
    public Object fetchNotById(@PathVariable String id) {
        List<Category> categories = mongo.find(
                Category.class,
                Query.query(Criteria.where("_id").ne(new ObjectId(id))).with(Sort.by(Sort.Direction.ASC, "name")));
        List<Category> kept = new ArrayList<>();
        for (Category category : categories) {
            long priceCount = mongo.count(
                    AgentVisaPrice.class,
                    Query.query(Criteria.where("category").is(new ObjectId(category.id))));
            if (priceCount > 0) {
                kept.add(category);
            }
        }
        return kept;
    }

    @GetMapping("/{id}")
    public Object fetchById(@PathVariable String id) {
        return null;
    }

    @PostMapping
    public Object create(@RequestBody(required = false) Map<String, Object> body) {
        try {
            mongo.create(Category.class, CrmSupport.body(body));
            return Responses.ok("Successfully created.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Object update(@PathVariable String id, @RequestBody(required = false) Map<String, Object> body) {
        try {
            CrmSupport.patch(mongo, Category.class, id, body);
            return Responses.ok("Successfully updated.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Object remove(@PathVariable String id) {
        try {
            ObjectId categoryId = new ObjectId(id);
            List<AgentVisaPrice> agentVisaPrices = mongo.find(
                    AgentVisaPrice.class, Query.query(Criteria.where("_id").is(categoryId)));
            for (AgentVisaPrice agentVisaPrice : agentVisaPrices) {
                Object visaType = agentVisaPrice.visaType == null ? null : new ObjectId(agentVisaPrice.visaType);
                mongo.template().remove(
                        Query.query(Criteria.where("persons.visaType").is(visaType)), Application.class);
            }
            mongo.template().remove(
                    Query.query(Criteria.where("category").is(categoryId)), AgentVisaPrice.class);
            mongo.template().updateMulti(
                    Query.query(Criteria.where("category").is(categoryId).and("role").is("agent")),
                    CrmSupport.touch(User.class, new Update().set("categrory", "")),
                    User.class);
            mongo.deleteById(Category.class, id);
            return Responses.ok("Successfully deleted.");
        } catch (Exception err) {
            return Responses.fail(err.getMessage());
        }
    }
}
