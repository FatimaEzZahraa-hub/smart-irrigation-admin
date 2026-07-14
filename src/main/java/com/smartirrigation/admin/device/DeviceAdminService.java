package com.smartirrigation.admin.device;

import com.smartirrigation.admin.device.dto.DeviceResponse;
import com.smartirrigation.admin.entity.Device;
import com.smartirrigation.admin.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

/**
 * Admin-facing device operations: list, view, activate, deactivate. The
 * only field this service ever writes is "active" (is_active). It never
 * calls setMode, setApiKey, setLatitude/setLongitude, or any other setter,
 * and it never touches DeviceSettingsRepository, PumpLogRepository, or
 * SensorReadingRepository — supervision only, no irrigation/IoT control.
 */
@Service
@RequiredArgsConstructor
public class DeviceAdminService {

    private final DeviceRepository deviceRepository;

    public List<DeviceResponse> getAllDevices() {
        return deviceRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DeviceResponse getDeviceById(UUID id) {
        return toResponse(findDeviceOrThrow(id));
    }

    public DeviceResponse activateDevice(UUID id) {
        Device device = findDeviceOrThrow(id);
        device.setActive(true);
        return toResponse(deviceRepository.save(device));
    }

    public DeviceResponse deactivateDevice(UUID id) {
        Device device = findDeviceOrThrow(id);
        device.setActive(false);
        return toResponse(deviceRepository.save(device));
    }

    private Device findDeviceOrThrow(UUID id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Device not found"));
    }

    private DeviceResponse toResponse(Device device) {
        return new DeviceResponse(
                device.getId(),
                device.getUserId(),
                device.getName(),
                device.getLocation(),
                device.getLatitude(),
                device.getLongitude(),
                device.getMode(),
                device.isActive(),
                device.getLastConnection(),
                device.getCreatedAt(),
                device.getUpdatedAt()
        );
    }

}
