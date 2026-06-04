package com.rapid.oms.postalcode.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;

/**
 * PostalCode model representing geographic and timezone information for postal codes
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "postal_codes")
@CompoundIndexes({
    @CompoundIndex(
        name = "idx_zip_code_unique",
        def = "{'zipCode': 1}",
        unique = true
    ),
    @CompoundIndex(
        name = "idx_country_state",
        def = "{'countryCode': 1, 'stateCode': 1}"
    )
})
public class PostalCode {
    
    @Id
    private String id;
    
    @NotBlank(message = "City is required")
    private String city;
    
    @NotBlank(message = "State is required")
    private String state;
    
    @NotBlank(message = "State code is required")
    private String stateCode;
    
    @NotBlank(message = "Country is required")
    private String country;
    
    @NotBlank(message = "Country code is required")
    private String countryCode;
    
    @NotBlank(message = "Zip code is required")
    private String zipCode;
    
    @NotBlank(message = "GMT offset is required")
    private String gmtOffset;
    
    @NotBlank(message = "GMT offset DST is required")
    private String gmtOffsetDST;
    
    @NotBlank(message = "DST observed flag is required")
    @Pattern(regexp = "^[01]$", message = "DST observed must be 0 or 1")
    private String dstObserved;
    
    @NotNull(message = "Latitude is required")
    private String latitude;
    
    @NotNull(message = "Longitude is required")
    private String longitude;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}
