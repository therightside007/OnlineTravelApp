package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "visaprices")
public class VisaPrice extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(VisaType.class)
    public String visaType;
    public String country;
    public Double usd_price = 0.0;
    public Double gbp_price = 0.0;
    public Double eur_price = 0.0;
    public Double cad_price = 0.0;
    public Boolean status = true;
}
