package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.entity.PumpLog;
import com.smartirrigation.admin.repository.projection.LabelCountProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Read-only. Pump logs feed the "pump activations" statistic only — the admin
 * module never creates, edits, or deletes them.
 */
public interface PumpLogRepository extends Repository<PumpLog, UUID> {

    List<PumpLog> findAll();

    long count();

    @Query(value = """
            SELECT to_char(date_trunc('day', triggered_at), 'YYYY-MM-DD') AS label, COUNT(*) AS count
            FROM pump_logs
            WHERE action = 'ON'
            GROUP BY 1
            ORDER BY 1
            """, nativeQuery = true)
    List<LabelCountProjection> countPumpActivationsByDay();

}
