package com.smartirrigation.admin.dashboard;

import com.smartirrigation.admin.dashboard.dto.DashboardSummaryResponse;
import com.smartirrigation.admin.repository.AlertRepository;
import com.smartirrigation.admin.repository.DeviceRepository;
import com.smartirrigation.admin.repository.PumpLogRepository;
import com.smartirrigation.admin.repository.SensorReadingRepository;
import com.smartirrigation.admin.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Builds the dashboard summary purely from count-style repository queries.
 * Every repository used here (Postgres via JPA, MongoDB via Spring Data
 * Mongo) exposes no write operations for the entities/documents involved,
 * so this service has no way to mutate any data — it only reads counts.
 */
@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UserRepository userRepository;
    private final DeviceRepository deviceRepository;
    private final AlertRepository alertRepository;
    private final PumpLogRepository pumpLogRepository;
    private final SensorReadingRepository sensorReadingRepository;

    public DashboardSummaryResponse getSummary() {
        return new DashboardSummaryResponse(
                userRepository.count(),
                userRepository.countByActiveTrue(),
                deviceRepository.count(),
                deviceRepository.countByActiveTrue(),
                alertRepository.count(),
                sensorReadingRepository.count(),
                pumpLogRepository.count()
        );
    }

}
