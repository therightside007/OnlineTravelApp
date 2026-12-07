package com.miitotravel.repo;

import com.miitotravel.domain.Communication;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CommunicationRepository extends MongoRepository<Communication, String> {
}
