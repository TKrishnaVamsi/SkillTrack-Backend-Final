package com.skilltrack.controller;

import com.skilltrack.exception.BadRequestException;
import com.skilltrack.model.CertificationProgram;
import com.skilltrack.service.EmployerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CRUD controller for CertificationProgram (Employer module).
 * Rubric: CRUD Operations, API Integration, Exception Handling
 */
@RestController
@RequestMapping("/employer")
@RequiredArgsConstructor
public class EmployerController {

    private final EmployerService service;

    /**
     * POST /employer — Create a certification program. Returns 201 Created.
     * Throws 400 if program name is missing or too short.
     */
    @PostMapping
    public ResponseEntity<CertificationProgram> create(@RequestBody CertificationProgram program) {

        if (program.getProgramName() == null || program.getProgramName().isBlank()) {
            throw new BadRequestException("Program name is required.");
        }
        if (program.getProgramName().trim().length() < 3) {
            throw new BadRequestException("Program name must be at least 3 characters.");
        }

        program.setProgramName(program.getProgramName().trim());

        CertificationProgram saved = service.createProgram(program);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * GET /employer — Retrieve all certification programs.
     */
    @GetMapping
    public ResponseEntity<List<CertificationProgram>> getAll() {
        return ResponseEntity.ok(service.getPrograms());
    }

    /**
     * PUT /employer/{id} — Update a certification program.
     * Throws 400 for invalid input, 404 if not found.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CertificationProgram> update(@PathVariable Long id,
                                                       @RequestBody CertificationProgram program) {

        if (program.getProgramName() == null || program.getProgramName().isBlank()) {
            throw new BadRequestException("Program name is required.");
        }
        if (program.getProgramName().trim().length() < 3) {
            throw new BadRequestException("Program name must be at least 3 characters.");
        }

        CertificationProgram updated = service.updateProgram(id, program);
        return ResponseEntity.ok(updated);
    }

    /**
     * DELETE /employer/{id} — Delete a certification program. Returns 204 No Content.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteProgram(id);
        return ResponseEntity.noContent().build();
    }
}
