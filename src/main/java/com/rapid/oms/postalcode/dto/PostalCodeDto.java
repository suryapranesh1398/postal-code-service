package com.rapid.oms.postalcode.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for postal code responses
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostalCodeDto {
    
    private String id;
    private String city;
    private String state;
    private String stateCode;
    private String country;
    private String countryCode;
    private String zipCode;
    private String gmtOffset;
    private String gmtOffsetDST;
    private String dstObserved;
    private String latitude;
    private String longitude;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
