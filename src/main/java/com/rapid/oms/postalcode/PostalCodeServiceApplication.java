package com.rapid.oms.postalcode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication(scanBasePackages = {
    "com.rapid.oms.postalcode",
    "com.rapid.oms.common"  // include common library beans
})
@EnableMongoRepositories(basePackages = {
    "com.rapid.oms.postalcode.repository"
})
public class PostalCodeServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(PostalCodeServiceApplication.class, args);
    }
}
