package com.rapid.oms.postalcode.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for postal code search requests
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostalCodeSearchRequest {
    
    private String city;
    
    private String state;
    
    private String stateCode;
    
    private String country;
    
    private String countryCode;
    
    private String zipCode;
    
    private String gmtOffset;
    
    private String dstObserved;
    
    @Builder.Default
    private Boolean ignoreCase = false;
}
