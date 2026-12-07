package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "scheduledsms")
public class ScheduledSMS extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String user;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Application.class)
    public String application;
    public String phone;
    public String note;
    public Instant scheduleAt;
}
