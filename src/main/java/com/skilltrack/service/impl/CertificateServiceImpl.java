package com.skilltrack.service.impl;

import com.skilltrack.model.Certificate;
import com.skilltrack.repository.CertificateRepository;
import com.skilltrack.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository repository;

    public Certificate save(Certificate certificate) {
        return repository.save(certificate);
    }

    public List<Certificate> getAll() {
        return repository.findAll();
    }

    public Certificate update(Long id, Certificate certificate) {

        Certificate existing = repository.findById(id).orElseThrow();

        existing.setTitle(certificate.getTitle());
        existing.setOrganization(certificate.getOrganization());
        existing.setSkillTags(certificate.getSkillTags());
        existing.setDescription(certificate.getDescription());
        existing.setCategory(certificate.getCategory());
        existing.setIssueDate(certificate.getIssueDate());
        existing.setExpiryDate(certificate.getExpiryDate());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    public List<Certificate> searchBySkill(String skill) {
        return repository.findBySkillTagsContaining(skill);
    }

    public List<Certificate> searchByOrganization(String org) {
        return repository.findByOrganizationContaining(org);
    }

    public List<Certificate> searchByCategory(String category) {
        return repository.findByCategoryContaining(category);
    }

}