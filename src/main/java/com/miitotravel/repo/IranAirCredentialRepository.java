package com.miitotravel.repo;

import com.miitotravel.domain.IranAirCredential;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IranAirCredentialRepository extends MongoRepository<IranAirCredential, String> {
}
