package com.skilltrack.service;

import com.skilltrack.model.Certificate;

import java.util.List;

public interface CertificateService {

    Certificate save(Certificate certificate);

    List<Certificate> getAll();

    Certificate update(Long id, Certificate certificate);

    void delete(Long id);

    List<Certificate> searchBySkill(String skill);

    List<Certificate> searchByOrganization(String org);

    List<Certificate> searchByCategory(String category);

    // New: expiring within 30 days
    List<Certificate> getExpiringSoon();

    // New: certificates for a specific user
    List<Certificate> getByUserId(Long userId);
}
