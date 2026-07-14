package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.entity.Device;
import com.smartirrigation.admin.repository.projection.LabelCountProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Exposes exactly what the admin module needs: list/view devices, persist
 * the activate/deactivate toggle, and read the devices-by-zone statistic.
 * There is no delete method — device deletion is not an admin feature.
 */
public interface DeviceRepository extends Repository<Device, UUID> {

    List<Device> findAll();

    Optional<Device> findById(UUID id);

    Device save(Device device);

    long count();

    long countByActiveTrue();

    @Query(value = """
            SELECT COALESCE(location, 'Unknown') AS label, COUNT(*) AS count
            FROM devices
            GROUP BY 1
            ORDER BY 2 DESC
            """, nativeQuery = true)
    List<LabelCountProjection> countDevicesByZone();

}
