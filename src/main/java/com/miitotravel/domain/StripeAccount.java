package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "stripeaccounts")
public class StripeAccount extends AuditedDocument {
    public String name;
    public String publicKey;
    public String secretKey;
}
