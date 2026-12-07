package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "payouts")
public class Payout extends AuditedDocument {
    public Instant received;
    public Double amount;
    public String currency;
    public String status;
    public Instant payoutDate;
    public String transactionId;
}
