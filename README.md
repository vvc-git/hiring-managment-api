<h1 align="left">
  Hiring Managment API
  <img src="https://github.com/user-attachments/assets/9705bdff-b786-4a16-bd2c-498ea325cc12" alt="Spring_Boot svg" width="30"/>
</h1>

Spring Boot API for a hiring workflow with two actor types: **candidates** and **companies**. The application uses PostgreSQL, Spring Security, JPA, validation, and JWT-based auth filters.

## Tech Stack

- Java 17
- Spring Boot 3.5.x
- Spring Web
- Spring Data JPA
- Spring Security
- PostgreSQL
- JWT (`java-jwt`)
- Maven Wrapper

## Project Layout

- `src/main/java/com/recruit_ease/hiring_managment` - application entry point
- `modules/candidate` - candidate entity, auth, profile, and creation use cases
- `modules/company` - company entity, auth, and job creation use cases
- `modules/security` - security filters and configuration
- `modules/exceptions` - shared exception handling

## Requirements

- Java 17
- Docker and Docker Compose
- Maven Wrapper is included, so a local Maven installation is optional

## Configuration

The default configuration is in `src/main/resources/application.properties`:

- Application name: `hiring_managment`
- Database URL: `jdbc:postgresql://localhost:5432/hiring_managment`
- Database user: `admin`
- Database password: `admin`
- Hibernate DDL mode: `update`
- Token secrets are configured for company and candidate auth

Update those values if your local environment uses different credentials or host settings.

## Run PostgreSQL

Start the database container with Docker Compose:

```bash
docker compose up -d db
```

The container publishes PostgreSQL on port `5432` and creates the `hiring_managment` database.

## Run the Application

Start the API from the project root:

```bash
./mvnw spring-boot:run
```

The app starts on the default Spring Boot port `8080` unless you override it in configuration.

## Build and Test

```bash
./mvnw clean package
./mvnw test
```

## API Overview

### Protected Routes

These routes require a valid JWT and role-specific access.

- `GET /auth/candidates/profile` - returns the logged-in candidate profile
- `POST /auth/companies/jobs/create` - creates a job posting for the authenticated company

Example job creation payload:

```json
{
  "title": "Senior Java Engineer",
  "description": "Build and maintain backend services",
  "level": "Senior",
  "benefits": "Health plan, remote work, food allowance"
}
```
