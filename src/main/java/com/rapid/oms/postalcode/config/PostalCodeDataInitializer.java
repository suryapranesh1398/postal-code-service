package com.rapid.oms.postalcode.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Runs once on startup to:
 * 1. Remove duplicate zipCode documents (keep the first inserted per zipCode)
 * 2. Ensure the unique index on zipCode exists
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PostalCodeDataInitializer {

    private final MongoTemplate mongoTemplate;

    @EventListener(ApplicationReadyEvent.class)
    public void deduplicateAndEnsureIndex() {
        String collection = "postal_codes";
        log.info("[PostalCodeDataInitializer] Checking for duplicate zipCodes in collection: {}", collection);

        // Aggregate to find all zipCodes that have more than one document
        List<String> duplicateZipCodes = mongoTemplate.getDb()
                .getCollection(collection)
                .aggregate(List.of(
                        new org.bson.Document("$group", new org.bson.Document("_id", "$zipCode")
                                .append("count", new org.bson.Document("$sum", 1))
                                .append("ids", new org.bson.Document("$push", "$_id"))),
                        new org.bson.Document("$match", new org.bson.Document("count",
                                new org.bson.Document("$gt", 1)))
                ))
                .into(new java.util.ArrayList<>())
                .stream()
                .map(doc -> doc.getString("_id"))
                .toList();

        if (duplicateZipCodes.isEmpty()) {
            log.info("[PostalCodeDataInitializer] No duplicate zipCodes found.");
        } else {
            log.warn("[PostalCodeDataInitializer] Found {} zipCodes with duplicates. Deduplicating...",
                    duplicateZipCodes.size());

            int removed = 0;
            for (String zipCode : duplicateZipCodes) {
                // Find all documents for this zipCode, sorted by _id (oldest first)
                List<?> docs = mongoTemplate.find(
                        new Query(Criteria.where("zipCode").is(zipCode))
                                .with(Sort.by(Sort.Direction.ASC, "_id")),
                        org.bson.Document.class,
                        collection);

                // Keep the first (oldest), delete the rest
                for (int i = 1; i < docs.size(); i++) {
                    org.bson.Document dup = (org.bson.Document) docs.get(i);
                    mongoTemplate.remove(
                            new Query(Criteria.where("_id").is(dup.getObjectId("_id"))),
                            collection);
                    removed++;
                }
            }
            log.info("[PostalCodeDataInitializer] Removed {} duplicate documents.", removed);
        }

        // Ensure unique index on zipCode
        try {
            mongoTemplate.indexOps(collection)
                    .ensureIndex(new Index().on("zipCode", Sort.Direction.ASC).unique().named("zipCode"));
            log.info("[PostalCodeDataInitializer] Unique index on zipCode ensured.");
        } catch (Exception e) {
            log.error("[PostalCodeDataInitializer] Failed to create unique index on zipCode: {}", e.getMessage());
        }

        // Ensure composite index on countryCode + stateCode
        try {
            mongoTemplate.indexOps(collection)
                    .ensureIndex(new Index()
                            .on("countryCode", Sort.Direction.ASC)
                            .on("stateCode", Sort.Direction.ASC)
                            .named("idx_country_state"));
            log.info("[PostalCodeDataInitializer] Composite index on countryCode+stateCode ensured.");
        } catch (Exception e) {
            log.error("[PostalCodeDataInitializer] Failed to create composite index on countryCode+stateCode: {}", e.getMessage());
        }
    }
}
