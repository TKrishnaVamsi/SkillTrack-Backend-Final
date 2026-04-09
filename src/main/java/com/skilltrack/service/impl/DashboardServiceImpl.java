package com.skilltrack.service.impl;

import com.skilltrack.model.Certificate;
import com.skilltrack.repository.CertificateRepository;
import com.skilltrack.repository.UserRepository;
import com.skilltrack.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final CertificateRepository certificateRepository;

    public Map<String, Object> getDashboard() {

        Map<String, Object> data = new HashMap<>();

        List<Certificate> certificates = certificateRepository.findAll();

        data.put("totalUsers", userRepository.count());
        data.put("totalCertificates", certificates.size());

        data.put("recentCertificates",
                certificates.stream()
                        .limit(5)
                        .collect(Collectors.toList()));

        data.put("expiringCertificates",
                certificates.stream()
                        .filter(c -> c.getExpiryDate() != null &&
                                c.getExpiryDate().isBefore(LocalDate.now().plusDays(30)))
                        .collect(Collectors.toList()));

        return data;
    }
}
