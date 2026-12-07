package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "iranairbooks")
public class IranAirBook extends AuditedDocument {
    public String referenceId;
    public String by = "global";
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    public String email;
    public String phone;
    public String pnr;
    public String passengerEmail;
    public String passengerPhone;
    public String flightType;
    public Object departFlight;
    public Object arrivalFlight;
    public Double adults = 0.0;
    public Double childs = 0.0;
    public Double infants = 0.0;
    public Double seniors = 0.0;
    public Double youths = 0.0;
    public Object data;
    public String ticket;
    public String qrcode;
    public String orderNumber;
    public String status = "pending";
    public List<Object> extraBaggagePrices;
    public List<Object> passengerPrices;
    public Double totalAmount = 0.0;
    public List<Object> actualExtraBaggagePrices;
    public List<Object> actualPassengerPrices;
    public Double actualTotalAmount = 0.0;
    public String currency;
    public String actualCurrency;
    public Boolean isPaid = false;
    public List<Object> wheelchairs;
    public String departCheckInDateTimeStr;
    public String arrivalCheckInDateTimeStr;
    public Boolean isRefunded = false;
    public Instant paidAt;
    public String accountLoginState;
    public Boolean isInTwoDays = false;
    public String releaseTimeLimit;
    public String note;
}
