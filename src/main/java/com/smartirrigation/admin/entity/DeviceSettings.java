package com.smartirrigation.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Maps the existing "device_settings" table exactly. This is irrigation
 * configuration (humidity threshold, irrigation duration, rain-skip), which
 * the admin module must never modify. DeviceSettingsRepository intentionally
 * exposes no save() method, so there is no code path in this project that
 * could write to this table.
 */
@Entity
@Table(name = "device_settings")
@Getter
@Setter
@NoArgsConstructor
public class DeviceSettings {

    @Id
    private UUID id;

    @Column(name = "device_id", nullable = false, unique = true)
    private UUID deviceId;

    @Column(name = "humidity_threshold", nullable = false)
    private BigDecimal humidityThreshold;

    @Column(name = "irrigation_duration_minutes", nullable = false)
    private Integer irrigationDurationMinutes;

    @Column(name = "is_rain_skip_enabled", nullable = false)
    private boolean rainSkipEnabled;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

}
