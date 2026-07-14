package com.smartirrigation.admin.config;

import com.smartirrigation.admin.repository.SensorReadingRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * This module mixes Spring Data JPA (PostgreSQL) and Spring Data MongoDB
 * repositories in the same project. Spring Boot can disambiguate the two on
 * its own (JPA repositories reference @Entity types, Mongo repositories
 * reference @Document types), but this explicit declaration removes any
 * doubt about which repository is backed by MongoDB and keeps the read-only
 * Mongo surface easy to audit: only SensorReadingRepository (count-only,
 * see its Javadoc) ever talks to MongoDB.
 *
 * The actual connection (URI, database, auto-index-creation=false) comes
 * from spring.data.mongodb.* in application.yml — this class does not open,
 * override, or configure that connection itself.
 */
@Configuration
@EnableMongoRepositories(basePackageClasses = SensorReadingRepository.class)
public class MongoConfig {
}
