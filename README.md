# Bank Management System — Full Stack

This repository contains both parts of the project:

- `Frontend/` — Angular 14 application.
- `Backend/` — Java 17, Spring Boot REST API with Spring Data JPA, Spring Security, and Microsoft SQL Server.

## Requirements
- Node.js and npm (compatible with the Angular 14 project)
- Java 17
- Microsoft SQL Server

## Run the backend
Open a terminal in `Backend/` and configure the database environment variables in PowerShell:

```powershell
$env:DB_URL="jdbc:sqlserver://localhost:1433;databaseName=BankMangmentSystem;encrypt=true;trustServerCertificate=true"
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
.\mvnw.cmd spring-boot:run
```

The backend API is configured to use `http://localhost:8080/api` from the frontend.

## Run the frontend
Open another terminal in `Frontend/`:

```bash
npm install
npm start -- --port 4802
```

Then open `http://localhost:4802`. Keep the backend running while using API-backed features.

## Database notes
The backend uses `spring.jpa.hibernate.ddl-auto=validate`; the SQL Server database and expected schema must already exist. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for your own environment. Never commit real credentials. `Backend/.env.example` is a template only; Spring does not automatically load it as environment variables.

## Repository structure
```text
BankManagementSystem/
├── Frontend/
└── Backend/
```

## Verification status
This package combines the supplied frontend and backend project archives. A fresh dependency install, frontend build, backend build, database connection, and end-to-end tests have not been run as part of packaging.
