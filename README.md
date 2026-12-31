# SchemaGuard

**Know what changed. Know what broke. Protect your data.**

SchemaGuard is a PostgreSQL-first database migration integrity analyzer designed to inspect database changes, identify potential risks, and help developers understand the impact of migrations.

The long-term goal is to make database migrations safer through schema comparison, data analysis, risk classification, and detailed reports.

## Current Status

**Version:** 0.2  
**Stage:** Database Discovery

Implemented:
- PostgreSQL database connectivity.
- Database table discovery.
- Column metadata discovery.
- Constraint discovery.
- Index discovery.
- REST API for retrieving database metadata.
- Basic automated testing.

Not implemented yet:
- Snapshot creation and storage.
- Before-and-after schema comparison.
- Data change detection.
- Risk classification and reporting.

## Tech Stack

- Java 25
- Spring Boot 4.2.1
- Spring JDBC
- PostgreSQL 18
- Maven

## Getting Started

### Prerequisites

- JDK 25
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/VoidArchitects/SchemaGuard.git
cd SchemaGuard
```

### 2. Create the PostgreSQL database and user

Create a PostgreSQL database named `schemaguard` and a database user named `schemaguard_user`.

Configure the user's password in your environment. Do not commit database credentials to the repository.

### 3. Configure the database password

In PowerShell:

```powershell
$env:SCHEMAGUARD_DB_PASSWORD="your_database_password"
```

### 4. Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

## API

### Discover database metadata

```http
GET /api/metadata/tables
```

Returns discovered database metadata, including:

- Tables
- Columns and data types
- Nullability and column positions
- Constraints and their definitions
- Indexes and their definitions

### Health Check

```http
GET /actuator/health
```

## Running Tests

Run the test suite using:

```powershell
.\mvnw.cmd clean test
```

## Roadmap

| Version | Planned functionality |
|---|---|
| v0.1 | Project foundation and database connectivity |
| v0.2 | PostgreSQL metadata discovery |
| v0.3 | Snapshot engine |
| v0.4 | Schema comparison |
| v0.5 | Data comparison |
| v0.6 | Risk analysis and reporting |
| v1.0 | First complete release |

## Project Vision

SchemaGuard aims to help developers understand database migrations before they become production problems.

Future capabilities include migration impact analysis, evidence-backed findings, historical comparisons, and CI/CD integration.

---

**Built with Java and Spring Boot.**