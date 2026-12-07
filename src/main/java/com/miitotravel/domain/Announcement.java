package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "announcements")
public class Announcement extends AuditedDocument {
    public String title;
    public String content;
    public String type = "agents";
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public List<String> agents;
    public List<Object> visaGroups;
    public List<Object> irflightGroups;
}
