# Event Notification System

A Spring Boot REST API project with Docker support.

## Prerequisites

- Java 17
- Docker
- Docker Compose

## Building and Running

### Using Docker Compose (Recommended)

1. Build and start the application:
```bash
docker compose down && docker compose up --build
```

2. The application will be available at `http://localhost:8080`

3. Test the ping endpoint:
```bash
curl http://localhost:8080/ping
```

### Running Locally without Docker

1. Build the application:
```bash
./mvnw clean install
```

2. Run the application:
```bash
./mvnw spring-boot:run
```

3. Test the ping endpoint:
```bash
curl http://localhost:8080/ping
```

## Available Endpoints

- `GET /ping` - Returns "pong" to verify the service is running

## Development

The project uses:
- Spring Boot 3.2.3
- Java 17
- Maven for dependency management
- Docker for containerization
