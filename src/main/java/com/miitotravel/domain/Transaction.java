package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "transactions")
public class Transaction extends AuditedDocument {
    public String orderId;
    public String firstName;
    public String lastName;
    public String email;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Application.class)
    public String application;
    public Double amount;
}
