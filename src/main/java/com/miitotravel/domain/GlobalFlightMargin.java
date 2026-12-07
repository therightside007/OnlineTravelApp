package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "globalflightmargins")
public class GlobalFlightMargin extends AuditedDocument {
    public String cabinClassCode = "Y";
    public String searchType = "OW";
    public Double adult = 0.0;
    public Double child = 0.0;
    public Double infant = 0.0;
    public Double senior = 0.0;
    public Double youth = 0.0;
    public String currency;
    public String userType = "1";
}
