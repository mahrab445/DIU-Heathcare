# DIU Healthcare – Hospital System 🏥

This document outlines the steps to build, run, and understand the DIU Healthcare Hospital System. 

## Build and Run Instructions

### Prerequisites

* Java Development Kit (JDK) 21 or higher
* Apache Maven
* Windows operating system

### Project Structure

```
src
└── main
    ├── java
    │   └── com
    │       └── diuhealthcarecure
    │           └── backend
    │               ├── BackendApplication.java
    │               ├── config
    │               │   ├── CorsConfig.java
    │               │   └── SecurityConfig.java
    │               ├── controller
    │               │   ├── AppointmentController.java
    │               │   ├── AuthController.java
    │               │   ├── DoctorController.java
    │               │   ├── EmergencyController.java
    │               │   ├── PatientController.java
    │               │   └── StaffController.java
    │               ├── model
    │               │   ├── Appointment.java
    │               │   ├── AppointmentRequest.java
    │               │   ├── Doctor.java
    │               │   ├── EmergencyAlert.java
    │               │   ├── EmergencyAlertRequest.java
    │               │   ├── LoginRequest.java
    │               │   ├── Patient.java
    │               │   ├── RegisterRequest.java
    │               │   ├── Staff.java
    │               │   └── User.java
    │               ├── repository
    │               │   ├── AppointmentRepository.java
    │               │   ├── DoctorRepository.java
    │               │   ├── EmergencyAlertRepository.java
    │               │   ├── PatientRepository.java
    │               │   ├── StaffRepository.java
    │               │   └── UserRepository.java
    │               └── service
    │                   ├── AppointmentService.java
    │                   ├── DoctorService.java
    │                   ├── EmergencyService.java
    │                   ├── PatientService.java
    │                   ├── StaffService.java
    │                   └── UserService.java
    └── resources
        ├── static
        │   ├── css/      # All CSS files
        │   ├── js/       # All JavaScript files
        │   └── images/   # Image assets
        ├── templates
        │   └── index.html
        ├── application.properties
        ├── application-local.properties
        ├── data.sql
        └── schema.sql
```

### Building the Application

Navigate to the `diuhealth` directory and build the application using Maven:

```powershell
cd diuhealth
mvn clean install
```

### Running the Application

To run the application with an in-memory H2 database (for local testing), use the `local` Spring profile:

```powershell
cd diuhealth
java -jar target/backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
```

### Sample `application-local.properties`

This file configures the application to use an in-memory H2 database for local development and testing. Create this file at `/home/ubuntu/Diuhealthcare-Cure-Hospital-System-main/Diuhealthcare-Cure-Hospital-System-main/diuhealthcarecure/src/main/resources/application-local.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
logging.level.org.springframework.security=DEBUG
```

## Tested Logs (Successful Startup)

```
...(content truncated)r$InitializeUserDetailsManagerConfigurer : Global AuthenticationManager configured with UserDetailsService bean with name inMemoryUserDetailsManager
2025-08-11T01:58:02.401-04:00 DEBUG 3438 --- [           main] o.s.s.web.DefaultSecurityFilterChain     : Will secure any request with filters: DisableEncodeUrlFilter, WebAsyncManagerIntegrationFilter, SecurityContextHolderFilter, HeaderWriterFilter, LogoutFilter, RequestCacheAwareFilter, SecurityContextHolderAwareRequestFilter, AnonymousAuthenticationFilter, ExceptionTranslationFilter, AuthorizationFilter
2025-08-11T01:58:02.735-04:00  INFO 3438 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port 8080 (http) with context path '/'
2025-08-11T01:58:02.752-04:00  INFO 3438 --- [           main] c.diuhealthcarecure.backend.BackendApplication  : Started BackendApplication in 6.319 seconds (process running for 6.825)
```

## Features

- User Authentication and Authorization
- Doctor Management
- Patient Management
- Appointment Scheduling
- Emergency Alert System
- Staff Management
- Responsive Web Interface

## Technical Stack

- Backend:
  - Spring Boot
  - Spring Security
  - Spring Data JPA
  - H2 Database (for development)
- Frontend:
  - HTML5
  - CSS3
  - JavaScript
  - Responsive Design

## Access Points

Once the application is running, you can access:

- Main Application: http://localhost:8080
- H2 Console (if enabled): http://localhost:8080/h2-console

## Security

The application implements security measures including:
- CORS Configuration
- Spring Security Integration
- User Authentication
- Role-based Access Control

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

