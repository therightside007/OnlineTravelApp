package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "iranaircancellationfees")
public class IranAirCancellationFee extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Group.class)
    public String group;
    public String currency = "GBP";
    public Double price = 0.0;
}
