# Airport Service Microservice

## Overview
A Spring Boot microservice to fetch airport details by ICAO code using the public aviation API (https://aviationapi.com).
Designed for scalability, resilience, and extensibility.

## Features
- REST endpoint: `/api/airports/{icao}`
- Fetches airport details ({"icao":"KAVL","iata":"AVL","name":"ASHEVILLE RGNL","city":"ASHEVILLE","country":"United States"})
- Handles upstream API failures with retry, circuit breaker, and fallback
- Clean error responses and OpenAPI documentation http://localhost:8080/swagger-ui.html
- Ready for metrics and observability (Actuator)
- Actuator endpoints available at: [http://localhost:8080/actuator](http://localhost:8080/actuator)

## Setup & Run
Before starting the application, run the following command to start the database and apply migrations:
```sh
docker-compose up -d db migrate
```
1. **Java 17** and **Maven** required.
2. Build and run:
   ```sh
   mvn clean install
   mvn spring-boot:run
   ```
3. API docs: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
   Actuator endpoints: [http://localhost:8080/actuator](http://localhost:8080/actuator)

## Testing
Run all tests:
```sh
mvn test
```

## Architecture & Decisions
- **Architecture**: Clean Architecture
- **Resilience**: Spring Retry & Resilience4j for retries/circuit breaker
- **Extensibility**: API client is abstracted for future provider swaps
- **Observability**: Logging, actuator, error transparency
- **Error handling**: Custom exceptions, global handler

## Assumptions
- Only ICAO lookup is in scope
- Third-party API may be unstable
- No frontend or user management

## AI Usage
- Code structure, boilerplate, and some snippets generated with AI assistance (GitHub Copilot). All code reviewed and adapted for production readiness.

## Integration Test
See `src/test/java/com/example/airportservice/integration/AirportControllerIntegrationTest.java` for an example.

## Important Note
Repo is created after the code is complete and requested by the recruiter. 
Commit history is missing. 