# Agent Guidelines for NDU Project

## Project Overview

This is a Spring Boot 2.7.18 application with Java 8 using Maven as the build system. The project provides APIs for claims deletion operations with Oracle database connectivity.

## Build Commands

```bash
# Build the project
./mvnw clean package

# Run the application
./mvnw spring-boot:run

# Run tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=NduApplicationTests

# Run a single test method
./mvnw test -Dtest=NduApplicationTests#contextLoads

# Skip tests during build
./mvnw clean package -DskipTests

# Run with verbose output
./mvnw clean verify

# Run with specific Java version (recommended)
JAVA_HOME=/path/to/java/8 ./mvnw spring-boot:run
```

## Code Style Guidelines

### General Conventions

- **Package naming**: Use `phic.gov.ph.ndu` as base package
- **Java version**: Java 8 (minimum)
- **Framework**: Spring Boot 2.7.x
- **Build tool**: Maven (use `./mvnw` wrapper)
- **Comments**: DO NOT ADD ***ANY*** COMMENTS unless explicitly requested

### Project Structure

```
src/
├── main/java/phic/gov/ph/ndu/
│   ├── config/          # Configuration classes
│   ├── controller/      # REST controllers
│   ├── dto/             # Data Transfer Objects
│   ├── repository/      # Data access layer
│   └── service/         # Business logic (interface + impl/)
├── main/resources/      # Application properties
└── test/java/           # Test classes
```

### Naming Conventions

- **Classes**: PascalCase (e.g., `ClaimsController`, `MethodResult`)
- **Interfaces**: PascalCase (e.g., `ClaimsDeletionService`)
- **Implementations**: End with `Impl` (e.g., `ClaimsDeletionServiceImpl`)
- **Methods**: camelCase (e.g., `doDeleteUnpaidClaim`)
- **Variables**: camelCase
- **Constants**: UPPER_SNAKE_CASE

### Code Style

- **Lombok usage**: Use `@RequiredArgsConstructor`, `@Getter`, `@Setter`, `@Data` to reduce boilerplate
- **Import organization**: Group by: java/javax, org.springframework, other libraries, project imports
- **Braces**: K&R style (1TBS)
- **Indentation**: 4 spaces (standard Java)
- **Line length**: Max ~120 characters recommended
- **Logging**: Use `java.util.logging.Logger` (not SLF4J)

### DTOs

- Use plain Java classes or Lombok annotations
- Include no-arg constructor for JSON serialization
- Example:
  ```java
  public class MethodResult {
      private String message;
      public MethodResult() {}
      public MethodResult(String message) { this.message = message; }
      // getters/setters
  }
  ```

### Service Layer

- Define business logic in interfaces under `service/`
- Implementations go in `service/impl/`
- Use `@Service` or `@Component` annotation for Spring registration
- Inject dependencies via constructor (Lombok `@RequiredArgsConstructor` or explicit constructor)

### Controllers

- Use `@RestController` and `@RequestMapping`
- Return `ResponseEntity<?>` for flexibility
- Use DTOs for request/response bodies
- Add `@RequestHeader` for authentication tokens
- Handle errors with appropriate HTTP status codes

### Error Handling

- Return appropriate HTTP status codes (200, 400, 401, 500)
- Use `MethodResult` for simple messages
- Use `ErrorDebugResponse` for detailed error information
- Log errors appropriately

### Testing

- Test classes: `<ClassName>Tests.java`
- Use JUnit 5 (`org.junit.jupiter.api.Test`)
- Use `@SpringBootTest` for integration tests
- Place tests in `src/test/java/` matching main package structure

### Database

- Uses Oracle JDBC (`ojdbc8`)
- Configure connection in `application.properties`
- Repository layer uses JDBC template patterns

### Security

- Token-based authentication
- Validate tokens via `TokenValidator` service
- Extract user credentials from token payload

## Dependencies

Key dependencies (see `pom.xml`):
- Spring Boot Web
- Spring Boot JDBC
- Oracle JDBC driver
- Lombok
- Spring Boot WebFlux
- Spring Boot Test

## Common Patterns

### Repository Pattern
- Repository interfaces are in `repository/` package
- Implementation `CliamsRepositoryImpl` is unusually located in `service/impl/` (not `repository/impl/`)
- Note: There is a historical typo in the codebase - `CliamsRepository` (should be "Claims")
- Use JDBC template with `CallableStatement` for Oracle stored procedures
- Use `@Qualifier` when injecting DataSource beans

### Configuration Classes
- Place in `config/` package
- Use `@Configuration` annotation
- Example: `DataSourceConfig`, `WebClientConfig`, `AppConfig`

### Request/Response Flow
1. Controller receives request with token in header
2. Token is validated via `TokenValidator`
3. Payload is extracted via `GetPayloadService`
4. Service layer processes business logic
5. Repository executes database operations
6. Response is returned via DTOs

### Working with Oracle Database
- Connection details configured in `application.properties`
- Use named parameters in SQL queries when possible
- Handle Oracle-specific error codes appropriately

## Best Practices

1. **Always validate tokens** before processing requests
2. **Use DTOs** for all request/response bodies - never expose entities directly
3. **Return appropriate HTTP status codes** - 200 for success, 401 for auth failures, 500 for server errors
4. **Log errors** with meaningful context for debugging
5. **Use constructor injection** - avoid `@Autowired` on fields
6. **Keep controllers thin** - delegate business logic to services
7. **Write tests** for new functionality - place in matching test package structure
