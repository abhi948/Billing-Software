package net.backend.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.backend.billing.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
