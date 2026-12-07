package com.miitotravel.domain;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;

@JsonIgnoreProperties(ignoreUnknown = true)
public abstract class MongoDocument {

    @Id
    @JsonProperty("_id")
    @JsonAlias("id")
    public String id;
}
