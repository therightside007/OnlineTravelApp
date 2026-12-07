package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "settings")
public class Setting extends MongoDocument {
    public String STRIPE_PRIVATE_KEY;
    public String STRIPE_SECRET_KEY;
    public String STRIPE_PRIVATE_KEY_AGENT;
    public String STRIPE_SECRET_KEY_AGENT;
    public String TWILIO_API_KEY;
    public String TWILIO_API_SECRET_KEY;
    public String TWILIO_PHONE;
    public String TWILIO_WHATSAPP_PHONE;
    public String SENDGRID_API_KEY;
    public String SENDGRID_USER;
    public String GOOGLE_MAP_API_KEY;
    public Boolean IS_AUTO_ASSIGNMENT = false;
    public Boolean IS_YAS_AUTO_ASSIGNMENT = false;
    public String EXCHANGE_RATE_API_KEY;
    public Boolean IS_VISA_AUTO_EXCHANGE_RATE = false;
    public Boolean IS_AIR_AUTO_EXCHANGE_RATE = false;
    public Boolean IS_YAS_AUTO_EXCHANGE_RATE = false;
    public Boolean VISIBLE_HEADER_FOOTER = true;
}
