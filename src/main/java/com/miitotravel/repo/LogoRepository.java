package com.miitotravel.repo;

import com.miitotravel.domain.Logo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LogoRepository extends MongoRepository<Logo, String> {
}
