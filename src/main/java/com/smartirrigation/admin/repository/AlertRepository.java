package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.entity.Alert;
import com.smartirrigation.admin.repository.projection.LabelCountProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Exposes exactly what the admin module needs: list/view/filter alerts,
 * resolve/unresolve them, and delete old resolved ones. save() exists only
 * to persist the resolved/resolvedAt toggle (see Alert's @DynamicUpdate) —
 * no method here ever creates an alert or changes its message/severity/type.
 */
public interface AlertRepository extends Repository<Alert, UUID> {

    List<Alert> findAll();

    Optional<Alert> findById(UUID id);

    Alert save(Alert alert);

    void deleteById(UUID id);

    long count();

    long deleteByResolvedTrueAndCreatedAtBefore(OffsetDateTime cutoff);

    @Query("""
            SELECT a FROM Alert a
            WHERE (:severity IS NULL OR a.severity = :severity)
            AND (:resolved IS NULL OR a.resolved = :resolved)
            AND (:search IS NULL
                 OR LOWER(a.message) LIKE LOWER(CONCAT('%', :search, '%'))
                 OR LOWER(a.alertType) LIKE LOWER(CONCAT('%', :search, '%')))
            ORDER BY a.createdAt DESC
            """)
    List<Alert> search(@Param("severity") String severity,
                        @Param("resolved") Boolean resolved,
                        @Param("search") String search);

    @Query(value = """
            SELECT severity AS label, COUNT(*) AS count
            FROM alerts
            GROUP BY 1
            ORDER BY 2 DESC
            """, nativeQuery = true)
    List<LabelCountProjection> countAlertsBySeverity();

}
