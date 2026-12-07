package com.miitotravel.repo;

import com.miitotravel.domain.GeneralInvoiceCompany;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneralInvoiceCompanyRepository extends MongoRepository<GeneralInvoiceCompany, String> {
}
