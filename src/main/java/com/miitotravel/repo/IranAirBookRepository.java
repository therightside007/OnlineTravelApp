package com.miitotravel.repo;

import com.miitotravel.domain.IranAirBook;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IranAirBookRepository extends MongoRepository<IranAirBook, String> {
}
