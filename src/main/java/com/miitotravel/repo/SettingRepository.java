package com.miitotravel.repo;

import com.miitotravel.domain.Setting;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SettingRepository extends MongoRepository<Setting, String> {
}
