package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "generalinvoicebanks")
public class GeneralInvoiceBank extends MongoDocument {
    public String beneficiary;
    public String accountNo;
    public String sortCode;
    public String currency;
}
