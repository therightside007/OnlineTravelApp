package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "globalcontacts")
public class GlobalContact extends AuditedDocument {
    public String firstName;
    public String lastName;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String user;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Application.class)
    public String application;
    public String ref;
    public String password;
    public Boolean passportPhoto = false;
    public Boolean personalPhoto = false;
    public Boolean other = false;
    public String note;
    public String role = "global";
    public Boolean isEnd = false;
}
