package com.job.portal.service;

import com.job.portal.domain.CompanyStatus;
import com.job.portal.domain.CompanyType;
import com.job.portal.domain.IndustryType;
import com.job.portal.dto.request.CompanyRequest;
import com.job.portal.dto.response.CompanyResponse;
import com.job.portal.modal.Company;

import java.util.List;

public interface CompanyService {

    CompanyResponse createCompany(Long ownerId, CompanyRequest req) throws Exception;
    CompanyResponse getCompanyById(Long id) throws Exception;
    CompanyResponse getMyCompany(Long ownerId) throws Exception;
    List<CompanyResponse> getAllCompanies(CompanyType companyType,
                                          IndustryType industryType,
                                          CompanyStatus companyStatus);
    CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest req) throws Exception;
    CompanyResponse verifyCompany(Long companyId) throws Exception;
    void deleteCompany(Long companyId, Long ownerId) throws Exception;
    CompanyResponse deactivateCompany(Long companyId) throws Exception;
    Company getCompanyEntityById(Long id) throws Exception;
}
