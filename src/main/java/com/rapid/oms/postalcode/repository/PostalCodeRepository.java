package com.rapid.oms.postalcode.repository;

import com.rapid.oms.postalcode.model.PostalCode;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostalCodeRepository extends MongoRepository<PostalCode, String> {
    
    /**
     * Find postal code by zip/postal code - returns first match (safe while duplicates may exist)
     */
    Optional<PostalCode> findFirstByZipCode(String zipCode);
    
    /**
     * Find all postal codes for a specific city
     */
    List<PostalCode> findByCity(String city);
    
    /**
     * Find all postal codes for a specific city (case-insensitive)
     */
    List<PostalCode> findByCityIgnoreCase(String city);
    
    /**
     * Find all postal codes for a specific state
     */
    List<PostalCode> findByState(String state);
    
    /**
     * Find all postal codes for a specific state code
     */
    List<PostalCode> findByStateCode(String stateCode);
    
    /**
     * Find all postal codes for a specific country
     */
    List<PostalCode> findByCountry(String country);
    
    /**
     * Find all postal codes for a specific country code
     */
    List<PostalCode> findByCountryCode(String countryCode);
    
    /**
     * Find postal codes by city and state
     */
    List<PostalCode> findByCityAndState(String city, String state);
    
    /**
     * Find postal codes by city and state (case-insensitive)
     */
    List<PostalCode> findByCityIgnoreCaseAndStateIgnoreCase(String city, String state);
    
    /**
     * Find postal codes by state and country
     */
    List<PostalCode> findByStateAndCountry(String state, String country);
    
    /**
     * Find postal codes within a specific GMT offset
     */
    List<PostalCode> findByGmtOffset(String gmtOffset);
    
    /**
     * Find postal codes that observe DST
     */
    List<PostalCode> findByDstObserved(String dstObserved);
    
    /**
     * Check if postal code exists
     */
    boolean existsByZipCode(String zipCode);
    
    /**
     * Search postal codes by partial zip code match
     */
    @Query("{ 'zipCode': { $regex: ?0, $options: 'i' } }")
    List<PostalCode> findByZipCodeContaining(String zipCodePattern);
    
    /**
     * Find postal codes starting with a prefix
     */
    @Query("{ 'zipCode': { $regex: '^?0', $options: 'i' } }")
    List<PostalCode> findByZipCodeStartingWith(String prefix);
    
    /**
     * Find postal codes within a range (inclusive)
     */
    @Query("{ 'zipCode': { $gte: ?0, $lte: ?1 } }")
    List<PostalCode> findByZipCodeBetween(String zipStart, String zipEnd);
    
    /**
     * Check if any postal codes exist within a range
     */
    @Query(value = "{ 'zipCode': { $gte: ?0, $lte: ?1 } }", count = true)
    long countByZipCodeBetween(String zipStart, String zipEnd);
    
    /**
     * Check if any postal codes exist starting with a prefix
     */
    @Query(value = "{ 'zipCode': { $regex: '^?0', $options: 'i' } }", count = true)
    long countByZipCodeStartingWith(String prefix);
    
    /**
     * Check if state code exists
     */
    boolean existsByStateCode(String stateCode);
    
    /**
     * Check if country code exists
     */
    boolean existsByCountryCode(String countryCode);
    
    /**
     * Get distinct state codes
     */
    @Query(value = "{}", fields = "{ 'stateCode': 1 }")
    List<PostalCode> findDistinctStateCodes();
    
    /**
     * Get distinct country codes
     */
    @Query(value = "{}", fields = "{ 'countryCode': 1 }")
    List<PostalCode> findDistinctCountryCodes();

    /**
     * Find postal codes within a lat/lng bounding box.
     * Uses $toDouble to cast the String latitude/longitude fields for numeric range comparison.
     * Used as a fast pre-filter before applying the exact Haversine distance calculation.
     */
    @Query("{ '$expr': { '$and': [ { '$gte': [{ '$toDouble': '$latitude' }, ?0] }, { '$lte': [{ '$toDouble': '$latitude' }, ?1] }, { '$gte': [{ '$toDouble': '$longitude' }, ?2] }, { '$lte': [{ '$toDouble': '$longitude' }, ?3] } ] } }")
    List<PostalCode> findByLatLngBounds(double minLat, double maxLat, double minLng, double maxLng);
}
