package com.miitotravel.repo;

import com.miitotravel.domain.GlobalCommunication;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GlobalCommunicationRepository extends MongoRepository<GlobalCommunication, String> {
}
