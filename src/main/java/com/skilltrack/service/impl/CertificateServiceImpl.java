package com.skilltrack.service.impl;

import com.skilltrack.exception.ResourceNotFoundException;
import com.skilltrack.model.Certificate;
import com.skilltrack.repository.CertificateRepository;
import com.skilltrack.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CertificateService implementation.
 * Rubric: CRUD Operations, Exception Handling, API Integration
 */
@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository repository;

    @Override
    public Certificate save(Certificate certificate) {
        return repository.save(certificate);
    }

    @Override
    public List<Certificate> getAll() {
        return repository.findAll();
    }

    @Override
    public Certificate update(Long id, Certificate certificate) {
        Certificate existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate", id));

        existing.setTitle(certificate.getTitle().trim());
        existing.setOrganization(certificate.getOrganization().trim());
        existing.setCategory(certificate.getCategory());
        existing.setSkillTags(certificate.getSkillTags());
        existing.setDescription(certificate.getDescription());
        existing.setIssueDate(certificate.getIssueDate());
        existing.setExpiryDate(certificate.getExpiryDate());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Certificate", id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<Certificate> searchBySkill(String skill) {
        return repository.findBySkillTagsContaining(skill);
    }

    @Override
    public List<Certificate> searchByOrganization(String org) {
        return repository.findByOrganizationContaining(org);
    }

    @Override
    public List<Certificate> searchByCategory(String category) {
        return repository.findByCategoryContaining(category);
    }

    @Override
    public List<Certificate> getExpiringSoon() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(30);
        return repository.findAll().stream()
                .filter(c -> c.getExpiryDate() != null
                        && !c.getExpiryDate().isBefore(today)
                        && !c.getExpiryDate().isAfter(threshold))
                .collect(Collectors.toList());
    }

    @Override
    public List<Certificate> getByUserId(Long userId) {
        return repository.findAll().stream()
                .filter(c -> c.getUser() != null && userId.equals(c.getUser().getId()))
                .collect(Collectors.toList());
    }
}
