package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "visatypes")
public class VisaType extends AuditedDocument {
    public String name;
    @Field(targetType = FieldType.OBJECT_ID)
    @Ref(VisaDuration.class)
    public String stay_duration;
    public Double issue_duration;
    public Boolean save_travel_cost = true;
    public Boolean need_visit_consulate = true;
    public Boolean deliver_to_door = true;
    public Boolean online_auto_tracking = true;
    public Boolean is_most_popular = false;
    public Boolean status = true;
}
