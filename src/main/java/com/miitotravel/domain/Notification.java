package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "notifications")
public class Notification extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String sender;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String receiver;
    public String content;
    public String subContent;
    public Boolean isRead = false;
}
