package com.miitotravel.repo;

import com.miitotravel.domain.StripeAccount;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StripeAccountRepository extends MongoRepository<StripeAccount, String> {
}
