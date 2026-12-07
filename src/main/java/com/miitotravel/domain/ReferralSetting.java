package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "referralsettings")
public class ReferralSetting extends AuditedDocument {
    public String country;
    public Double amount = 0.0;
    public Boolean status = true;
}
