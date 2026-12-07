package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "referrallinks")
public class ReferralLink extends AuditedDocument {
    public String referralCode;
    public String clientName;
    public String email;
    public String promoCode;
    public Double sharedCount = 0.0;
    public Double credit = 0.0;
    public String country;
}
