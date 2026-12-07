package com.miitotravel.repo;

import com.miitotravel.domain.ReplyContact;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReplyContactRepository extends MongoRepository<ReplyContact, String> {
}
