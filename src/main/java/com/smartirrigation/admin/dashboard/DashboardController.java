package com.smartirrigation.admin.dashboard;

import com.smartirrigation.admin.dashboard.dto.DashboardSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the single dashboard summary endpoint. Like every /api/admin/**
 * path other than /api/admin/auth/login, this requires a valid admin JWT
 * (enforced by the existing SecurityConfig filter chain) — nothing new was
 * added to security for this endpoint.
 */
@RestController
@RequestMapping("/api/admin/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary() {
        return dashboardService.getSummary();
    }

}
