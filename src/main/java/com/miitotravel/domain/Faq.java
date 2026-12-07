package com.miitotravel.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

@Document(collection = "faqs")
public class Faq extends MongoDocument {
    public String enQuestion;
    public String enAnswer;
    public String arQuestion;
    public String arAnswer;
}
