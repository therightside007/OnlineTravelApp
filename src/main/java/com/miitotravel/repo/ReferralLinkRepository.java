package com.miitotravel.repo;

import com.miitotravel.domain.ReferralLink;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReferralLinkRepository extends MongoRepository<ReferralLink, String> {
}
