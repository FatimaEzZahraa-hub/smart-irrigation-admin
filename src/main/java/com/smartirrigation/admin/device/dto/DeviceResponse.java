package com.smartirrigation.admin.device.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Admin-facing view of a device. Deliberately omits api_key — like a
 * password, it authenticates the physical device (ESP32) to Express, so it
 * is never returned by this module, matching the same reasoning that
 * excludes password_hash from UserResponse. "mode" is included for display
 * only; no endpoint in this module ever sets it.
 */
public record DeviceResponse(
        UUID id,
        UUID userId,
        String name,
        String location,
        BigDecimal latitude,
        BigDecimal longitude,
        String mode,
        boolean active,
        OffsetDateTime lastConnection,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}
