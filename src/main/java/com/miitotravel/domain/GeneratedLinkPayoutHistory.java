package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "generatedlinkpayouthistories")
public class GeneratedLinkPayoutHistory extends AuditedDocument {
    public String payoutId;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(StripeAccount.class)
    public String stripeAccount;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(User.class)
    public String admin;
}
