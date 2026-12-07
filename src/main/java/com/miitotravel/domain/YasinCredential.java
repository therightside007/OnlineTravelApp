package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "yasincredentials")
public class YasinCredential extends AuditedDocument {
    public String username;
    public String password;
    public String contactEmail;
    public String contactPhoneDialCode;
    public String contactPhoneNumber;
}
