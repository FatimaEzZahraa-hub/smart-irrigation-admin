package com.smartirrigation.admin.repository.projection;

/**
 * Generic (label, count) projection shared by every "group by X, count"
 * query in this module (users-per-month, devices-by-zone,
 * alerts-by-severity, pump-activations-by-day, sensor-readings-per-device).
 * Each query aliases its grouped column as "label" and its aggregate as
 * "count" so Spring Data can bind the row directly to this one interface —
 * read-only by construction, since a projection has no setters.
 */
public interface LabelCountProjection {

    String getLabel();

    Long getCount();

}
