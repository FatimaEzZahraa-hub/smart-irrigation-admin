package com.smartirrigation.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Maps the existing "alerts" table exactly. "device_id" is kept as a plain
 * UUID column (see Device entity note). The admin module only ever calls
 * setResolved()/setResolvedAt() (the resolve/unresolve feature) — it never
 * calls setMessage(), setSeverity(), or setAlertType(). @DynamicUpdate
 * ensures save() only issues an UPDATE for the fields actually changed, so
 * message/severity/alert_type are never rewritten even to their own value.
 */
@Entity
@Table(name = "alerts")
@DynamicUpdate
@Getter
@Setter
@NoArgsConstructor
public class Alert {

    @Id
    private UUID id;

    @Column(name = "device_id", nullable = false)
    private UUID deviceId;

    @Column(name = "alert_type", nullable = false)
    private String alertType;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "severity", nullable = false)
    private String severity;

    @Column(name = "resolved", nullable = false)
    private boolean resolved;

    @Column(name = "resolved_at")
    private OffsetDateTime resolvedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

}
