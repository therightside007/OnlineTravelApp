package com.miitotravel.common;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * TD3 passport MRZ parser. Field names match the object returned by the Node {@code mrz} package.
 */
@Component
public class MrzParser {

    public Map<String, Object> parse(String mrz) {
        String[] lines = mrz.replace("\r", "").split("\n");
        if (lines.length < 2) {
            throw new IllegalArgumentException("MRZ must contain two lines.");
        }
        String line1 = pad(lines[0].replace(" ", ""), 44);
        String line2 = pad(lines[1].replace(" ", ""), 44);
        String names = line1.substring(5);
        String[] nameParts = names.split("<<", 2);
        String lastName = nameParts[0].replace("<", " ").trim();
        String firstName = nameParts.length > 1 ? nameParts[1].replace("<", " ").trim() : "";
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("documentCode", line1.substring(0, 2).replace("<", "").trim());
        fields.put("issuingState", line1.substring(2, 5).replace("<", ""));
        fields.put("lastName", lastName);
        fields.put("firstName", firstName);
        fields.put("documentNumber", line2.substring(0, 9).replace("<", ""));
        fields.put("nationality", line2.substring(10, 13).replace("<", ""));
        fields.put("birthDate", line2.substring(13, 19));
        fields.put("sex", line2.substring(20, 21).replace("<", ""));
        fields.put("expirationDate", line2.substring(21, 27));
        fields.put("personalNumber", line2.substring(28, 42).replace("<", ""));
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("format", "TD3");
        result.put("fields", fields);
        return result;
    }

    private String pad(String value, int length) {
        if (value.length() >= length) {
            return value.substring(0, length);
        }
        return value + "<".repeat(length - value.length());
    }
}
