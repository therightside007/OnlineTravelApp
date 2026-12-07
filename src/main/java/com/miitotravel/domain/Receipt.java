package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "receipts")
public class Receipt extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public Double totalPaid;
    public Double previousCredit = 0.0;
    public Double totalCredit;
    public String currency;
    public Boolean isDeduction = false;
    public String paymentType = "online";
    public String qrcode;
    public String pdf;
    public String note;
    public String referenceId;
    public String transactionId;
    public String status = "Successful";
    public Instant receivedDate;
}
