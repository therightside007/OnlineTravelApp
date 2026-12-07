package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "yasinairbooks")
public class YasinAirBook extends AuditedDocument {
    public String pnr;
    public String reserveId;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String staff;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public String travelType = "OneWay";
    public String cabinType = "Economy";
    public Object departFlight;
    public Object arrivalFlight;
    public Object actualPerPaxType;
    public Object pricePerPaxType;
    public String currency = "GBP";
    public Double totalPrice;
    public List<Object> passengers;
    public Double adultCount = 1.0;
    public Double childCount = 0.0;
    public Double infantCount = 0.0;
    public String contactEmail;
    public String contactPhone;
    public String contactDescription;
    public String paymentLink;
    public String status = "pending";
    public Boolean isReadByAgent = false;
    public Boolean isReadByStaff = false;
    public Boolean isReadByAdmin = false;
    public Boolean isReadBySuperAdmin = false;
    public List<Object> tickets = new ArrayList<>();
    public String reason = "";
}
