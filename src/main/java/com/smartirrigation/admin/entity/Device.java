package com.smartirrigation.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Maps the existing "devices" table exactly. The "user_id" foreign key is kept
 * as a plain UUID column rather than a @ManyToOne relationship, to avoid
 * lazy-loading/N+1 concerns in a read-heavy admin panel — a JPQL join can be
 * added later if a specific admin query needs it. @DynamicUpdate limits
 * UPDATEs to only the fields actually changed (i.e. "is_active"), never
 * touching "mode" or other irrigation-related columns.
 */
@Entity
@Table(name = "devices")
@DynamicUpdate
@Getter
@Setter
@NoArgsConstructor
public class Device {

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location")
    private String location;

    @Column(name = "latitude")
    private BigDecimal latitude;

    @Column(name = "longitude")
    private BigDecimal longitude;

    @Column(name = "api_key", nullable = false, unique = true)
    private String apiKey;

    @Column(name = "mode", nullable = false)
    private String mode;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @Column(name = "last_connection")
    private OffsetDateTime lastConnection;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

}
