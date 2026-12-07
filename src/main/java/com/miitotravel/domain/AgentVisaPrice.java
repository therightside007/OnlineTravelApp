package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "agentvisaprices")
public class AgentVisaPrice extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(VisaType.class)
    public String visaType;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Category.class)
    public String category;
    public String country;
    public Double price;
    public Boolean status = true;
}
