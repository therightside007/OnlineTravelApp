package com.miitotravel.repo;

import com.miitotravel.domain.ScheduledSMS;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ScheduledSMSRepository extends MongoRepository<ScheduledSMS, String> {
}
