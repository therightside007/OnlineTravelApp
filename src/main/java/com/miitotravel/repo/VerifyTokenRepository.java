package com.miitotravel.repo;

import com.miitotravel.domain.VerifyToken;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VerifyTokenRepository extends MongoRepository<VerifyToken, String> {
}
