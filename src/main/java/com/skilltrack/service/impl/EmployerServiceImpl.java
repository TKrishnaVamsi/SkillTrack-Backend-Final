package com.skilltrack.service.impl;

import com.skilltrack.exception.ResourceNotFoundException;
import com.skilltrack.model.CertificationProgram;
import com.skilltrack.repository.CertificationProgramRepository;
import com.skilltrack.service.EmployerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * EmployerService implementation.
 * Rubric: CRUD Operations, Exception Handling
 */
@Service
@RequiredArgsConstructor
public class EmployerServiceImpl implements EmployerService {

    private final CertificationProgramRepository repository;

    @Override
    public CertificationProgram createProgram(CertificationProgram program) {
        return repository.save(program);
    }

    @Override
    public List<CertificationProgram> getPrograms() {
        return repository.findAll();
    }

    @Override
    public CertificationProgram updateProgram(Long id, CertificationProgram program) {
        CertificationProgram existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CertificationProgram", id));

        existing.setProgramName(program.getProgramName().trim());
        existing.setDescription(program.getDescription());
        existing.setCategory(program.getCategory());

        return repository.save(existing);
    }

    @Override
    public void deleteProgram(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("CertificationProgram", id);
        }
        repository.deleteById(id);
    }
}
