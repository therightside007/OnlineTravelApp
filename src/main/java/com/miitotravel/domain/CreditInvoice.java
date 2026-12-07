package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "creditinvoices")
public class CreditInvoice extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public Double amount;
    public Double previousOverdraft;
    public Double availableOverdraft;
    public String note;
    public String qrcode;
    public String pdf;
}
