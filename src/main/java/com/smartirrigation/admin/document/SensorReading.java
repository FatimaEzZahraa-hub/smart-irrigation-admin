package com.smartirrigation.admin.document;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/**
 * Read-only mapping of the existing "sensor_readings" collection, written
 * exclusively by the Express backend (see
 * smart-irrigation-api/src/models/mongo/SensorReading.js). Field names match
 * that Mongoose schema exactly. No @Indexed annotations are used here and
 * auto-index-creation is disabled (application.yml) — this class is never
 * used to save/insert/update/delete, only to back count queries, so it
 * cannot trigger creation of the collection or any index.
 */
@Document(collection = "sensor_readings")
@Getter
@Setter
public class SensorReading {

    @Id
    private String id;

    private String deviceId;

    private Double soilMoisture;

    private Double temperature;

    private Double airHumidity;

    private Instant createdAt;

}
