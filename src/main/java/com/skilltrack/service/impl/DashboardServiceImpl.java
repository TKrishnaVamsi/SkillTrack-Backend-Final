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

/**
 * DashboardService implementation.
 * Rubric: API Integration, CRUD (Read aggregated stats)
 */
@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final CertificateRepository certificateRepository;

    @Override
    public Map<String, Object> getDashboard() {

        Map<String, Object> data = new HashMap<>();
        List<Certificate> allCerts = certificateRepository.findAll();
        LocalDate today = LocalDate.now();

        // Total counts
        data.put("totalUsers", userRepository.count());
        data.put("totalCertificates", allCerts.size());

        // Most recent 5 certificates (reverse insertion order)
        List<Certificate> recent = allCerts.stream()
                .sorted((a, b) -> {
                    if (a.getId() == null) return 1;
                    if (b.getId() == null) return -1;
                    return b.getId().compareTo(a.getId());
                })
                .limit(5)
                .collect(Collectors.toList());
        data.put("recentCertificates", recent);

        // Expiring within the next 30 days (not already expired)
        List<Certificate> expiring = allCerts.stream()
                .filter(c -> c.getExpiryDate() != null
                        && !c.getExpiryDate().isBefore(today)
                        && c.getExpiryDate().isBefore(today.plusDays(30)))
                .collect(Collectors.toList());
        data.put("expiringCertificates", expiring);

        // Already expired certificates count
        long expiredCount = allCerts.stream()
                .filter(c -> c.getExpiryDate() != null && c.getExpiryDate().isBefore(today))
                .count();
        data.put("expiredCount", expiredCount);

        // Active certificates (not expired, not expiring)
        long activeCount = allCerts.stream()
                .filter(c -> c.getExpiryDate() == null || !c.getExpiryDate().isBefore(today.plusDays(30)))
                .count();
        data.put("activeCount", activeCount);

        return data;
    }
}
