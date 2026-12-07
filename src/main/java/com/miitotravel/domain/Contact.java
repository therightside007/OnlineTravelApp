package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "contacts")
public class Contact extends AuditedDocument {
    public String firstName;
    public String lastName;
    public String email;
    public String phone;
    public String reason;
    public String message;
    public Boolean isRead = false;
}
