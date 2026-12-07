package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "flightbookings")
public class FlightBooking extends AuditedDocument {
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String staff;
    public String travelType = "one-way";
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(FlightAirline.class)
    public String airline;
    public String from;
    public String to;
    public Instant departureDate;
    public Instant fromDepartureTime;
    public Instant fromArrivalTime;
    public Instant returnDate;
    public Instant toDepartureTime;
    public Instant toArrivalTime;
    public Double adults = 0.0;
    public Double children = 0.0;
    public Double infants = 0.0;
    public Double totalPrice = 0.0;
    public String qrcode;
    public String pdf;
}
