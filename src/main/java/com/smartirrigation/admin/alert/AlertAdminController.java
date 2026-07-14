package com.smartirrigation.admin.alert;

import com.smartirrigation.admin.alert.dto.AlertResponse;
import com.smartirrigation.admin.alert.dto.DeletedAlertsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * Alert supervision for admins: list/filter, view, resolve, unresolve,
 * delete-old only. No route here accepts a message, severity, or alert type
 * body — there is nothing to bind such a value to even if a client sent one.
 * Protected by the existing JWT filter chain (SecurityConfig).
 */
@RestController
@RequestMapping("/api/admin/alerts")
@RequiredArgsConstructor
public class AlertAdminController {

    private final AlertAdminService alertAdminService;

    @GetMapping
    public List<AlertResponse> getAlerts(
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) Boolean resolved,
            @RequestParam(required = false) String search) {
        return alertAdminService.getAlerts(severity, resolved, search);
    }

    @GetMapping("/{id}")
    public AlertResponse getAlertById(@PathVariable UUID id) {
        return alertAdminService.getAlertById(id);
    }

    @PatchMapping("/{id}/resolve")
    public AlertResponse resolveAlert(@PathVariable UUID id) {
        return alertAdminService.resolveAlert(id);
    }

    @PatchMapping("/{id}/unresolve")
    public AlertResponse unresolveAlert(@PathVariable UUID id) {
        return alertAdminService.unresolveAlert(id);
    }

    @DeleteMapping("/older-than/{days}")
    public DeletedAlertsResponse deleteOlderThan(@PathVariable int days) {
        return new DeletedAlertsResponse(alertAdminService.deleteOlderThan(days));
    }

}
