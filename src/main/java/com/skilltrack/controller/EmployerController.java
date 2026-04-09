package com.skilltrack.controller;

import com.skilltrack.model.CertificationProgram;
import com.skilltrack.service.EmployerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employer")
@CrossOrigin
@RequiredArgsConstructor
public class EmployerController {

    private final EmployerService service;

    @PostMapping
    public CertificationProgram create(@RequestBody CertificationProgram program) {
        return service.createProgram(program);
    }

    @GetMapping
    public List<CertificationProgram> getAll() {
        return service.getPrograms();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteProgram(id);
    }

}
