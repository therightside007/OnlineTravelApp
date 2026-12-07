package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "emailreceipts")
public class EmailReceipt extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public String email;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Application.class)
    public String application;
    public Double cost = 0.0;
}
