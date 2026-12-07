package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "users")
public class User extends AuditedDocument {
    public String firstName;
    public String lastName;
    public String nickName;
    public String corpName;
    public String email;
    public String phone;
    public String country;
    public String city;
    public String address;
    public String website;
    public String password;
    public String plainPassword;
    public String avatar;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Category.class)
    public String category;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Group.class)
    public String group;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(StripeAccount.class)
    public String stripeAccount;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Currency.class)
    public String currency;
    public Double credit = 100.0;
    public Double overdraft = 0.0;
    public Boolean isOverdraft = true;
    public Boolean status = false;
    public String role = "agent";
    public Boolean isAvailable = true;
    public Instant unavailableFrom;
    public Instant unavailableTo;
    public Boolean isCash = false;
    public Boolean isMailable = true;
    public Object costPerEmail = Boolean.TRUE;
    public Boolean isSMS = true;
    public Double costPerSMS = 0.0;
    public Boolean isBookingDisabled = false;
    public Boolean isApplicationDisabled = false;
    public Boolean paymentNotification;
    public String secretKey = "";
    public Boolean is2FAEnabled = false;
    public Boolean showClasses;
}
