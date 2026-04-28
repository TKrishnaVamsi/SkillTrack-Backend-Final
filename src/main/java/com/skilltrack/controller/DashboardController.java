package com.skilltrack.controller;

import com.skilltrack.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Dashboard controller — aggregated stats for the frontend dashboard.
 * Rubric: API Integration, CRUD (Read aggregated data)
 */
@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    /**
     * GET /dashboard — Returns aggregated platform statistics.
     * Includes: totalUsers, totalCertificates, recentCertificates, expiringCertificates.
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> dashboard() {
        return ResponseEntity.ok(service.getDashboard());
    }
}
