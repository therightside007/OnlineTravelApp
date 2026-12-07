package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "agentbaggageprices")
public class AgentBaggagePrice extends AuditedDocument {
    public String cabinClassCode = "Y";
    public String searchType = "OW";
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Group.class)
    public String group;
    public Double adult = 0.0;
    public Double child = 0.0;
    public Double infant = 0.0;
    public Double senior = 0.0;
    public Double youth = 0.0;
    public String currency;
    public String userType = "1";
}
