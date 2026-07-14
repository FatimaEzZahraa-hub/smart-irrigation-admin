package com.smartirrigation.admin.alert;

import com.smartirrigation.admin.alert.dto.AlertResponse;
import com.smartirrigation.admin.entity.Alert;
import com.smartirrigation.admin.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Admin-facing alert operations: list/filter, view, resolve, unresolve,
 * delete-old. This service never constructs a new Alert and never calls
 * setMessage()/setSeverity()/setAlertType() — the only fields it ever writes
 * are "resolved" and "resolvedAt". Alerts are created exclusively by the
 * Express backend.
 */
@Service
@RequiredArgsConstructor
public class AlertAdminService {

    private final AlertRepository alertRepository;

    public List<AlertResponse> getAlerts(String severity, Boolean resolved, String search) {
        return alertRepository.search(severity, resolved, search)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AlertResponse getAlertById(UUID id) {
        return toResponse(findAlertOrThrow(id));
    }

    public AlertResponse resolveAlert(UUID id) {
        Alert alert = findAlertOrThrow(id);
        alert.setResolved(true);
        alert.setResolvedAt(OffsetDateTime.now());
        return toResponse(alertRepository.save(alert));
    }

    public AlertResponse unresolveAlert(UUID id) {
        Alert alert = findAlertOrThrow(id);
        alert.setResolved(false);
        alert.setResolvedAt(null);
        return toResponse(alertRepository.save(alert));
    }

    @Transactional
    public long deleteOlderThan(int days) {
        if (days <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "days must be a positive number");
        }

        OffsetDateTime cutoff = OffsetDateTime.now().minusDays(days);
        return alertRepository.deleteByResolvedTrueAndCreatedAtBefore(cutoff);
    }

    private Alert findAlertOrThrow(UUID id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Alert not found"));
    }

    private AlertResponse toResponse(Alert alert) {
        return new AlertResponse(
                alert.getId(),
                alert.getDeviceId(),
                alert.getAlertType(),
                alert.getMessage(),
                alert.getSeverity(),
                alert.isResolved(),
                alert.getResolvedAt(),
                alert.getCreatedAt()
        );
    }

}
