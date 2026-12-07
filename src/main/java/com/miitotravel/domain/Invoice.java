package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "invoices")
public class Invoice extends MongoDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public Double amount;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Application.class)
    public List<String> applications;
    public Instant issuedDate;
    public Instant dueDate;
    public String description;
    public String status = "unpaid";
}
