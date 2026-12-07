package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "baggageweights")
public class BaggageWeight extends AuditedDocument {
    public String paxType = "ADT";
    public String cabinClassCode = "J";
    public Double UKBaggageWeight = 40.0;
    public Double IRBaggageWeight = 30.0;
    public Double extraBaggageWeight = 10.0;
}
