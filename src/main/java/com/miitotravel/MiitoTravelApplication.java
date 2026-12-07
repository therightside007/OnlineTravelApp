package com.miitotravel;

import com.miitotravel.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableMongoAuditing
@EnableScheduling
@EnableConfigurationProperties(AppProperties.class)
public class MiitoTravelApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiitoTravelApplication.class, args);
    }
}
