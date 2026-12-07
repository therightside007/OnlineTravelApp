package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "iranaircredentials")
public class IranAirCredential extends AuditedDocument {
    public String ukUsername;
    public String ukPassword;
    public String irUsername;
    public String irPassword;
    public String issuedByName;
    public String issuedByPhone;
    public String email;
    public String mobileDialCode;
    public String mobile;
    public String telephoneDialCode;
    public String telephone;
    public String domain;
    public String remainTime;
    public Boolean statusRemaingTime;
    public Boolean showClasses = false;
}
