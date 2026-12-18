# Bank Management System

A full-stack bank management application: an **Angular** single-page frontend talking to a **Spring Boot** REST API backed by **Microsoft SQL Server**.

## Overview

The system lets authorized staff manage:

- **Clients** and **persons** (including search by account number, deposits and withdrawals, total balance)
- **Transfers** between clients (with history by source / destination client)
- **Currencies** and **countries** (lookup by code / country, exchange-rate updates, currency conversion)
- **Users** and **permissions** (role-based access, BCrypt-hashed passwords)
- **Login logs** (audit trail of sign-ins)

## Technologies

| Layer    | Stack |
|----------|-------|
| Backend  | Java 17, Spring Boot, Spring Web, Spring Data JPA (Hibernate), Spring Security, Maven Wrapper |
| Database | Microsoft SQL Server (`mssql-jdbc`) |
| Frontend | Angular 14, TypeScript 4.7, npm |

## Repository structure

```text
BankManagementSystem/
├── Backend/    # Spring Boot REST API
├── Frontend/   # Angular application
├── README.md
└── .gitignore
```

## Prerequisites

- Java 17
- Node.js and npm (a version compatible with Angular 14)
- Microsoft SQL Server with the database schema already created

## Database configuration

The backend uses `spring.jpa.hibernate.ddl-auto=validate`, so it **does not create tables**: the database and its schema must already exist (default database name: `BankMangmentSystem`).

No credentials are stored in the repository. They are read from environment variables:

| Variable      | Description | Default |
|---------------|-------------|---------|
| `DB_URL`      | JDBC connection string | `jdbc:sqlserver://localhost:1433;databaseName=BankMangmentSystem;encrypt=true;trustServerCertificate=true` |
| `DB_USERNAME` | SQL Server user | required |
| `DB_PASSWORD` | SQL Server password | required |

`Backend/.env.example` is a template only; Spring does not load `.env` files automatically, so export the variables in your shell (or your IDE run configuration). Never commit real credentials.

## Backend setup

From `Backend/`:

PowerShell:
```powershell
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
.\mvnw.cmd spring-boot:run
```

Bash:
```bash
export DB_USERNAME=your_username
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080`.

## Frontend setup

From `Frontend/`:

```bash
npm install
npm start -- --port 4802
```

Open `http://localhost:4802`. Keep the backend running.

## API configuration

- The frontend calls the API at `http://localhost:8080/api` (set in `Frontend/src/app/services/bank.service.ts`; the auth interceptor in `Frontend/src/app/interceptors/auth.interceptor.ts` matches the same base URL). Change both if you deploy the backend elsewhere.
- CORS in `Backend/src/main/java/com/Bank/Management/config/SecurityConfig.java` allows the origins `http://localhost:4200`, `4300`, `4800` and `4802`. Add your own origin there if you serve the frontend from another address.

### Main endpoints

| Resource | Base path |
|----------|-----------|
| Authentication | `/api/auth` (`POST /login`) |
| Clients | `/api/clients` (CRUD, `/by-account/{n}`, `/{id}/deposit`, `/{id}/withdraw`, `/total-balance`) |
| Persons | `/api/persons` |
| Transfers | `/api/transfers` (`/source/{clientId}`, `/destination/{clientId}`) |
| Currencies | `/api/currencies` (`/by-code/{code}`, `/by-country/{name}`, `/{id}/rate`, `/convert`) |
| Countries | `/api/countries` |
| Users | `/api/users` |
| Login logs | `/api/login-logs` (`/user/{userId}`) |

Endpoints other than `/api/auth/**` require authentication and the matching permission (e.g. `ALL`, `LIST_CLIENTS`, `FIND_CLIENT`, `TRANSACTIONS`).

## Notes

`node_modules/`, `target/`, `dist/`, `.angular/` and IDE files are excluded via `.gitignore`.
