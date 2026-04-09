package com.skilltrack.controller;

import com.skilltrack.model.Certificate;
import com.skilltrack.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/certificates")
@CrossOrigin
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService service;

    @PostMapping
    public Certificate save(@RequestBody Certificate certificate) {
        return service.save(certificate);
    }

    @GetMapping
    public List<Certificate> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Certificate update(@PathVariable Long id,
                              @RequestBody Certificate certificate) {
        return service.update(id, certificate);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    
    @GetMapping("/skill/{skill}")
    public List<Certificate> skill(@PathVariable String skill) {
        return service.searchBySkill(skill);
    }

    @GetMapping("/organization/{org}")
    public List<Certificate> org(@PathVariable String org) {
        return service.searchByOrganization(org);
    }

    @GetMapping("/category/{category}")
    public List<Certificate> category(@PathVariable String category) {
        return service.searchByCategory(category);
    }

}