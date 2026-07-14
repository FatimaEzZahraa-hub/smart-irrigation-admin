package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.document.SensorReading;
import com.smartirrigation.admin.repository.projection.LabelCountProjection;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.repository.Repository;

import java.time.Instant;
import java.util.List;

/**
 * Extends the plain Spring Data marker interface (not MongoRepository), so
 * only the methods declared below exist — there is no save(), insert(),
 * delete(), or deleteAll() anywhere in this interface, and therefore nowhere
 * in the admin module that can write to MongoDB. Backed by the existing
 * "sensor_readings" collection, owned and written exclusively by the Express
 * backend. Every method here is read-only: simple counts plus one
 * aggregation ($group/$project/$sort only, no $merge/$out stage that could
 * write a result back into MongoDB).
 */
public interface SensorReadingRepository extends Repository<SensorReading, String> {

    long count();

    long countByDeviceId(String deviceId);

    long countByCreatedAtBetween(Instant start, Instant end);

    @Aggregation(pipeline = {
            "{ '$group': { '_id': '$deviceId', 'count': { '$sum': 1 } } }",
            "{ '$project': { '_id': 0, 'label': '$_id', 'count': 1 } }",
            "{ '$sort': { 'count': -1 } }"
    })
    List<LabelCountProjection> countReadingsPerDevice();

}
