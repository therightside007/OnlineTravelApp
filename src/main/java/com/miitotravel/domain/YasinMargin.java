package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "yasinmargins")
public class YasinMargin extends AuditedDocument {
    public String travelType = "OneWay";
    public String cabinType = "Economy";
    public Double adult = 0.0;
    public Double child = 0.0;
    public Double infant = 0.0;
    public String currency = "GBP";
}
