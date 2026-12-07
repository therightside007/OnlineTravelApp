package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "generalinvoicecompanies")
public class GeneralInvoiceCompany extends MongoDocument {
    public String logo;
    public String name;
    public String address;
    public String email;
    public String phone;
}
