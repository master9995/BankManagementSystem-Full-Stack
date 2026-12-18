# Bank Management System — Backend

REST API backend built with Java 17, Spring Boot, Spring Data JPA, Spring Security, and Microsoft SQL Server.

## Requirements
- Java 17
- Maven (or the included Maven Wrapper)
- Microsoft SQL Server

## Configuration
Set these environment variables before running the application:
- `DB_URL` — JDBC URL for your SQL Server database
- `DB_USERNAME` — SQL Server username
- `DB_PASSWORD` — SQL Server password

The default JDBC URL targets a local SQL Server database named `BankMangmentSystem`. Update it through `DB_URL` if your database name or server differs.

## Run
Windows PowerShell:
```powershell
$env:DB_URL="jdbc:sqlserver://localhost:1433;databaseName=BankMangmentSystem;encrypt=true;trustServerCertificate=true"
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
.\mvnw.cmd spring-boot:run
```

Do not commit real credentials or local environment files.
