package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "replycontacts")
public class ReplyContact extends MongoDocument {
    public String message;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Contact.class)
    public String contact;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String admin;
}
