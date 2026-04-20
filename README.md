cd ~/JWT_AUTH && python3 << 'PYEOF'
content = """# JWT Authentication with Spring Security

## Experiment 7 - Secure Authentication using Spring Boot + JWT

### Overview
This project implements secure authentication using Spring Security with JWT token generation and validation.

### Features
- Login endpoint that authenticates user and returns JWT token
- Spring Security filter to validate incoming JWT tokens
- Role-Based Access Control (RBAC) with ADMIN and USER roles
- Protected endpoints using @PreAuthorize

### Tech Stack
- Java 17
- Spring Boot 3.5.13
- Spring Security
- JWT (jjwt 0.11.5)
- Maven

### Project Structure
