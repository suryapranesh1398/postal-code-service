package com.rapid.oms.postalcode.controller;

import com.rapid.oms.postalcode.model.PostalCode;
import com.rapid.oms.postalcode.service.PostalCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/postal-codes")
@RequiredArgsConstructor
public class PostalCodeController {
    
    private final PostalCodeService postalCodeService;
    
    /**
     * Create a new postal code
     */
    @PostMapping
    public ResponseEntity<PostalCode> createPostalCode(@Valid @RequestBody PostalCode postalCode) {
        log.info("Creating postal code: {}", postalCode.getZipCode());
        PostalCode createdPostalCode = postalCodeService.createPostalCode(postalCode);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPostalCode);
    }
    
    /**
     * Get postal code by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PostalCode> getPostalCodeById(@PathVariable String id) {
        log.debug("Getting postal code by id: {}", id);
        return postalCodeService.getPostalCodeById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get postal code by zip code
     */
    @GetMapping("/zip/{zipCode}")
    public ResponseEntity<PostalCode> getPostalCodeByZipCode(@PathVariable String zipCode) {
        log.debug("Getting postal code by zip: {}", zipCode);
        return postalCodeService.getPostalCodeByZipCode(zipCode)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get all postal codes with optional filters
     */
    @GetMapping
    public ResponseEntity<List<PostalCode>> getPostalCodes(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String stateCode,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String countryCode,
            @RequestParam(required = false) String gmtOffset,
            @RequestParam(required = false) String dstObserved,
            @RequestParam(required = false, defaultValue = "false") boolean ignoreCase) {
        
        log.debug("Getting postal codes with filters - city: {}, state: {}, stateCode: {}, country: {}, countryCode: {}", 
                  city, state, stateCode, country, countryCode);
        
        List<PostalCode> postalCodes;
        
        // Apply filters based on provided parameters
        if (city != null && state != null) {
            postalCodes = postalCodeService.getPostalCodesByCityAndState(city, state, ignoreCase);
        } else if (state != null && country != null) {
            postalCodes = postalCodeService.getPostalCodesByStateAndCountry(state, country);
        } else if (city != null) {
            postalCodes = postalCodeService.getPostalCodesByCity(city, ignoreCase);
        } else if (state != null) {
            postalCodes = postalCodeService.getPostalCodesByState(state);
        } else if (stateCode != null) {
            postalCodes = postalCodeService.getPostalCodesByStateCode(stateCode);
        } else if (country != null) {
            postalCodes = postalCodeService.getPostalCodesByCountry(country);
        } else if (countryCode != null) {
            postalCodes = postalCodeService.getPostalCodesByCountryCode(countryCode);
        } else if (gmtOffset != null) {
            postalCodes = postalCodeService.getPostalCodesByGmtOffset(gmtOffset);
        } else if (dstObserved != null) {
            postalCodes = postalCodeService.getPostalCodesByDstObserved(dstObserved);
        } else {
            postalCodes = postalCodeService.getAllPostalCodes();
        }
        
        return ResponseEntity.ok(postalCodes);
    }
    
    /**
     * Search postal codes by partial zip code
     */
    @GetMapping("/search")
    public ResponseEntity<List<PostalCode>> searchPostalCodes(@RequestParam String zipCode) {
        log.debug("Searching postal codes with pattern: {}", zipCode);
        List<PostalCode> postalCodes = postalCodeService.searchPostalCodesByZipCode(zipCode);
        return ResponseEntity.ok(postalCodes);
    }
    
    /**
     * Update postal code
     */
    @PutMapping("/{id}")
    public ResponseEntity<PostalCode> updatePostalCode(
            @PathVariable String id, 
            @Valid @RequestBody PostalCode postalCode) {
        log.info("Updating postal code: {}", id);
        PostalCode updatedPostalCode = postalCodeService.updatePostalCode(id, postalCode);
        return ResponseEntity.ok(updatedPostalCode);
    }
    
    /**
     * Delete postal code by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePostalCode(@PathVariable String id) {
        log.info("Deleting postal code: {}", id);
        postalCodeService.deletePostalCode(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Delete postal code by zip code
     */
    @DeleteMapping("/zip/{zipCode}")
    public ResponseEntity<Void> deletePostalCodeByZipCode(@PathVariable String zipCode) {
        log.info("Deleting postal code by zip: {}", zipCode);
        postalCodeService.deletePostalCodeByZipCode(zipCode);
        return ResponseEntity.noContent().build();
    }
    
    // ========== Validation Endpoints ==========
    
    /**
     * Validate ZIP range
     * Returns validation result with valid flag and count of matching postal codes
     */
    @GetMapping("/validate/range")
    public ResponseEntity<java.util.Map<String, Object>> validateZipRange(
            @RequestParam String start,
            @RequestParam String end) {
        log.debug("Validating zip range: {} to {}", start, end);
        
        boolean valid = postalCodeService.validateZipRange(start, end);
        java.util.List<PostalCode> postalCodes = postalCodeService.getPostalCodesInRange(start, end);
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", valid);
        response.put("start", start);
        response.put("end", end);
        response.put("count", postalCodes.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate ZIP prefix
     * Returns validation result with valid flag and count of matching postal codes
     */
    @GetMapping("/validate/prefix")
    public ResponseEntity<java.util.Map<String, Object>> validateZipPrefix(
            @RequestParam String prefix) {
        log.debug("Validating zip prefix: {}", prefix);
        
        boolean valid = postalCodeService.validateZipPrefix(prefix);
        java.util.List<PostalCode> postalCodes = postalCodeService.getPostalCodesByPrefix(prefix);
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", valid);
        response.put("prefix", prefix);
        response.put("count", postalCodes.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get coordinates for a zip code
     * Returns [longitude, latitude] in GeoJSON format
     */
    @GetMapping("/zip/{zipCode}/coordinates")
    public ResponseEntity<java.util.Map<String, Object>> getCoordinatesForZipCode(
            @PathVariable String zipCode) {
        log.debug("Getting coordinates for zip code: {}", zipCode);
        
        double[] coordinates = postalCodeService.getCoordinatesForZipCode(zipCode);
        
        if (coordinates == null) {
            return ResponseEntity.notFound().build();
        }
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("zipCode", zipCode);
        response.put("longitude", coordinates[0]);
        response.put("latitude", coordinates[1]);
        response.put("coordinates", coordinates);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate state code
     */
    @GetMapping("/validate/state/{stateCode}")
    public ResponseEntity<java.util.Map<String, Object>> validateStateCode(
            @PathVariable String stateCode) {
        log.debug("Validating state code: {}", stateCode);
        
        boolean valid = postalCodeService.isValidStateCode(stateCode);
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", valid);
        response.put("stateCode", stateCode.toUpperCase());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate country code
     */
    @GetMapping("/validate/country/{countryCode}")
    public ResponseEntity<java.util.Map<String, Object>> validateCountryCode(
            @PathVariable String countryCode) {
        log.debug("Validating country code: {}", countryCode);
        
        boolean valid = postalCodeService.isValidCountryCode(countryCode);
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", valid);
        response.put("countryCode", countryCode.toUpperCase());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate multiple state codes
     */
    @PostMapping("/validate/states")
    public ResponseEntity<java.util.Map<String, Object>> validateStateCodes(
            @RequestBody java.util.List<String> stateCodes) {
        log.debug("Validating state codes: {}", stateCodes);
        
        java.util.List<String> invalidCodes = postalCodeService.validateStateCodes(stateCodes);
        boolean allValid = invalidCodes.isEmpty();
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", allValid);
        response.put("invalidCodes", invalidCodes);
        response.put("totalChecked", stateCodes.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate multiple country codes
     */
    @PostMapping("/validate/countries")
    public ResponseEntity<java.util.Map<String, Object>> validateCountryCodes(
            @RequestBody java.util.List<String> countryCodes) {
        log.debug("Validating country codes: {}", countryCodes);
        
        java.util.List<String> invalidCodes = postalCodeService.validateCountryCodes(countryCodes);
        boolean allValid = invalidCodes.isEmpty();
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("valid", allValid);
        response.put("invalidCodes", invalidCodes);
        response.put("totalChecked", countryCodes.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get all valid state codes
     */
    @GetMapping("/reference/states")
    public ResponseEntity<java.util.List<String>> getValidStateCodes() {
        log.debug("Getting all valid state codes");
        return ResponseEntity.ok(postalCodeService.getDistinctStateCodes());
    }
    
    /**
     * Get all valid country codes
     */
    @GetMapping("/reference/countries")
    public ResponseEntity<java.util.List<String>> getValidCountryCodes() {
        log.debug("Getting all valid country codes");
        return ResponseEntity.ok(postalCodeService.getDistinctCountryCodes());
    }
    
    // ========== Radius-Based Lookup Endpoints ==========
    
    /**
     * Get zip code range within a given radius from a center zip code.
     * Returns the minimum and maximum zip codes that fall within the radius.
     * 
     * @param zipCode The center zip code
     * @param radiusMiles The radius in miles (default: 50)
     * @return ZipCodeRange containing min/max zip codes and metadata
     */
    @GetMapping("/radius")
    public ResponseEntity<java.util.Map<String, Object>> getZipCodeRangeByRadius(
            @RequestParam String zipCode,
            @RequestParam(defaultValue = "50") double radiusMiles) {
        log.info("Getting zip code range within {} miles of {}", radiusMiles, zipCode);
        
        PostalCodeService.ZipCodeRange range = postalCodeService.getZipCodeRangeByRadius(zipCode, radiusMiles);
        
        if (range == null) {
            return ResponseEntity.notFound().build();
        }
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("centerZipCode", range.centerZipCode());
        response.put("radiusMiles", range.radiusMiles());
        response.put("minZipCode", range.minZipCode());
        response.put("maxZipCode", range.maxZipCode());
        response.put("count", range.count());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get all postal codes within a given radius from a center zip code.
     * 
     * @param zipCode The center zip code
     * @param radiusMiles The radius in miles (default: 50)
     * @return List of postal codes within the radius
     */
    @GetMapping("/radius/all")
    public ResponseEntity<java.util.List<PostalCode>> getPostalCodesWithinRadius(
            @RequestParam String zipCode,
            @RequestParam(defaultValue = "50") double radiusMiles) {
        log.debug("Getting all postal codes within {} miles of {}", radiusMiles, zipCode);
        
        java.util.List<PostalCode> postalCodes = postalCodeService.getPostalCodesWithinRadius(zipCode, radiusMiles);
        return ResponseEntity.ok(postalCodes);
    }
    
    /**
     * Calculate distance between two zip codes in miles.
     * 
     * @param zipCode1 First zip code
     * @param zipCode2 Second zip code
     * @return Distance in miles
     */
    @GetMapping("/distance")
    public ResponseEntity<java.util.Map<String, Object>> calculateDistance(
            @RequestParam String zipCode1,
            @RequestParam String zipCode2) {
        log.debug("Calculating distance between {} and {}", zipCode1, zipCode2);
        
        double[] coords1 = postalCodeService.getCoordinatesForZipCode(zipCode1);
        double[] coords2 = postalCodeService.getCoordinatesForZipCode(zipCode2);
        
        if (coords1 == null || coords2 == null) {
            return ResponseEntity.notFound().build();
        }
        
        // Note: coordinates are [longitude, latitude] in GeoJSON format
        double distance = postalCodeService.calculateHaversineDistance(
            coords1[1], coords1[0], // lat1, lng1
            coords2[1], coords2[0]  // lat2, lng2
        );
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("zipCode1", zipCode1);
        response.put("zipCode2", zipCode2);
        response.put("distanceMiles", Math.round(distance * 100.0) / 100.0);
        
        return ResponseEntity.ok(response);
    }
}
