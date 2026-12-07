package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "announcehistories")
public class AnnounceHistory extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Announcement.class)
    public String announcement;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String user;
}
