package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "globalcommunications")
public class GlobalCommunication extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(GlobalContact.class)
    public String global;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String user;
    public String sender;
    public String receiver;
    public String text;
    public Boolean isSeen = false;
    public List<Object> attachments = new ArrayList<>();
}
