# SkillTrack — Backend (Spring Boot)

A RESTful API backend for the SkillTrack certification management platform.

## Tech Stack
- Java 17 + Spring Boot 3
- Spring Data JPA + Hibernate
- MySQL 8
- Lombok

---

## Project Structure

```
src/main/java/com/skilltrack/
├── config/
│   └── CorsConfig.java          # Centralized CORS configuration
├── controller/
│   ├── AuthController.java      # POST /auth/register, /auth/login
│   ├── CertificateController.java
│   ├── DashboardController.java
│   ├── EmployerController.java
│   ├── FileController.java
│   ├── HomeController.java
│   └── UserController.java
├── dto/
│   ├── AuthRequest.java         # Login/Register payload (separate from entity)
│   └── UserResponse.java        # Safe user response (no password field)
├── exception/
│   ├── BadRequestException.java       # 400
│   ├── UnauthorizedException.java     # 401
│   ├── ResourceNotFoundException.java # 404
│   ├── DuplicateResourceException.java# 409
│   └── GlobalExceptionHandler.java    # Maps all exceptions → JSON error body
├── model/
│   ├── User.java
│   ├── Certificate.java
│   ├── CertificationProgram.java
│   └── Employer.java
├── repository/
│   ├── UserRepository.java
│   ├── CertificateRepository.java
│   └── CertificationProgramRepository.java
└── service/
    ├── interfaces (UserService, CertificateService, ...)
    └── impl/ (UserServiceImpl, CertificateServiceImpl, ...)
```

---

## API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/register` | Register a new user (returns 201) |
| POST | `/auth/login` | Login with email + password (returns 200) |

### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/users` | List all users |
| POST | `/users` | Create a user |
| PUT | `/users/{id}` | Update a user |
| DELETE | `/users/{id}` | Delete a user (returns 204) |

### Certificates
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/certificates` | List all certificates |
| POST | `/certificates` | Create a certificate (returns 201) |
| PUT | `/certificates/{id}` | Update a certificate |
| DELETE | `/certificates/{id}` | Delete a certificate (returns 204) |
| GET | `/certificates/expiring` | Expiring within 30 days |
| GET | `/certificates/user/{userId}` | Certificates by user |
| GET | `/certificates/skill/{skill}` | Search by skill tag |
| GET | `/certificates/organization/{org}` | Search by organization |
| GET | `/certificates/category/{category}` | Search by category |

### Employer Programs
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employer` | List all programs |
| POST | `/employer` | Create a program (returns 201) |
| PUT | `/employer/{id}` | Update a program |
| DELETE | `/employer/{id}` | Delete a program (returns 204) |

### Dashboard
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/dashboard` | Get platform stats |

### Files
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/files` | Upload a file (PDF/JPG/PNG, max 5 MB) |

---

## Error Response Format

All errors return a consistent JSON body:

```json
{
  "timestamp": "2026-04-28T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Password must be at least 6 characters.",
  "path": "/auth/register"
}
```

| Status | Cause |
|--------|-------|
| 400 | Missing or invalid input fields |
| 401 | Invalid login credentials |
| 404 | Resource not found |
| 409 | Duplicate resource (e.g., email already exists) |
| 500 | Unexpected server error |

---

## Setup

1. Create MySQL database:
   ```sql
   CREATE DATABASE skilltrack;
   ```

2. Update `application.properties` with your DB password.

3. Run:
   ```bash
   ./mvnw spring-boot:run
   ```

4. Backend starts at `http://localhost:8080`

---

## Git Branching Strategy

- `main` — stable releases
- `dev` — active development
- `feature/*` — individual features (e.g., `feature/certificate-upload`)
- `fix/*` — bug fixes
