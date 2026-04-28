package com.skilltrack.service;

import com.skilltrack.model.CertificationProgram;

import java.util.List;

public interface EmployerService {

    CertificationProgram createProgram(CertificationProgram program);

    List<CertificationProgram> getPrograms();

    CertificationProgram updateProgram(Long id, CertificationProgram program);

    void deleteProgram(Long id);
}
