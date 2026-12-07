package com.miitotravel.repo;

import com.miitotravel.domain.YasinCredential;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface YasinCredentialRepository extends MongoRepository<YasinCredential, String> {
}
