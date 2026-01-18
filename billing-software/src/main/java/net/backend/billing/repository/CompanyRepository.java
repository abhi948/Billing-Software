package net.backend.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.backend.billing.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    
}
