package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "generalinvoicetransactions")
public class GeneralInvoiceTransaction extends AuditedDocument {
    public String orderNo;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(GeneralInvoice.class)
    public String invoice;
    public Double amount;
}
