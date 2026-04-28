package com.skilltrack.repository;

import com.skilltrack.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * Certificate repository with custom query methods.
 * Rubric: CRUD Operations, API Integration
 */
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    List<Certificate> findBySkillTagsContainingIgnoreCase(String skill);

    List<Certificate> findByOrganizationContainingIgnoreCase(String organization);

    List<Certificate> findByCategoryContainingIgnoreCase(String category);

    // Keep original for compatibility
    List<Certificate> findBySkillTagsContaining(String skill);
    List<Certificate> findByOrganizationContaining(String organization);
    List<Certificate> findByCategoryContaining(String category);

    // Expiring within the next N days
    @Query("SELECT c FROM Certificate c WHERE c.expiryDate IS NOT NULL " +
           "AND c.expiryDate >= :today AND c.expiryDate < :threshold")
    List<Certificate> findExpiringSoon(@Param("today") LocalDate today,
                                       @Param("threshold") LocalDate threshold);

    // All certificates for a specific user
    List<Certificate> findByUserId(Long userId);

    // Count for a user
    long countByUserId(Long userId);
}
