# Redis Caching Demo (Spring Boot, MySQL, Redis, OpenAPI)

This project demonstrates a modern Spring Boot application with:
- MySQL database
- Redis caching (Spring's RedisCacheManager)
- DTO/DAO separation
- Service/Controller interface-implementation pattern
- OpenAPI (Swagger UI) documentation
- Logging and best practices

## Features
- Employee, Department, and Location CRUD APIs
- Redis-backed caching for Employee endpoints with TTL
- DTO mapping and clean architecture
- OpenAPI documentation at `/swagger-ui.html`
- Logging for all service operations

## Technologies Used
- Java 21
- Spring Boot 3.3+
- Spring Data JPA
- Spring Data Redis
- MySQL
- Lombok
- Springdoc OpenAPI
- Redis (as cache)

## Setup
1. **Start MySQL** and create a database named `redis_demo`.
2. **Start Redis** (default port 6379):
   ```sh
   docker run -p 6379:6379 redis
   ```
3. **Configure `src/main/resources/application.properties`** as needed for your MySQL credentials.
4. **Build and run the app:**
   ```sh
   mvn clean spring-boot:run
   ```
5. **Access Swagger UI:**
   - [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Redis Cache Configuration
- Employee cache uses a 10-minute TTL (see `RedisCacheConfig.java`).
- All cache values are stored as JSON.
- Eviction policy (LRU, etc.) is managed at the Redis server level (see your `redis.conf`).

## Project Structure
- `controller/` - API interfaces and implementations
- `service/` - Service interfaces and implementations
- `dto/` - Data Transfer Objects
- `model/` - JPA Entities
- `mapper/` - DTO/entity mappers
- `repository/` - Spring Data JPA repositories
- `config/` - Redis cache configuration

## Notes
- All cache logic is in the service layer.
- DTOs are used for all API data transfer.
- Logging is handled in the service layer.
- For custom Redis eviction, configure your Redis server's `maxmemory-policy`.

## License
MIT

## Docker Commands
docker run -d -p 6379:6379 redis
docker container stop 1c66cf8c6b66

