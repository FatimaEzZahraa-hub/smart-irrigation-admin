package com.smartirrigation.admin.alert.dto;

/**
 * Response for DELETE /api/admin/alerts/older-than/{days} — reports how many
 * rows were actually removed, rather than returning any alert data.
 */
public record DeletedAlertsResponse(long deletedCount) {
}
