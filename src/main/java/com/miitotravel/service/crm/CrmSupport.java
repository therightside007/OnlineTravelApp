package com.miitotravel.service.crm;

import com.miitotravel.common.MongoSupport;
import com.miitotravel.domain.AuditedDocument;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bson.Document;
import org.bson.types.Decimal128;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Update;

public final class CrmSupport {

    private CrmSupport() {}

    public static Map<String, Object> body(Map<String, Object> body) {
        return body == null ? new LinkedHashMap<>() : body;
    }

    /** Node `new RegExp(undefined)` is the pattern `/undefined/`, and it does not throw. */
    public static String regExp(String search) {
        return search == null ? "undefined" : search;
    }

    public static Object oid(Object value) {
        if (value instanceof ObjectId) {
            return value;
        }
        if (value instanceof String s && ObjectId.isValid(s) && s.length() == 24) {
            return new ObjectId(s);
        }
        if (value instanceof Map<?, ?> map) {
            Object id = map.get("_id");
            if (id == null) {
                id = map.get("id");
            }
            return id == null ? value : oid(id);
        }
        return value;
    }

    public static void patch(MongoSupport mongo, Class<?> type, String id, Map<String, Object> data) {
        Map<String, Object> copy = new LinkedHashMap<>(body(data));
        if (AuditedDocument.class.isAssignableFrom(type)) {
            copy.put("updatedAt", Date.from(Instant.now()));
        }
        mongo.patch(type, id, copy);
    }

    public static Update touch(Class<?> type, Update update) {
        if (AuditedDocument.class.isAssignableFrom(type)) {
            update.set("updatedAt", Date.from(Instant.now()));
        }
        return update;
    }

    public static List<Object> aggregate(MongoTemplate template, String collection, List<Document> pipeline) {
        List<Document> rows = new ArrayList<>();
        template.getCollection(collection).aggregate(pipeline).into(rows);
        return jsonList(rows);
    }

    public static List<Object> jsonList(Iterable<?> values) {
        List<Object> out = new ArrayList<>();
        if (values == null) {
            return out;
        }
        for (Object value : values) {
            out.add(json(value));
        }
        return out;
    }

    public static Object json(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof ObjectId id) {
            return id.toHexString();
        }
        if (value instanceof Date date) {
            return date.toInstant();
        }
        if (value instanceof Decimal128 decimal) {
            return decimal.doubleValue();
        }
        if (value instanceof Document document) {
            Map<String, Object> map = new LinkedHashMap<>();
            for (Map.Entry<String, Object> entry : document.entrySet()) {
                map.put(entry.getKey(), json(entry.getValue()));
            }
            return map;
        }
        if (value instanceof List<?> list) {
            List<Object> copy = new ArrayList<>();
            for (Object item : list) {
                copy.add(json(item));
            }
            return copy;
        }
        if (value instanceof Map<?, ?> map) {
            Map<String, Object> copy = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                copy.put(String.valueOf(entry.getKey()), json(entry.getValue()));
            }
            return copy;
        }
        return value;
    }
}
