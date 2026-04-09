package com.skilltrack.repository;

import com.skilltrack.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    List<Certificate> findBySkillTagsContaining(String skill);

    List<Certificate> findByOrganizationContaining(String organization);

    List<Certificate> findByCategoryContaining(String category);

}
