package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "yasinexchangerates")
public class YasinExchangeRate extends AuditedDocument {
    public String baseCurrency;
    public String targetCurrency = "IRR";
    public Double rate;
}
