# Codacy Demo Backend

Spring Boot 3 application with JDK 21 for Codacy API integration.

## Prerequisites

- JDK 21
- Maven 3.8+

## Running the Application

1. Set environment variables:
   ```bash
   export CODACY_API_TOKEN=your_token_here
   ```

2. Run with Maven:
   ```bash
   mvn spring-boot:run
   ```

3. Or build and run JAR:
   ```bash
   mvn clean package
   java -jar target/codacy-demo-1.0.0.jar
   ```

## API Endpoints

- `GET /api/repositories` - List all repositories
- `GET /api/repositories/{id}` - Get repository details
- `GET /api/repositories/{id}/issues` - Get repository issues
- `GET /api/repositories/{id}/metrics` - Get repository metrics
- `GET /api/repositories/{id}/security` - Get security issues
- `GET /api/repositories/{id}/dependencies` - Get dependencies

## Configuration

Edit `src/main/resources/application.yml` to configure:
- Codacy API URL and token
- Database connection
- Server port


