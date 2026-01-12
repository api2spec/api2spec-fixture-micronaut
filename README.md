# api2spec-fixture-micronaut

A Micronaut (Java) API fixture for testing api2spec framework detection and route extraction.

## Prerequisites

- Docker and Docker Compose
- Java 21 (for local development without Docker)
- Gradle 8.x (for local development without Docker)

## Quick Start with Docker

### Production Build

Build and run the production container:

```bash
docker compose up app
```

The API will be available at `http://localhost:8080`.

### Development Environment

Start an interactive development shell:

```bash
docker compose run --rm dev
```

Inside the container, run the application:

```bash
gradle run
```

Or build the shadow JAR:

```bash
gradle shadowJar
```

## Local Development (without Docker)

### Build

```bash
./gradlew build
```

### Run

```bash
./gradlew run
```

### Build Shadow JAR

```bash
./gradlew shadowJar
```

The JAR will be created at `build/libs/api2spec-fixture-micronaut-0.1.0-all.jar`.

## API Endpoints

### Health

- `GET /health` - Health check
- `GET /health/ready` - Readiness check

### Users

- `GET /users` - List all users
- `GET /users/{id}` - Get user by ID
- `POST /users` - Create a new user
- `PUT /users/{id}` - Update a user
- `DELETE /users/{id}` - Delete a user
- `GET /users/{userId}/posts` - Get posts by user

### Posts

- `GET /posts` - List all posts (supports `limit` and `offset` query params)
- `GET /posts/{id}` - Get post by ID
- `POST /posts` - Create a new post

## Project Structure

```
src/main/java/com/api2spec/fixture/
├── Application.java           # Main entry point
├── controller/
│   ├── HealthController.java  # Health endpoints
│   ├── UserController.java    # User CRUD endpoints
│   └── PostController.java    # Post endpoints
└── model/
    ├── HealthStatus.java      # Health response model
    ├── User.java              # User model
    └── Post.java              # Post model
```

## Testing the API

```bash
# Health check
curl http://localhost:8080/health

# List users
curl http://localhost:8080/users

# Get a specific user
curl http://localhost:8080/users/1

# Create a user
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"id": 0, "name": "Test User", "email": "test@example.com"}'

# List posts with pagination
curl "http://localhost:8080/posts?limit=10&offset=0"
```
