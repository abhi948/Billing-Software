package net.backend.billing.service;

import java.util.List;

import net.backend.billing.dto.CompanyDto;

public interface CompanyService {
    CompanyDto createCompany(CompanyDto companyDto);

    CompanyDto getCompanybyId(Long companyId);

    List<CompanyDto> getAllCompany();

    CompanyDto updateCompanyById(Long companyId, CompanyDto updateCompany);

    void deleteCompany(Long companyId);
}
