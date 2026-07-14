package com.smartirrigation.admin.user.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Admin-facing view of a user. Deliberately omits password_hash — this DTO
 * is the only shape ever returned by the user management endpoints, so the
 * hash can never leave the service layer.
 */
public record UserResponse(
        UUID id,
        String email,
        String username,
        boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}
