# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Personal Planning Dashboard (个人规划看板) - A Spring Boot 3 backend application for managing long-term plans, daily tasks, reflections, and focus tracking with heatmap visualization.

**Tech Stack**: Spring Boot 3.5.10, Java 21, MyBatis-Plus 3.5.14, MySQL, JWT Authentication, SpringDoc OpenAPI

**Package**: `com.nearlone.page_planner`

## Build & Run Commands

```bash
# Build the project
./mvnw clean package

# Run with local profile (required for database credentials)
./mvnw spring-boot:run -Dspring-boot.run.profiles=local

# Run tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=ClassName

# Run specific test method
./mvnw test -Dtest=ClassName#methodName
```

**Important**: Create `src/main/resources/application-local.yml` with your database credentials (username/password). This file is gitignored.

## Architecture

### Module Structure

Four domain modules following vertical slice architecture:

- **user**: Authentication, registration, JWT token management
- **plan**: Long-term plans with categories, progress tracking, status management
- **task**: Daily tasks linked to long-term plans, completion tracking
- **reflection**: Daily reflection entries (goals and retrospectives)
- **activity**: Focus time logging and heatmap data aggregation

Each module follows 4-layer architecture:
```
module/
├── controller/     # REST endpoints, parameter validation
├── service/        # Business logic (interface + impl)
├── mapper/         # MyBatis-Plus data access (extends BaseMapper<T>)
└── pojo/
    ├── entity/     # Database entities (@TableName)
    ├── dto/        # Request objects (validation annotations)
    └── vo/         # Response objects (never return entities directly)
```

### Common Infrastructure

- **Result<T>**: Unified response wrapper (code, message, data)
- **GlobalExceptionHandler**: Catches BusinessException, validation errors, generic exceptions
- **JwtInterceptor**: Extracts userId from "Bearer {token}" and stores in request.setAttribute("userId", userId)
- **JwtUtils**: Token generation and parsing
- **ResultCode**: Enum for standard response codes

### API Routing Convention

- `/api/v1/public/*` - Public endpoints (login, register)
- `/api/v1/user/*` - Authenticated user endpoints (requires JWT)
- `/api/v1/admin/*` - Admin endpoints (future use)

### Authentication Flow

1. JwtInterceptor intercepts requests to `/api/v1/user/*`
2. Extracts JWT from Authorization header (Bearer token)
3. Parses userId and stores in request attributes: `request.setAttribute("userId", userId)`
4. Controllers retrieve userId: `@RequestAttribute("userId") Long userId`
5. Service methods MUST accept userId parameter for data isolation

## Critical Business Logic

**Task Completion Side Effect**: When marking a task as completed via `PUT /api/v1/user/tasks/{id}/toggle`, the system must:
1. Update the task status in `daily_tasks` table
2. Record an activity entry in `focus_records` or equivalent table for heatmap tracking

This ensures the task completion heatmap accurately reflects user activity.

## Development Standards

### Dependency Injection
Use constructor injection with Lombok:
```java
@RequiredArgsConstructor
public class PlanController {
    private final PlanService planService;
}
```

### Data Access
Prefer MyBatis-Plus lambda queries over hardcoded field names:
```java
// Good
lambdaQuery().eq(LongTermPlan::getUserId, userId).list()

// Avoid
query().eq("user_id", userId).list()
```

### Validation
Use Jakarta validation annotations in DTOs, not manual null checks in controllers:
```java
@NotBlank(message = "标题不能为空")
@Size(max = 100, message = "标题长度不能超过100")
private String title;
```

### API Documentation
All controllers and methods must have SpringDoc annotations:
```java
@Tag(name = "长期计划接口")
public class PlanController {
    @Operation(summary = "获取计划列表")
    public Result<List<PlanVO>> listPlans() { }
}
```

### Entity to VO Conversion
NEVER return entity objects directly to clients. Always convert to VO objects.

### Object Types
Use wrapper types (Long, Integer) instead of primitives (long, int) to avoid MyBatis update issues with default values.

## API Documentation

Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

API design specification available in `api-design.md` (Chinese).

## Configuration

- **Main config**: `application.yml` - shared settings, database URL, MyBatis-Plus config
- **Local config**: `application-local.yml` - local database credentials (gitignored)
- **Active profile**: Set via `spring.profiles.active=local`

MyBatis-Plus features enabled:
- Camel case to underscore mapping
- Logical delete (deleted field: 0=active, 1=deleted)
- SQL logging to stdout
