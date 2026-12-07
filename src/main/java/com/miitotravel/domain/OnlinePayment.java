package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "onlinepayments")
public class OnlinePayment extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public String invoiceNo;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(StripeAccount.class)
    public String stripeAccount;
    public Double amount = 0.0;
    public String currency = "GBP";
    public String name;
    public String email;
    public String phone;
    public String transactionId;
    public String status = "pending";
    public String qrCode;
    public String pdf;
    public Instant issuedDate;
    public Instant paidDate;
}
