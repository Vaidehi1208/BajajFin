package com.bajajfin.webhook.repository;

import com.bajajfin.webhook.entity.WebhookRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for WebhookRegistration entity.
 */
@Repository
public interface WebhookRegistrationRepository extends JpaRepository<WebhookRegistration, Long> {
    
    /**
     * Find webhook registration by registration number.
     */
    Optional<WebhookRegistration> findByRegistrationNumber(String registrationNumber);
    
    /**
     * Check if webhook registration exists by registration number.
     */
    boolean existsByRegistrationNumber(String registrationNumber);
    
    /**
     * Find webhook registration by status.
     */
    Optional<WebhookRegistration> findByStatus(String status);
} 