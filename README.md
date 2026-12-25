# SpringBoot-Backend

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-JPA-4169E1?logo=postgresql&logoColor=white)
![Build](https://img.shields.io/badge/Build-Failing%20(Compile%20Error)-red)

SpringBoot-Backend (`CoreServices2`) is a minimal standalone Spring Boot 4.0.5 user signup/signin prototype configured for port `8001` and PostgreSQL database `mth`. It belongs to the early MicroTaskHub (`mth`) coursework lineage.

> **Build Status:** **Does not compile on HEAD** due to a parameter-type mismatch between `UserController.signin()` and `UsersService.signin()`.

---

## Key Features & Status

- **Implemented:** `POST /user/signup` (duplicate email check, defaults `role=1`, `status=1`) and `GET /user/welcome`.
- **Broken:** `POST /user/signin` calls `usersService.signin(user)` passing a `Users` object where `UsersService.signin(Map<String, Object>)` expects a `Map`.
- **Unused helper:** `JwtService.validateJWT()` is implemented but never invoked by any controller.

---

## Technology Stack

- Java 17, Spring Boot 4.0.5 (`war`), Spring WebMVC, Spring Data JPA, PostgreSQL driver, `jjwt` 0.13.0, `springdoc-openapi-starter-webmvc-ui` 3.0.2, Maven Wrapper.
- Unused declared dependency: `spring-boot-starter-mail`.

---

## System Architecture

```mermaid
flowchart LR
    Client["HTTP Client / Gateway"] --> Ctrl["UserController (/user/*, :8001)"]
    Ctrl --> Svc["UsersService + JwtService"]
    Svc --> Repo["UsersRepository (JPA)"]
    Repo --> DB[("PostgreSQL (mth)")]
```

---

## Project Structure

```text
SpringBoot-Backend/
├── CoreServices2/
│   ├── src/main/java/mth/
│   │   ├── controller/UserController.java
│   │   ├── models/Users.java
│   │   ├── repository/UsersRepository.java
│   │   ├── services/{JwtService,UsersService}.java
│   │   ├── CoreServices2Application.java
│   │   └── ServletInitializer.java
│   ├── src/main/resources/application.properties
│   ├── src/test/java/mth/CoreServices2ApplicationTests.java
│   ├── mvnw / mvnw.cmd
│   └── pom.xml
└── README.md
```

---

## Prerequisites

- **JDK 17+** and **PostgreSQL** (`mth` database)

---

## Installation and Setup

```bash
git clone https://github.com/tarunkartikeya/SpringBoot-Backend.git
cd SpringBoot-Backend/CoreServices2
.\mvnw.cmd compile   # Windows (./mvnw on Linux/macOS)
```

---

## Environment Variables

No environment variables are currently read by code. Database properties are hardcoded in `CoreServices2/src/main/resources/application.properties`.

---

## Testing and Validation

### Audit Compilation Check (Execution-Verified)

Command run on Windows (`JDK 25.0.3`):

```bash
cd CoreServices2
.\mvnw.cmd compile -q
```

Result: **Exit code `1` (compilation failure)**

```text
[ERROR] COMPILATION ERROR :
[ERROR] /CoreServices2/src/main/java/mth/controller/UserController.java:[26,54] incompatible types: mth.models.Users cannot be converted to java.util.Map<java.lang.String,java.lang.Object>
```

Only the default empty `CoreServices2ApplicationTests.contextLoads()` test exists.

---

## Known Security Issues and Limitations

1. **Compile error:** `UserController.signin()` must accept a DTO or `Map<String, Object>` matching `UsersService.signin()`.
2. **Hardcoded secrets:** PostgreSQL credentials (`application.properties`) and shared JWT signing secret (`JwtService.java`) are hardcoded.
3. **Plaintext passwords:** `UsersService` and `UsersRepository` store and compare passwords in plaintext.
4. **No Spring Security or validation:** Zero RBAC enforcement or input validation annotations; missing `/user/uinfo` endpoint expected by `SpringBoot-FullStack`'s gateway.

---

## Future Improvements

- Fix the `UserController.signin()` parameter type mismatch (prefer a typed login DTO with Bean Validation).
- Add Spring Security with BCrypt hashing and externalize secrets to environment variables.
- Add unit and MockMvc tests covering signup/signin.

---

## Contributors

- **Bhavana Tarun Bala Anjani Kartikeya** (`tarunkartikeya` / `klu-2500030890`) — sole contributor in git history (1 commit).

---

## License

No `LICENSE` file is currently present in this repository. All rights reserved by the author until a license is added.
