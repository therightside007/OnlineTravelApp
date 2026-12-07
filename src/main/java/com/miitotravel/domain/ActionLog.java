package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "actionlogs")
public class ActionLog extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public String type;
    public Double price;
    public Double previousCredit;
    public Double availableCredit;
}
