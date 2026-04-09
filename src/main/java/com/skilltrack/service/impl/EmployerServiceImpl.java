package com.skilltrack.service.impl;

import com.skilltrack.model.CertificationProgram;
import com.skilltrack.repository.CertificationProgramRepository;
import com.skilltrack.service.EmployerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployerServiceImpl implements EmployerService {

    private final CertificationProgramRepository repository;

    public CertificationProgram createProgram(CertificationProgram program) {
        return repository.save(program);
    }

    public List<CertificationProgram> getPrograms() {
        return repository.findAll();
    }

    public void deleteProgram(Long id) {
        repository.deleteById(id);
    }

}
