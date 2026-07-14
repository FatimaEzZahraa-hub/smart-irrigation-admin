package com.smartirrigation.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Maps the existing "pump_logs" table exactly. Read-only from the admin
 * module's perspective — used later only to compute the "pump activations"
 * statistic. No save/delete capability is exposed anywhere.
 */
@Entity
@Table(name = "pump_logs")
@Getter
@Setter
@NoArgsConstructor
public class PumpLog {

    @Id
    private UUID id;

    @Column(name = "device_id", nullable = false)
    private UUID deviceId;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "triggered_by", nullable = false)
    private String triggeredBy;

    @Column(name = "triggered_at", nullable = false, updatable = false)
    private OffsetDateTime triggeredAt;

}
