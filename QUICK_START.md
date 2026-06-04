# Postal Code Service - Quick Start Guide

## Quick Start

### 1. Prerequisites
Ensure you have the following installed:
- Java 17+
- Maven 3.6+
- MongoDB 4.4+ (running on localhost:27017)

### 2. Start MongoDB
```bash
# On Windows
net start MongoDB

# On Linux/Mac
sudo systemctl start mongod
```

### 3. Build the Service
```bash
cd postal-code-service
mvn clean package -DskipTests
```

### 4. Run the Service
```bash
mvn spring-boot:run
```

Or with dev profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 5. Test the Service
The service will be available at `http://localhost:8090`

#### Create a postal code:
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

#### Get postal code by zip:
```bash
curl http://localhost:8090/api/v1/postal-codes/zip/T2E6M4
```

#### Search by city:
```bash
curl http://localhost:8090/api/v1/postal-codes?city=Calgary
```

#### Health check:
```bash
curl http://localhost:8090/actuator/health
```

## API Endpoints Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/postal-codes` | Create new postal code |
| GET | `/api/v1/postal-codes/{id}` | Get by ID |
| GET | `/api/v1/postal-codes/zip/{zipCode}` | Get by zip code |
| GET | `/api/v1/postal-codes` | Get all (supports filters) |
| GET | `/api/v1/postal-codes/search?zipCode=T2E` | Search by partial zip |
| PUT | `/api/v1/postal-codes/{id}` | Update postal code |
| DELETE | `/api/v1/postal-codes/{id}` | Delete by ID |
| DELETE | `/api/v1/postal-codes/zip/{zipCode}` | Delete by zip code |

## Common Operations

### Filter by Parameters
```bash
# By city
curl "http://localhost:8090/api/v1/postal-codes?city=Calgary"

# By state
curl "http://localhost:8090/api/v1/postal-codes?state=Alberta"

# By country
curl "http://localhost:8090/api/v1/postal-codes?country=Canada"

# By GMT offset
curl "http://localhost:8090/api/v1/postal-codes?gmtOffset=-7"

# By DST observed
curl "http://localhost:8090/api/v1/postal-codes?dstObserved=1"

# Combined filters
curl "http://localhost:8090/api/v1/postal-codes?city=Calgary&state=Alberta"
```

## Troubleshooting

### MongoDB Connection Issues
- Ensure MongoDB is running: `mongosh` or `mongo`
- Check connection string in `application.properties`
- Verify port 27017 is available

### Port Already in Use
If port 8090 is in use, change it in `application.properties`:
```properties
server.port=8091
```

### Build Issues
```bash
# Clean Maven cache
mvn clean

# Force update dependencies
mvn clean install -U
```

## Next Steps
- See [README.md](README.md) for complete documentation
- Import seed data from `seed-data/postal-codes.json`
- Configure production settings in `application-prod.properties`
