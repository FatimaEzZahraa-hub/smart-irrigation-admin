package com.smartirrigation.admin.dashboard.dto;

/**
 * Plain response DTO for GET /api/admin/dashboard/summary. Returned instead
 * of any JPA entity or Mongo document so the API contract never leaks
 * persistence details (e.g. password_hash, api_key) and stays stable even if
 * the underlying tables change shape.
 */
public record DashboardSummaryResponse(
        long totalUsers,
        long activeUsers,
        long totalDevices,
        long activeDevices,
        long totalAlerts,
        long totalSensorReadings,
        long totalPumpActivations
) {
}
