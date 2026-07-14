package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.entity.DeviceSettings;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Read-only by design: no save method exists here, so the admin module has no
 * structural way to modify irrigation settings — matching the requirement
 * that admin supervision must never touch IoT configuration.
 */
public interface DeviceSettingsRepository extends Repository<DeviceSettings, UUID> {

    List<DeviceSettings> findAll();

    Optional<DeviceSettings> findById(UUID id);

}
