package com.skilltrack.controller;

import com.skilltrack.exception.BadRequestException;
import com.skilltrack.model.Certificate;
import com.skilltrack.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * CRUD controller for Certificate management.
 * Rubric: CRUD Operations, API Integration, Exception Handling
 */
@RestController
@RequestMapping("/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService service;

    /**
     * POST /certificates — Save a new certificate. Returns 201 Created.
     * Throws 400 for missing/invalid fields.
     */
    @PostMapping
    public ResponseEntity<Certificate> save(@RequestBody Certificate certificate) {

        if (certificate.getTitle() == null || certificate.getTitle().isBlank()) {
            throw new BadRequestException("Certificate title is required.");
        }
        if (certificate.getOrganization() == null || certificate.getOrganization().isBlank()) {
            throw new BadRequestException("Issuing organization is required.");
        }
        if (certificate.getIssueDate() == null) {
            throw new BadRequestException("Issue date is required.");
        }
        if (certificate.getIssueDate().isAfter(LocalDate.now())) {
            throw new BadRequestException("Issue date cannot be in the future.");
        }
        if (certificate.getExpiryDate() != null
                && !certificate.getExpiryDate().isAfter(certificate.getIssueDate())) {
            throw new BadRequestException("Expiry date must be after the issue date.");
        }
        if (certificate.getUser() == null || certificate.getUser().getId() == null) {
            throw new BadRequestException("A valid user must be associated with the certificate.");
        }

        Certificate saved = service.save(certificate);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * GET /certificates — Retrieve all certificates.
     */
    @GetMapping
    public ResponseEntity<List<Certificate>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    /**
     * PUT /certificates/{id} — Update an existing certificate.
     * Throws 400 for invalid input, 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> update(@PathVariable Long id,
                                              @RequestBody Certificate certificate) {

        if (certificate.getTitle() == null || certificate.getTitle().isBlank()) {
            throw new BadRequestException("Certificate title is required.");
        }
        if (certificate.getOrganization() == null || certificate.getOrganization().isBlank()) {
            throw new BadRequestException("Issuing organization is required.");
        }
        if (certificate.getExpiryDate() != null && certificate.getIssueDate() != null
                && !certificate.getExpiryDate().isAfter(certificate.getIssueDate())) {
            throw new BadRequestException("Expiry date must be after the issue date.");
        }

        Certificate updated = service.update(id, certificate);
        return ResponseEntity.ok(updated);
    }

    /**
     * DELETE /certificates/{id} — Delete a certificate. Returns 204 No Content.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /certificates/skill/{skill} — Search by skill tag.
     */
    @GetMapping("/skill/{skill}")
    public ResponseEntity<List<Certificate>> bySkill(@PathVariable String skill) {
        if (skill == null || skill.isBlank()) {
            throw new BadRequestException("Skill parameter cannot be empty.");
        }
        return ResponseEntity.ok(service.searchBySkill(skill));
    }

    /**
     * GET /certificates/organization/{org} — Search by organization name.
     */
    @GetMapping("/organization/{org}")
    public ResponseEntity<List<Certificate>> byOrganization(@PathVariable String org) {
        if (org == null || org.isBlank()) {
            throw new BadRequestException("Organization parameter cannot be empty.");
        }
        return ResponseEntity.ok(service.searchByOrganization(org));
    }

    /**
     * GET /certificates/category/{category} — Search by category.
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Certificate>> byCategory(@PathVariable String category) {
        if (category == null || category.isBlank()) {
            throw new BadRequestException("Category parameter cannot be empty.");
        }
        return ResponseEntity.ok(service.searchByCategory(category));
    }

    /**
     * GET /certificates/expiring — Certificates expiring within next 30 days.
     */
    @GetMapping("/expiring")
    public ResponseEntity<List<Certificate>> expiringSoon() {
        return ResponseEntity.ok(service.getExpiringSoon());
    }

    /**
     * GET /certificates/user/{userId} — All certificates for a specific user.
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Certificate>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getByUserId(userId));
    }
}
