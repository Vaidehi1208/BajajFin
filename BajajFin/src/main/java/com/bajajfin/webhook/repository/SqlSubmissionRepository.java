package com.bajajfin.webhook.repository;

import com.bajajfin.webhook.entity.SqlSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for SqlSubmission entity.
 */
@Repository
public interface SqlSubmissionRepository extends JpaRepository<SqlSubmission, Long> {
    
    /**
     * Find SQL submission by registration number.
     */
    Optional<SqlSubmission> findByRegistrationNumber(String registrationNumber);
    
    /**
     * Find all SQL submissions by registration number.
     */
    List<SqlSubmission> findAllByRegistrationNumber(String registrationNumber);
    
    /**
     * Find SQL submission by status.
     */
    List<SqlSubmission> findByStatus(String status);
    
    /**
     * Check if SQL submission exists by registration number.
     */
    boolean existsByRegistrationNumber(String registrationNumber);
} 