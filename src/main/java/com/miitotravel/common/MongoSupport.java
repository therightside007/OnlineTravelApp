package com.miitotravel.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.miitotravel.domain.Ref;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.FieldType;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class MongoSupport {

    private final MongoTemplate mongo;
    private final ObjectMapper mapper;

    public MongoSupport(MongoTemplate mongo, ObjectMapper mapper) {
        this.mongo = mongo;
        this.mapper = mapper;
    }

    public MongoTemplate template() {
        return mongo;
    }

    public <T> T findById(Class<T> type, String id) {
        if (id == null || id.isBlank() || !ObjectId.isValid(id)) {
            return null;
        }
        return mongo.findById(id, type);
    }

    public <T> T require(Class<T> type, String id) {
        T found = findById(type, id);
        if (found == null) {
            throw new IllegalArgumentException("Document was not found.");
        }
        return found;
    }

    public <T> List<T> findAll(Class<T> type) {
        return mongo.findAll(type);
    }

    public <T> List<T> find(Class<T> type, Query query) {
        return mongo.find(query, type);
    }

    public <T> T findOne(Class<T> type, Query query) {
        return mongo.findOne(query, type);
    }

    public <T> T save(T entity) {
        return mongo.save(entity);
    }

    public <T> T create(Class<T> type, Map<String, Object> body) {
        Map<String, Object> copy = new LinkedHashMap<>(body);
        copy.remove("_id");
        copy.remove("id");
        copy.remove("__v");
        T entity = mapper.convertValue(copy, type);
        return mongo.save(entity);
    }

    public <T> void patch(Class<T> type, String id, Map<String, Object> body) {
        Update update = new Update();
        for (Map.Entry<String, Object> entry : body.entrySet()) {
            String key = entry.getKey();
            if (key.equals("_id") || key.equals("id") || key.equals("__v") || key.equals("createdAt")) {
                continue;
            }
            Field field = findField(type, key);
            update.set(key, coerce(field, entry.getValue()));
        }
        mongo.updateFirst(idQuery(id), update, type);
    }

    public <T> void deleteById(Class<T> type, String id) {
        mongo.remove(idQuery(id), type);
    }

    public <T> long count(Class<T> type) {
        return mongo.count(new Query(), type);
    }

    public <T> long count(Class<T> type, Query query) {
        return mongo.count(query, type);
    }

    public Query idQuery(String id) {
        return Query.query(Criteria.where("_id").is(new ObjectId(id)));
    }

    public ObjectId oid(String id) {
        return new ObjectId(id);
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> toMap(Object entity) {
        if (entity == null) {
            return null;
        }
        if (entity instanceof Map<?, ?> map) {
            return (Map<String, Object>) map;
        }
        return mapper.convertValue(entity, Map.class);
    }

    public List<Map<String, Object>> toMaps(Collection<?> entities) {
        List<Map<String, Object>> out = new ArrayList<>();
        if (entities == null) {
            return out;
        }
        for (Object entity : entities) {
            out.add(toMap(entity));
        }
        return out;
    }

    public Map<String, Object> populate(Object entity, String... paths) {
        Map<String, Object> map = toMap(entity);
        if (map == null || entity == null) {
            return map;
        }
        for (String path : paths) {
            if (path == null || path.isBlank()) {
                continue;
            }
            populatePath(map, entity.getClass(), path.split("\\."), 0);
        }
        return map;
    }

    public List<Map<String, Object>> populateAll(Collection<?> entities, String... paths) {
        List<Map<String, Object>> out = new ArrayList<>();
        if (entities == null) {
            return out;
        }
        for (Object entity : entities) {
            out.add(populate(entity, paths));
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private void populatePath(Object current, Class<?> type, String[] parts, int index) {
        if (!(current instanceof Map<?, ?> raw) || type == null || index >= parts.length) {
            return;
        }
        Map<String, Object> map = (Map<String, Object>) raw;
        String part = parts[index];
        Object value = map.get(part);
        Field field = findField(type, part);
        if (field == null || value == null) {
            return;
        }
        boolean last = index == parts.length - 1;
        Class<?> ref = refClass(field);
        if (value instanceof List<?> list) {
            Class<?> element = ref != null ? ref : genericArg(field);
            List<Object> replaced = new ArrayList<>();
            for (Object item : list) {
                if (last && element != null && item instanceof String id) {
                    Object loaded = findById(element, id);
                    replaced.add(loaded == null ? item : toMap(loaded));
                } else if (!last && item instanceof Map<?, ?>) {
                    Class<?> child = genericArg(field);
                    if (child != null) {
                        populatePath(item, child, parts, index + 1);
                    }
                    replaced.add(item);
                } else {
                    replaced.add(item);
                }
            }
            map.put(part, replaced);
            return;
        }
        if (last && ref != null && value instanceof String id) {
            Object loaded = findById(ref, id);
            if (loaded != null) {
                map.put(part, toMap(loaded));
            }
            return;
        }
        if (!last && value instanceof Map<?, ?>) {
            Class<?> next = ref != null ? ref : field.getType();
            populatePath(value, next, parts, index + 1);
        }
    }

    private Object coerce(Field field, Object value) {
        if (field == null) {
            return value;
        }
        if (isObjectId(field)) {
            return coerceOid(value);
        }
        Class<?> nested = field.getType();
        if (value instanceof Map<?, ?> map && nested.getEnclosingClass() != null) {
            Map<String, Object> copy = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                String key = String.valueOf(entry.getKey());
                copy.put(key, coerce(findField(nested, key), entry.getValue()));
            }
            return copy;
        }
        if (value instanceof List<?> list) {
            Class<?> element = genericArg(field);
            List<Object> copy = new ArrayList<>();
            for (Object item : list) {
                if (isObjectId(field)) {
                    copy.add(coerceOid(item));
                } else if (item instanceof Map<?, ?> itemMap && element != null) {
                    Map<String, Object> nestedMap = new LinkedHashMap<>();
                    for (Map.Entry<?, ?> entry : itemMap.entrySet()) {
                        String key = String.valueOf(entry.getKey());
                        nestedMap.put(key, coerce(findField(element, key), entry.getValue()));
                    }
                    copy.add(nestedMap);
                } else {
                    copy.add(item);
                }
            }
            return copy;
        }
        return value;
    }

    private Object coerceOid(Object value) {
        if (value instanceof String s && ObjectId.isValid(s) && s.length() == 24) {
            return new ObjectId(s);
        }
        if (value instanceof Map<?, ?> map) {
            Object id = map.get("_id");
            if (id == null) {
                id = map.get("id");
            }
            if (id instanceof String s && ObjectId.isValid(s) && s.length() == 24) {
                return new ObjectId(s);
            }
        }
        if (value instanceof List<?> list) {
            List<Object> out = new ArrayList<>();
            for (Object item : list) {
                out.add(coerceOid(item));
            }
            return out;
        }
        return value;
    }

    private boolean isObjectId(Field field) {
        org.springframework.data.mongodb.core.mapping.Field mapping =
                field.getAnnotation(org.springframework.data.mongodb.core.mapping.Field.class);
        return mapping != null && mapping.targetType() == FieldType.OBJECT_ID;
    }

    private Class<?> refClass(Field field) {
        Ref ref = field.getAnnotation(Ref.class);
        if (ref == null) {
            return null;
        }
        return ref.value();
    }

    private Class<?> genericArg(Field field) {
        Type generic = field.getGenericType();
        if (generic instanceof ParameterizedType parameterized
                && parameterized.getActualTypeArguments().length > 0
                && parameterized.getActualTypeArguments()[0] instanceof Class<?> cls) {
            return cls;
        }
        return null;
    }

    private Field findField(Class<?> type, String name) {
        Class<?> current = type;
        while (current != null && current != Object.class) {
            try {
                Field field = current.getDeclaredField(name);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            }
        }
        return null;
    }

    public Set<String> objectIdNames(Class<?> type) {
        Set<String> names = new LinkedHashSet<>();
        Class<?> current = type;
        while (current != null && current != Object.class) {
            for (Field field : current.getDeclaredFields()) {
                if (isObjectId(field)) {
                    names.add(field.getName());
                }
            }
            current = current.getSuperclass();
        }
        return names;
    }
}
