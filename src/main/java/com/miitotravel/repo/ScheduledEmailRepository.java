package com.miitotravel.repo;

import com.miitotravel.domain.ScheduledEmail;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ScheduledEmailRepository extends MongoRepository<ScheduledEmail, String> {
}
