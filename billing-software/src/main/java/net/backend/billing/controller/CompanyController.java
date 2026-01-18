package net.backend.billing.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import net.backend.billing.dto.CompanyDto;
import net.backend.billing.service.CompanyService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@AllArgsConstructor
@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private CompanyService companyService;

    @PostMapping
    public ResponseEntity<CompanyDto> createCompany(@RequestBody CompanyDto companyDto){
        CompanyDto savedCompany = companyService.createCompany(companyDto);
        return new ResponseEntity<>(savedCompany, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<CompanyDto> getCompanyById(@PathVariable("id") Long companyId){
        CompanyDto companyDto = companyService.getCompanybyId(companyId);
        return ResponseEntity.ok(companyDto);
    }

    @GetMapping
    public ResponseEntity<List<CompanyDto>> getAllCompanies(){
        List<CompanyDto> companies = companyService.getAllCompany();
        return ResponseEntity.ok(companies);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> updateCompanyById(@PathVariable("id") Long companyId,
                                                        @RequestBody CompanyDto companyDto){
        CompanyDto updatedCompany = companyService.updateCompanyById(companyId, companyDto);
        return ResponseEntity.ok(updatedCompany);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable("id") Long companyId){
        companyService.deleteCompany(companyId);
        return ResponseEntity.ok("Company deleted successfully!");
    }
}
