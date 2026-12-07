package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "applications")
public class Application extends AuditedDocument {
    public String orderNumber;
    public String email;
    public String phone;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(Mission.class)
    public String mission;
    public Double amount;
    public String currency;
    public Boolean isPaid = false;
    public Boolean isArchived = false;
    public List<ApplicationPersons> persons;
    public String pdf;
    public Double status = 3.0;
    public String noteByUser;
    public String noteByStaff;
    public String noteByAdmin;
    public String noteByAdminToStaff;
    public List<ApplicationAttaches> attaches;
    public List<ApplicationAdditionalDocuments> additionalDocuments;
    public Boolean isDirty = false;
    public String by = "global";
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String agent;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String staff;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String prevStaff;
    public Boolean isReadByTreatment = false;
    public Boolean isReadByAgent = true;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String archivedBySuperAdmin;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String archivedByAdmin;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String archivedByTreatment;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String archivedByStaff;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String archivedByAgent;
    public Instant assignedAt;
    public Instant processedAt;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public List<String> cancellingReadUser;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public List<String> cancelledReadUser;
    public Boolean isDeleted = false;
    public String deletedNote;
    public String confirmDate = "";

    public static class ApplicationPersons {
        public String firstName;
        public String lastName;
        public String fatherName;
        public Instant birthday;
        public String nationality;
        public String prevNationality;
        public String passportIssuer;
        @Field(targetType = FieldType.OBJECT_ID)
        @Ref(Occupation.class)
        public String occupation;
        @Field(targetType = FieldType.OBJECT_ID)
        @Ref(VisaType.class)
        public String visaType;
        @Field(targetType = FieldType.OBJECT_ID)
        @Ref(TravelType.class)
        public String travelType;
        public String passportNumber;
        public Boolean isVisited = false;
        public Instant issuedDate;
        public Instant expireDate;
        public String personalPhoto;
        public String passportPhoto;
        public String residentialPermit;
        public String extendedPassportSticker;
        public String note;
        public Boolean isProcessed = false;
    }

    public static class ApplicationAttaches {
        public String file;
        public Instant createdAt;
    }

    public static class ApplicationAdditionalDocuments {
        public String file;
        public Instant createdAt;
    }
}
