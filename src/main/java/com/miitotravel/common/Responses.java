package com.miitotravel.common;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Responses {

    private Responses() {}

    public static Map<String, Object> ok(String msg) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", true);
        body.put("msg", msg);
        return body;
    }

    public static Map<String, Object> fail(String msg) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", false);
        body.put("msg", msg);
        return body;
    }

    public static Map<String, Object> of(Object... keysAndValues) {
        Map<String, Object> body = new LinkedHashMap<>();
        for (int i = 0; i + 1 < keysAndValues.length; i += 2) {
            body.put(String.valueOf(keysAndValues[i]), keysAndValues[i + 1]);
        }
        return body;
    }
}
