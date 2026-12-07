package com.miitotravel.repo;

import com.miitotravel.domain.YasinAirBook;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface YasinAirBookRepository extends MongoRepository<YasinAirBook, String> {
}
