package net.backend.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.backend.billing.entity.Client;

public interface ClientRepository extends JpaRepository<Client , Long> {
    
}
