# Postal Code Service

## Overview
The Postal Code Service manages geographic and timezone information for postal/zip codes. It provides APIs to query postal code data including city, state, country, timezone offsets, and geographic coordinates.

## Technology Stack
- **Java 17**
- **Spring Boot 3.2.0**
- **MongoDB** - NoSQL database for postal code storage
- **Maven** - Build and dependency management
- **Lombok** - Reduce boilerplate code

## Data Model
```json
{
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
}
```

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MongoDB 4.4+ running on localhost:27017
- Common library (`com.rapid.oms.common:common-lib:1.0-SNAPSHOT`)

## Building the Service
```bash
mvn clean package -DskipTests
```

## Running the Service
```bash
mvn spring-boot:run
```

Or run with a specific profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## API Endpoints

### Create Postal Code
```http
POST /api/v1/postal-codes
Content-Type: application/json

{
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
}
```

### Get Postal Code by ID
```http
GET /api/v1/postal-codes/{id}
```

### Get Postal Code by Zip Code
```http
GET /api/v1/postal-codes/zip/{zipCode}
```

### Get All Postal Codes (with optional filters)
```http
GET /api/v1/postal-codes
GET /api/v1/postal-codes?city=Calgary
GET /api/v1/postal-codes?state=Alberta
GET /api/v1/postal-codes?stateCode=AB
GET /api/v1/postal-codes?country=Canada
GET /api/v1/postal-codes?countryCode=CA
GET /api/v1/postal-codes?city=Calgary&state=Alberta
GET /api/v1/postal-codes?state=Alberta&country=Canada
GET /api/v1/postal-codes?gmtOffset=-7
GET /api/v1/postal-codes?dstObserved=1
GET /api/v1/postal-codes?city=calgary&ignoreCase=true
```

### Search Postal Codes by Partial Zip
```http
GET /api/v1/postal-codes/search?zipCode=T2E
```

### Update Postal Code
```http
PUT /api/v1/postal-codes/{id}
Content-Type: application/json

{
  "city": "Calgary",
  "state": "Alberta"
}
```

### Delete Postal Code by ID
```http
DELETE /api/v1/postal-codes/{id}
```

### Delete Postal Code by Zip Code
```http
DELETE /api/v1/postal-codes/zip/{zipCode}
```

## Configuration

### MongoDB
Configure MongoDB connection in `application.properties`:
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/postal-code-service
```

### Server Port
The service runs on port 8090 by default. Change it in `application.properties`:
```properties
server.port=8090
```

## Project Structure
```
postal-code-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/rapid/oms/postalcode/
│   │   │       ├── PostalCodeServiceApplication.java
│   │   │       ├── controller/
│   │   │       │   └── PostalCodeController.java
│   │   │       ├── model/
│   │   │       │   └── PostalCode.java
│   │   │       ├── repository/
│   │   │       │   └── PostalCodeRepository.java
│   │   │       └── service/
│   │   │           └── PostalCodeService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       └── application-prod.properties
│   └── test/
│       └── java/
├── pom.xml
└── README.md
```

## Health Check
```http
GET http://localhost:8090/actuator/health
```

## Metrics
```http
GET http://localhost:8090/actuator/metrics
GET http://localhost:8090/actuator/prometheus
```

## Testing
Run tests with:
```bash
mvn test
```

## Features
- ✅ Create, Read, Update, Delete postal code records
- ✅ Search by zip code, city, state, country
- ✅ Filter by timezone (GMT offset, DST)
- ✅ Geographic coordinate storage (latitude/longitude)
- ✅ Case-insensitive search support
- ✅ Unique zip code constraint
- ✅ Validation on all required fields
- ✅ RESTful API design
- ✅ Health and metrics endpoints

## Future Enhancements
- Add geospatial queries (find nearby postal codes)
- Batch import functionality for postal code data
- Export functionality (CSV, JSON)
- API rate limiting
- Caching layer for frequently accessed postal codes
- Integration with external postal code APIs
