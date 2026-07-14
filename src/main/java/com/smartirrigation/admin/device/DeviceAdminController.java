package com.smartirrigation.admin.device;

import com.smartirrigation.admin.device.dto.DeviceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * Device supervision for admins: list, view, activate, deactivate only.
 * No route here accepts a mode, api key, coordinates, or any irrigation/IoT
 * parameter — there is nothing to bind such a value to even if a client sent
 * one. Protected by the existing JWT filter chain (SecurityConfig).
 */
@RestController
@RequestMapping("/api/admin/devices")
@RequiredArgsConstructor
public class DeviceAdminController {

    private final DeviceAdminService deviceAdminService;

    @GetMapping
    public List<DeviceResponse> getAllDevices() {
        return deviceAdminService.getAllDevices();
    }

    @GetMapping("/{id}")
    public DeviceResponse getDeviceById(@PathVariable UUID id) {
        return deviceAdminService.getDeviceById(id);
    }

    @PatchMapping("/{id}/activate")
    public DeviceResponse activateDevice(@PathVariable UUID id) {
        return deviceAdminService.activateDevice(id);
    }

    @PatchMapping("/{id}/deactivate")
    public DeviceResponse deactivateDevice(@PathVariable UUID id) {
        return deviceAdminService.deactivateDevice(id);
    }

}
