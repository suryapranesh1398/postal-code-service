package com.rapid.oms.postalcode.service;

import com.rapid.oms.postalcode.exception.PostalCodeNotFoundException;
import com.rapid.oms.postalcode.model.PostalCode;
import com.rapid.oms.postalcode.repository.PostalCodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PostalCodeService {
    
    private final PostalCodeRepository postalCodeRepository;
    
    /**
     * Create a new postal code entry
     */
    public PostalCode createPostalCode(PostalCode postalCode) {
        log.info("Creating new postal code: {}", postalCode.getZipCode());
        
        // Check if poPostalCodeAlreadyExistsdy exists
        if (postalCodeRepository.existsByZipCode(postalCode.getZipCode())) {
            throw new IllegalArgumentException("Postal code already exists: " + postalCode.getZipCode());
        }
        
        postalCode.setCreatedAt(LocalDateTime.now());
        postalCode.setUpdatedAt(LocalDateTime.now());
        return postalCodeRepository.save(postalCode);
    }
    
    /**
     * Get postal code by ID
     */
    @SuppressWarnings("null")
    public Optional<PostalCode> getPostalCodeById(String id) {
        log.debug("Fetching postal code by id: {}", id);
        return postalCodeRepository.findById(Objects.requireNonNull(id, "id must not be null"));
    }
    
    /**
     * Get postal code by zip code
     */
    public Optional<PostalCode> getPostalCodeByZipCode(String zipCode) {
        log.debug("Fetching postal code by zip: {}", zipCode);
        return postalCodeRepository.findFirstByZipCode(zipCode);
    }
    
    /**
     * Get all postal codes
     */
    public List<PostalCode> getAllPostalCodes() {
        log.debug("Fetching all postal codes");
        return postalCodeRepository.findAll();
    }
    
    /**
     * Get postal codes by city
     */
    public List<PostalCode> getPostalCodesByCity(String city, boolean ignoreCase) {
        log.debug("Fetching postal codes for city: {}", city);
        return ignoreCase ? 
            postalCodeRepository.findByCityIgnoreCase(city) : 
            postalCodeRepository.findByCity(city);
    }
    
    /**
     * Get postal codes by state
     */
    public List<PostalCode> getPostalCodesByState(String state) {
        log.debug("Fetching postal codes for state: {}", state);
        return postalCodeRepository.findByState(state);
    }
    
    /**
     * Get postal codes by state code
     */
    public List<PostalCode> getPostalCodesByStateCode(String stateCode) {
        log.debug("Fetching postal codes for state code: {}", stateCode);
        return postalCodeRepository.findByStateCode(stateCode);
    }
    
    /**
     * Get postal codes by country
     */
    public List<PostalCode> getPostalCodesByCountry(String country) {
        log.debug("Fetching postal codes for country: {}", country);
        return postalCodeRepository.findByCountry(country);
    }
    
    /**
     * Get postal codes by country code
     */
    public List<PostalCode> getPostalCodesByCountryCode(String countryCode) {
        log.debug("Fetching postal codes for country code: {}", countryCode);
        return postalCodeRepository.findByCountryCode(countryCode);
    }
    
    /**
     * Get postal codes by city and state
     */
    public List<PostalCode> getPostalCodesByCityAndState(String city, String state, boolean ignoreCase) {
        log.debug("Fetching postal codes for city: {} and state: {}", city, state);
        return ignoreCase ?
            postalCodeRepository.findByCityIgnoreCaseAndStateIgnoreCase(city, state) :
            postalCodeRepository.findByCityAndState(city, state);
    }
    
    /**
     * Get postal codes by state and country
     */
    public List<PostalCode> getPostalCodesByStateAndCountry(String state, String country) {
        log.debug("Fetching postal codes for state: {} and country: {}", state, country);
        return postalCodeRepository.findByStateAndCountry(state, country);
    }
    
    /**
     * Get postal codes by GMT offset
     */
    public List<PostalCode> getPostalCodesByGmtOffset(String gmtOffset) {
        log.debug("Fetching postal codes for GMT offset: {}", gmtOffset);
        return postalCodeRepository.findByGmtOffset(gmtOffset);
    }
    
    /**
     * Get postal codes that observe DST
     */
    public List<PostalCode> getPostalCodesByDstObserved(String dstObserved) {
        log.debug("Fetching postal codes with DST observed: {}", dstObserved);
        return postalCodeRepository.findByDstObserved(dstObserved);
    }
    
    /**
     * Search postal codes by partial zip code
     */
    public List<PostalCode> searchPostalCodesByZipCode(String zipCodePattern) {
        log.debug("Searching postal codes with pattern: {}", zipCodePattern);
        return postalCodeRepository.findByZipCodeContaining(zipCodePattern);
    }
    
    /**
     * Update postal code
     */
    @SuppressWarnings("null")
    public PostalCode updatePostalCode(String id, PostalCode postalCodeUpdate) {
        log.info("Updating postal code: {}", id);
        return postalCodeRepository.findById(Objects.requireNonNull(id, "id must not be null"))
            .map(existingPostalCode -> {
                if (postalCodeUpdate.getCity() != null) {
                    existingPostalCode.setCity(postalCodeUpdate.getCity());
                }
                if (postalCodeUpdate.getState() != null) {
                    existingPostalCode.setState(postalCodeUpdate.getState());
                }
                if (postalCodeUpdate.getStateCode() != null) {
                    existingPostalCode.setStateCode(postalCodeUpdate.getStateCode());
                }
                if (postalCodeUpdate.getCountry() != null) {
                    existingPostalCode.setCountry(postalCodeUpdate.getCountry());
                }
                if (postalCodeUpdate.getCountryCode() != null) {
                    existingPostalCode.setCountryCode(postalCodeUpdate.getCountryCode());
                }
                if (postalCodeUpdate.getZipCode() != null) {
                    existingPostalCode.setZipCode(postalCodeUpdate.getZipCode());
                }
                if (postalCodeUpdate.getGmtOffset() != null) {
                    existingPostalCode.setGmtOffset(postalCodeUpdate.getGmtOffset());
                }
                if (postalCodeUpdate.getGmtOffsetDST() != null) {
                    existingPostalCode.setGmtOffsetDST(postalCodeUpdate.getGmtOffsetDST());
                }
                if (postalCodeUpdate.getDstObserved() != null) {
                    existingPostalCode.setDstObserved(postalCodeUpdate.getDstObserved());
                }
                if (postalCodeUpdate.getLatitude() != null) {
                    existingPostalCode.setLatitude(postalCodeUpdate.getLatitude());
                }
                if (postalCodeUpdate.getLongitude() != null) {
                    existingPostalCode.setLongitude(postalCodeUpdate.getLongitude());
                }
                existingPostalCode.setUpdatedAt(LocalDateTime.now());
                return postalCodeRepository.save(existingPostalCode);
            })
            .orElseThrow(() -> new PostalCodeNotFoundException("Postal code not found with id: " + id));
    }
    
    /**
     * Delete postal code by ID
     */
    @SuppressWarnings("null")
    public void deletePostalCode(String id) {
        log.info("Deleting postal code: {}", id);
        postalCodeRepository.deleteById(Objects.requireNonNull(id, "id must not be null"));
    }
    
    /**
     * Delete postal code by zip code
     */
    @SuppressWarnings("null")
    public void deletePostalCodeByZipCode(String zipCode) {
        log.info("Deleting postal code by zip: {}", zipCode);
        postalCodeRepository.findFirstByZipCode(zipCode)
            .ifPresent(postalCode -> postalCodeRepository.deleteById(Objects.requireNonNull(postalCode.getId(), "postalCode id must not be null")));
    }
    
    // ========== Validation Helper Methods ==========
    
    /**
     * Validate if a ZIP range contains valid postal codes
     * Returns true if at least one postal code exists in the range
     */
    public boolean validateZipRange(String zipStart, String zipEnd) {
        log.debug("Validating zip range: {} to {}", zipStart, zipEnd);
        long count = postalCodeRepository.countByZipCodeBetween(zipStart, zipEnd);
        return count > 0;
    }
    
    /**
     * Validate if a ZIP prefix matches any postal codes
     * Returns true if at least one postal code starts with the prefix
     */
    public boolean validateZipPrefix(String prefix) {
        log.debug("Validating zip prefix: {}", prefix);
        long count = postalCodeRepository.countByZipCodeStartingWith(prefix);
        return count > 0;
    }
    
    /**
     * Get postal codes within a ZIP range
     */
    public List<PostalCode> getPostalCodesInRange(String zipStart, String zipEnd) {
        log.debug("Getting postal codes in range: {} to {}", zipStart, zipEnd);
        return postalCodeRepository.findByZipCodeBetween(zipStart, zipEnd);
    }
    
    /**
     * Get postal codes starting with a prefix
     */
    public List<PostalCode> getPostalCodesByPrefix(String prefix) {
        log.debug("Getting postal codes by prefix: {}", prefix);
        return postalCodeRepository.findByZipCodeStartingWith(prefix);
    }
    
    /**
     * Get coordinates for a specific zip code
     * Returns null if not found
     */
    public double[] getCoordinatesForZipCode(String zipCode) {
        log.debug("Getting coordinates for zip code: {}", zipCode);
        return postalCodeRepository.findFirstByZipCode(zipCode)
            .map(pc -> {
                try {
                    double lat = Double.parseDouble(pc.getLatitude());
                    double lng = Double.parseDouble(pc.getLongitude());
                    return new double[]{lng, lat}; // GeoJSON format: [longitude, latitude]
                } catch (NumberFormatException e) {
                    log.warn("Invalid coordinates for zip code {}: lat={}, lng={}", 
                        zipCode, pc.getLatitude(), pc.getLongitude());
                    return null;
                }
            })
            .orElse(null);
    }
    
    /**
     * Validate if a state code exists in the postal code collection
     */
    public boolean isValidStateCode(String stateCode) {
        log.debug("Checking if state code exists: {}", stateCode);
        return postalCodeRepository.existsByStateCode(stateCode.toUpperCase());
    }
    
    /**
     * Validate if a country code exists in the postal code collection
     */
    public boolean isValidCountryCode(String countryCode) {
        log.debug("Checking if country code exists: {}", countryCode);
        return postalCodeRepository.existsByCountryCode(countryCode.toUpperCase());
    }
    
    /**
     * Get all distinct state codes
     */
    public List<String> getDistinctStateCodes() {
        log.debug("Getting distinct state codes");
        return postalCodeRepository.findDistinctStateCodes().stream()
            .map(PostalCode::getStateCode)
            .distinct()
            .sorted()
            .toList();
    }
    
    /**
     * Get all distinct country codes
     */
    public List<String> getDistinctCountryCodes() {
        log.debug("Getting distinct country codes");
        return postalCodeRepository.findDistinctCountryCodes().stream()
            .map(PostalCode::getCountryCode)
            .distinct()
            .sorted()
            .toList();
    }
    
    /**
     * Validate multiple state codes
     * Returns list of invalid state codes
     */
    public List<String> validateStateCodes(List<String> stateCodes) {
        return stateCodes.stream()
            .filter(code -> !isValidStateCode(code))
            .toList();
    }
    
    /**
     * Validate multiple country codes
     * Returns list of invalid country codes
     */
    public List<String> validateCountryCodes(List<String> countryCodes) {
        return countryCodes.stream()
            .filter(code -> !isValidCountryCode(code))
            .toList();
    }
    
    // ========== Radius-Based Lookup Methods ==========
    
    /**
     * Earth's radius in miles (used for Haversine formula)
     */
    private static final double EARTH_RADIUS_MILES = 3958.8;
    
    /**
     * Get min and max zip codes within a radius from a center point.
     * Uses Haversine formula to calculate distances and finds the
     * numerically smallest and largest zip codes within the radius.
     * 
     * @param centerZipCode The center zip code
     * @param radiusMiles The radius in miles
     * @return ZipCodeRange containing min and max zip codes, or null if center not found
     */
    public ZipCodeRange getZipCodeRangeByRadius(String centerZipCode, double radiusMiles) {
        log.info("Finding zip code range within {} miles of {}", radiusMiles, centerZipCode);
        
        // Get coordinates of center zip code
        Optional<PostalCode> centerOpt = postalCodeRepository.findFirstByZipCode(centerZipCode);
        if (centerOpt.isEmpty()) {
            log.warn("Center zip code not found: {}", centerZipCode);
            return null;
        }
        
        PostalCode center = centerOpt.get();
        double centerLat;
        double centerLng;
        
        try {
            centerLat = Double.parseDouble(center.getLatitude());
            centerLng = Double.parseDouble(center.getLongitude());
        } catch (NumberFormatException e) {
            log.warn("Invalid coordinates for center zip {}: lat={}, lng={}", 
                centerZipCode, center.getLatitude(), center.getLongitude());
            return null;
        }
        
        // Pre-filter by bounding box (avoids loading the entire collection into memory),
        // then apply exact Haversine check on the much smaller candidate set.
        double latDelta = radiusMiles / 69.0;
        double lngDelta = radiusMiles / (69.0 * Math.cos(Math.toRadians(Math.abs(centerLat))));
        List<PostalCode> candidates = postalCodeRepository.findByLatLngBounds(
            centerLat - latDelta, centerLat + latDelta,
            centerLng - lngDelta, centerLng + lngDelta);
        
        List<PostalCode> withinRadius = candidates.stream()
            .filter(pc -> {
                try {
                    double lat = Double.parseDouble(pc.getLatitude());
                    double lng = Double.parseDouble(pc.getLongitude());
                    double distance = calculateHaversineDistance(centerLat, centerLng, lat, lng);
                    return distance <= radiusMiles;
                } catch (NumberFormatException e) {
                    return false;
                }
            })
            .toList();
        
        if (withinRadius.isEmpty()) {
            log.info("No zip codes found within {} miles of {}", radiusMiles, centerZipCode);
            return null;
        }
        
        // Find min and max zip codes
        String minZip = withinRadius.stream()
            .map(PostalCode::getZipCode)
            .min(String::compareTo)
            .orElse(centerZipCode);
        
        String maxZip = withinRadius.stream()
            .map(PostalCode::getZipCode)
            .max(String::compareTo)
            .orElse(centerZipCode);
        
        log.info("Found {} zip codes within radius. Range: {} - {}", 
            withinRadius.size(), minZip, maxZip);
        
        return new ZipCodeRange(minZip, maxZip, centerZipCode, radiusMiles, withinRadius.size());
    }
    
    /**
     * Get all postal codes within a radius from a center point.
     * 
     * @param centerZipCode The center zip code
     * @param radiusMiles The radius in miles
     * @return List of postal codes within the radius
     */
    public List<PostalCode> getPostalCodesWithinRadius(String centerZipCode, double radiusMiles) {
        log.debug("Finding postal codes within {} miles of {}", radiusMiles, centerZipCode);
        
        // Get coordinates of center zip code
        Optional<PostalCode> centerOpt = postalCodeRepository.findFirstByZipCode(centerZipCode);
        if (centerOpt.isEmpty()) {
            log.warn("Center zip code not found: {}", centerZipCode);
            return List.of();
        }
        
        PostalCode center = centerOpt.get();
        double centerLat;
        double centerLng;
        
        try {
            centerLat = Double.parseDouble(center.getLatitude());
            centerLng = Double.parseDouble(center.getLongitude());
        } catch (NumberFormatException e) {
            log.warn("Invalid coordinates for center zip {}", centerZipCode);
            return List.of();
        }
        
        // Pre-filter by bounding box, then apply exact Haversine check on the candidate set.
        double latDelta = radiusMiles / 69.0;
        double lngDelta = radiusMiles / (69.0 * Math.cos(Math.toRadians(Math.abs(centerLat))));
        List<PostalCode> candidates = postalCodeRepository.findByLatLngBounds(
            centerLat - latDelta, centerLat + latDelta,
            centerLng - lngDelta, centerLng + lngDelta);
        
        return candidates.stream()
            .filter(pc -> {
                try {
                    double lat = Double.parseDouble(pc.getLatitude());
                    double lng = Double.parseDouble(pc.getLongitude());
                    double distance = calculateHaversineDistance(centerLat, centerLng, lat, lng);
                    return distance <= radiusMiles;
                } catch (NumberFormatException e) {
                    return false;
                }
            })
            .toList();
    }
    
    /**
     * Calculate the distance between two points using the Haversine formula.
     * 
     * @param lat1 Latitude of point 1 in degrees
     * @param lng1 Longitude of point 1 in degrees
     * @param lat2 Latitude of point 2 in degrees
     * @param lng2 Longitude of point 2 in degrees
     * @return Distance in miles
     */
    public double calculateHaversineDistance(double lat1, double lng1, double lat2, double lng2) {
        // Convert to radians
        double lat1Rad = Math.toRadians(lat1);
        double lat2Rad = Math.toRadians(lat2);
        double deltaLatRad = Math.toRadians(lat2 - lat1);
        double deltaLngRad = Math.toRadians(lng2 - lng1);
        
        // Haversine formula
        double a = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2) +
                   Math.cos(lat1Rad) * Math.cos(lat2Rad) *
                   Math.sin(deltaLngRad / 2) * Math.sin(deltaLngRad / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return EARTH_RADIUS_MILES * c;
    }
    
    /**
     * Result class for zip code range query
     */
    public record ZipCodeRange(
        String minZipCode,
        String maxZipCode,
        String centerZipCode,
        double radiusMiles,
        int count
    ) {}
}
