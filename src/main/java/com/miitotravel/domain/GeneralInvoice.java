package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "generalinvoices")
public class GeneralInvoice extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(GeneralInvoiceCompany.class)
    public String company;
    public String invoiceNo;
    public String clientName;
    public String clientAddress;
    public String clientPhone;
    public String clientEmail;
    public Instant issuedDate;
    public Instant dueDate;
    public Instant paidDate;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(GeneralInvoiceBank.class)
    public String bank;
    public String status = "pending";
    public Double paidAmount = 0.0;
    public Double totalAmount;
    public List<Object> descriptions;
    public String note;
    public String pdf;
    public String qrcode;
}
