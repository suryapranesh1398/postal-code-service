package com.rapid.oms.postalcode.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * MongoDB configuration for postal code service
 */
@Configuration
@EnableMongoAuditing
public class MongoConfig {
    // Additional MongoDB configuration can be added here if needed
}
