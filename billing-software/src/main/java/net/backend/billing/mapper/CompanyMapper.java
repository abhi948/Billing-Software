package net.backend.billing.mapper;

import net.backend.billing.dto.CompanyDto;
import net.backend.billing.entity.Company;

public class CompanyMapper {
    
    public static Company maptoCompanyEntity(CompanyDto companyDto){
        return new Company(
            companyDto.getCompanyId(),
            companyDto.getUserId(),
            companyDto.getName(),
            companyDto.getAddress(),
            companyDto.getGstNumber(),
            companyDto.getPhone(),
            companyDto.getEmail(),
            null
        );
    }

    public static CompanyDto maptoCompanyDto(Company company){
        return new CompanyDto(
            company.getCompanyId(),
            company.getUserId(),
            company.getName(),
            company.getAddress(),
            company.getGstNumber(),
            company.getPhone(),
            company.getEmail()
        );
    }
}


/*
{

    public static Company mapToCompanyEntity(CompanyDto dto, User user){
        return new Company(
            dto.getCompanyId(), 
            dto.getName(), 
            dto.getAddress(), 
            dto.getGstNumber(),                   
            dto.getPhone(), 
            dto.getEmail(), 
            user
        );
    }

    public static CompanyDto mapToCompanyDto(Company entity){
        return new CompanyDto(
            entity.getCompanyId(), 
            entity.getUser().getUserId(),      
            entity.getName(), 
            entity.getAddress(),
            entity.getGstNumber(), 
            entity.getPhone(),
            entity.getEmail()
        );
    }
}
*/