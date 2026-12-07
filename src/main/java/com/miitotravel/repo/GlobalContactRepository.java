package com.miitotravel.repo;

import com.miitotravel.domain.GlobalContact;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GlobalContactRepository extends MongoRepository<GlobalContact, String> {
}
