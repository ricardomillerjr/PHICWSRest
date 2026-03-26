# GEMINI.md - NDU Project

## Project Overview
NDU is a Spring Boot 2.7.18 application built on Java 8, designed to handle claims deletion operations. It provides a RESTful API that interfaces with an Oracle database, primarily through stored procedures.

### Infrastructure Context
- **Remote WebLogic Server**: `172.21.53.175`
- **Oracle Database**: Located on the same remote host (`172.21.53.175:1530`).

## Building and Running
### Recommended Workflow
Always use the Maven Wrapper (`./mvnw`) instead of system Maven or IDE-bundled Maven (like NetBeans 8.2), as older versions fail to connect to Maven Central due to the mandatory HTTPS requirement (results in 501 error).

- **Build the project**: `./mvnw clean package`
- **Run locally**: `JAVA_HOME=/home/millerr/.sdkman/candidates/java/8.0_461 ./mvnw spring-boot:run`
- **Run tests**: `./mvnw test`
- **Package for production**: `./mvnw clean package` (generates a `.war` file in `target/` for deployment to WebLogic).

## Architecture and Design
The project follows a standard Spring Boot layered architecture, with some specific quirks:

- **Controller Layer**: Handles REST requests. Uses token-based authentication (header `Token`).
- **Service Layer**: Contains business logic. Interfaces are in `service/`, and implementations are in `service/impl/`.
- **Repository Layer**: Handles database interaction. **Note**: There is a persistent typo in the naming: `phic.gov.ph.ndu.repository.CliamsRepository` (instead of *Claims*).
- **Implementation Location**: Unusually, `CliamsRepositoryImpl` is located in `phic.gov.ph.ndu.service.impl` instead of a repository-specific implementation package.
- **Database Access**: Uses `DataSource.getConnection(username, password)` to create connections dynamically based on the credentials extracted from the security token. It calls Oracle stored procedures using `CallableStatement`.

## Development Conventions
- **Naming**: Follow existing patterns even if they contain typos (e.g., `CliamsRepository`) to ensure consistency across the codebase.
- **Dependency Injection**: Use constructor injection. Note that some existing controllers (like `ClaimsController`) have `@RequiredArgsConstructor` but fields are not marked `final`, which prevents automatic injection—this should be corrected when modifying these files.
- **Database Configuration**: The application uses profiles (default: `weblogic`). It supports both JNDI (`jndiDataSource`) and direct JDBC (`localDataSource`) configurations.
- **Lombok**: Use Lombok annotations (`@Data`, `@Getter`, `@Setter`, `@RequiredArgsConstructor`) to minimize boilerplate.

## Key Files
- `src/main/resources/application.properties`: Main configuration (server port, profiles, database settings).
- `src/main/java/phic/gov/ph/ndu/controller/ClaimsController.java`: Main API endpoint.
- `src/main/java/phic/gov/ph/ndu/service/impl/CliamsRepositoryImpl.java`: Implementation of stored procedure calls.
- `src/main/java/phic/gov/ph/ndu/config/DataSourceConfig.java`: Configuration for JNDI and local data sources.
