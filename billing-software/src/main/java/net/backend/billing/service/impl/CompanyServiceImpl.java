package net.backend.billing.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import net.backend.billing.dto.CompanyDto;
import net.backend.billing.entity.Company;
import net.backend.billing.exception.ResourceNotFoundException;
import net.backend.billing.mapper.CompanyMapper;
import net.backend.billing.repository.CompanyRepository;
import net.backend.billing.service.CompanyService;

@Service
@AllArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private CompanyRepository companyRepository;

    @Override
    public CompanyDto createCompany(CompanyDto companyDto) {

        Company company = CompanyMapper.maptoCompanyEntity(companyDto);
        Company savedCompany = companyRepository.save(company);

        return CompanyMapper.maptoCompanyDto(savedCompany);
    }

    @Override
    public CompanyDto getCompanybyId(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with Id not found or not Exists"));

        return CompanyMapper.maptoCompanyDto(company);
    }

    @Override
    public List<CompanyDto> getAllCompany() {
        List<Company> companies = companyRepository.findAll();

        return companies.stream().map(company -> CompanyMapper.maptoCompanyDto(company)).toList(); // collect(Collectors.toList());
    }

    @Override
    public CompanyDto updateCompanyById(Long companyId, CompanyDto updateCompany) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with Id not found or not Exists"));

        company.setCompanyId(updateCompany.getCompanyId());
        company.setUserId(updateCompany.getUserId());
        company.setName(updateCompany.getName());
        company.setAddress(updateCompany.getAddress());
        company.setEmail(updateCompany.getEmail());
        company.setGstNumber(updateCompany.getGstNumber());
        company.setPhone(updateCompany.getPhone());

        Company updatedCompanyObj = companyRepository.save(company);

        return CompanyMapper.maptoCompanyDto(updatedCompanyObj);
    }

    @Override
    public void deleteCompany(Long companyID) {
        companyRepository.findById(companyID)
                .orElseThrow(() -> new ResourceNotFoundException("Record already deleted or under process..."));

        companyRepository.deleteById(companyID);
    }
}
