# Postal Code Service Implementation Summary

## Overview
Successfully created a new **postal-code-service** microservice following the same architecture pattern as the lane-service.

## Service Details
- **Service Name**: postal-code-service
- **Port**: 8090
- **Database**: MongoDB (postal-code-service database)
- **Base Package**: com.rapid.oms.postalcode
- **API Base Path**: /api/v1/postal-codes

## Technology Stack
- Java 17
- Spring Boot 3.2.0
- Spring Data MongoDB
- Maven
- Lombok
- Jakarta Validation
- Micrometer (Prometheus metrics)

## Project Structure
```
postal-code-service/
├── pom.xml
├── README.md
├── QUICK_START.md
├── .gitignore
├── api-examples.http
├── build-and-run.sh
├── seed-data/
│   └── postal-codes.json
└── src/
    ├── main/
    │   ├── java/com/rapid/oms/postalcode/
    │   │   ├── PostalCodeServiceApplication.java
    │   │   ├── config/
    │   │   │   └── MongoConfig.java
    │   │   ├── controller/
    │   │   │   └── PostalCodeController.java
    │   │   ├── dto/
    │   │   │   ├── PostalCodeDto.java
    │   │   │   ├── PostalCodeSearchRequest.java
    │   │   │   └── PostalCodeSearchResponse.java
    │   │   ├── exception/
    │   │   │   ├── ErrorResponse.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   ├── PostalCodeAlreadyExistsException.java
    │   │   │   └── PostalCodeNotFoundException.java
    │   │   ├── model/
    │   │   │   └── PostalCode.java
    │   │   ├── repository/
    │   │   │   └── PostalCodeRepository.java
    │   │   └── service/
    │   │       └── PostalCodeService.java
    │   └── resources/
    │       ├── application.properties
    │       ├── application-dev.properties
    │       └── application-prod.properties
    └── test/
        ├── java/com/rapid/oms/postalcode/
        │   └── PostalCodeServiceApplicationTests.java
        └── resources/
            └── application-test.properties
```

## Data Model
The PostalCode entity includes the following fields:
- **id**: String (MongoDB ObjectId)
- **city**: String (indexed)
- **state**: String (indexed)
- **stateCode**: String (indexed)
- **country**: String (indexed)
- **countryCode**: String (indexed)
- **zipCode**: String (indexed, unique)
- **gmtOffset**: String
- **gmtOffsetDST**: String
- **dstObserved**: String (0 or 1)
- **latitude**: String
- **longitude**: String
- **createdAt**: LocalDateTime
- **updatedAt**: LocalDateTime

## API Endpoints

### Create Postal Code
- **POST** `/api/v1/postal-codes`
- Creates a new postal code entry
- Validates uniqueness of zipCode

### Get Postal Code
- **GET** `/api/v1/postal-codes/{id}` - Get by ID
- **GET** `/api/v1/postal-codes/zip/{zipCode}` - Get by zip code

### List/Search Postal Codes
- **GET** `/api/v1/postal-codes` - Get all with optional filters:
  - `?city=Calgary`
  - `?state=Alberta`
  - `?stateCode=AB`
  - `?country=Canada`
  - `?countryCode=CA`
  - `?gmtOffset=-7`
  - `?dstObserved=1`
  - `?city=Calgary&state=Alberta`
  - `?state=Alberta&country=Canada`
  - `?ignoreCase=true`

### Search by Pattern
- **GET** `/api/v1/postal-codes/search?zipCode=T2E`
- Partial zip code matching

### Update Postal Code
- **PUT** `/api/v1/postal-codes/{id}`
- Updates postal code fields

### Delete Postal Code
- **DELETE** `/api/v1/postal-codes/{id}` - Delete by ID
- **DELETE** `/api/v1/postal-codes/zip/{zipCode}` - Delete by zip code

## Key Features

### 1. Repository Layer
Located in: `PostalCodeRepository.java`
- Extends MongoRepository for basic CRUD operations
- Custom query methods for filtering by various fields
- Regex-based search for partial zip code matching
- Case-insensitive search support

### 2. Service Layer
Located in: `PostalCodeService.java`
- Business logic for postal code operations
- Validation for duplicate zip codes
- Automatic timestamp management (createdAt, updatedAt)
- Comprehensive filtering and search capabilities

### 3. Controller Layer
Located in: `PostalCodeController.java`
- RESTful API endpoints
- Request validation using Jakarta Validation
- Flexible query parameters for filtering
- Proper HTTP status codes

### 4. Exception Handling
Located in: `exception/` package
- Custom exceptions:
  - `PostalCodeNotFoundException`
  - `PostalCodeAlreadyExistsException`
- Global exception handler with proper error responses
- Validation error handling with field-level messages

### 5. Configuration
- MongoDB configuration with auto-indexing
- Multiple environment profiles (dev, prod, test)
- Actuator endpoints for health checks and metrics
- Prometheus metrics support

## Building and Running

### Build
```bash
mvn clean package -DskipTests
```

### Run
```bash
mvn spring-boot:run
```

### Run with Profile
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Run Tests
```bash
mvn test
```

## Sample Usage

### Create a Postal Code
```bash
curl -X POST http://localhost:8090/api/v1/postal-codes \
  -H "Content-Type: application/json" \
  -d '{
    "city": "Calgary",
    "state": "Alberta",
    "stateCode": "AB",
    "country": "Canada",
    "countryCode": "CA",
    "zipCode": "T2E6M4",
    "gmtOffset": "-7",
    "gmtOffsetDST": "-6",
    "dstObserved": "1",
    "latitude": "51.0478",
    "longitude": "-114.0585"
  }'
```

### Get by Zip Code
```bash
curl http://localhost:8090/api/v1/postal-codes/zip/T2E6M4
```

### Search by City
```bash
curl http://localhost:8090/api/v1/postal-codes?city=Calgary
```

## Dependencies
The service depends on:
- `common-lib` (version 1.0-SNAPSHOT) - Shared utilities
- Spring Boot starters for web, MongoDB, validation, and actuator
- Lombok for reducing boilerplate
- Embedded MongoDB for testing

## Testing
- Basic integration tests included
- Uses embedded MongoDB for test environment
- Test profile configured in `application-test.properties`

## Monitoring
- Health check: `http://localhost:8090/actuator/health`
- Metrics: `http://localhost:8090/actuator/metrics`
- Prometheus: `http://localhost:8090/actuator/prometheus`

## Documentation Files
1. **README.md** - Complete service documentation
2. **QUICK_START.md** - Quick start guide for developers
3. **api-examples.http** - Sample HTTP requests for testing
4. **seed-data/postal-codes.json** - Sample data for seeding

## Next Steps
1. Start MongoDB
2. Build the service: `mvn clean package -DskipTests`
3. Run the service: `mvn spring-boot:run`
4. Test endpoints using the api-examples.http file
5. Load seed data if needed

## Notes
- The service follows the same architectural patterns as lane-service
- Includes comprehensive error handling and validation
- Ready for production use with proper configuration
- Extensible design for future enhancements (batch operations, geospatial queries, etc.)
