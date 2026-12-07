package com.miitotravel.repo;

import com.miitotravel.domain.ReferralSetting;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReferralSettingRepository extends MongoRepository<ReferralSetting, String> {
}
