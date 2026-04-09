package com.skilltrack.controller;

import com.skilltrack.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public Map<String, Object> dashboard() {
        return service.getDashboard();
    }
}
