# Career Guidance Platform

A full-stack Spring Boot web application and REST service for career assessment quizzes, personalized career recommendations, user management, and administrative oversight.

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.5.14, Spring Web, Spring Data JPA, Spring Security (BCrypt), Bean Validation
- **Frontend:** Thymeleaf (`index`, `login`, `register`, `dashboard`, `quiz`, `admin-dashboard`), CSS, JavaScript
- **Database:** MySQL (runtime) & H2 in-memory MySQL mode (automated tests)
- **Build & Tooling:** Maven (`mvnw` / `pom.xml`), Lombok

## Project Structure

The Maven application lives inside the [`career-guidance-platform/`](./career-guidance-platform) directory:

- `controller/` — `AuthController` (`/api/auth/register`, `/api/auth/login`), `CareerController` (`/careers`), `QuestionController`, `QuizResultController`, `UserController`, `AdminController`, `HomeController`
- `entity/` — `User`, `Role`, `Career`, `Question`, `QuizResult`, `RecommendationHistory`
- `service/` & `repository/` — JPA repositories and business logic services
- `dto/` & `exception/` — Validated request/response DTOs and `GlobalExceptionHandler`
- `security/` — `SecurityConfig` with `BCryptPasswordEncoder`
- `resources/templates/` — Server-rendered Thymeleaf views

## Running Locally

```bash
cd career-guidance-platform
./mvnw spring-boot:run
```

> Configure your MySQL datasource settings in `career-guidance-platform/src/main/resources/application.properties` (or override via Spring environment variables) before running against MySQL.

## Running Tests

```bash
cd career-guidance-platform
./mvnw test
```
