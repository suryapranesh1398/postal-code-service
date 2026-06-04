package com.rapid.oms.postalcode.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO for postal code search response with pagination support
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostalCodeSearchResponse {
    
    private List<PostalCodeDto> postalCodes;
    
    private int totalCount;
    
    private int pageNumber;
    
    private int pageSize;
}
