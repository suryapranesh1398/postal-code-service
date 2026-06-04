package com.rapid.oms.postalcode;

import com.rapid.oms.postalcode.model.PostalCode;
import com.rapid.oms.postalcode.repository.PostalCodeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
class PostalCodeServiceApplicationTests {

    @Autowired
    private PostalCodeRepository postalCodeRepository;

    @Test
    void contextLoads() {
        assertNotNull(postalCodeRepository);
    }

    @Test
    @SuppressWarnings("null")
    void testCreatePostalCode() {
        PostalCode postalCode = PostalCode.builder()
            .city("Calgary")
            .state("Alberta")
            .stateCode("AB")
            .country("Canada")
            .countryCode("CA")
            .zipCode("T2E6M4")
            .gmtOffset("-7")
            .gmtOffsetDST("-6")
            .dstObserved("1")
            .latitude("51.0478")
            .longitude("-114.0585")
            .build();
        
        PostalCode saved = postalCodeRepository.save(postalCode);
        assertNotNull(saved.getId());
    }
}
