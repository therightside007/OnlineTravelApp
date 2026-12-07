package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "exchangerates")
public class ExchangeRate extends AuditedDocument {
    public String baseCurrency = "GBP";
    public String targetCurrency;
    public Double rate;
}
