package com.smartirrigation.admin.alert.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Admin-facing view of an alert. No field is ever excluded here (alerts
 * carry no secrets), but this DTO still keeps the API contract independent
 * of the Alert entity's persistence mapping.
 */
public record AlertResponse(
        UUID id,
        UUID deviceId,
        String alertType,
        String message,
        String severity,
        boolean resolved,
        OffsetDateTime resolvedAt,
        OffsetDateTime createdAt
) {
}
