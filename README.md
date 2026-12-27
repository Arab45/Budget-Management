# Expense Tracking and Budgeting API

A backend API for helping individuals understand their spending, manage income and expenses, and stay within monthly budgets. The project is built with Java and Spring Boot, with PostgreSQL as its relational database.

> **Project status:** The current starter includes user registration and session-based authentication. Income, expense, budget, reporting, and analytics features are planned and are not yet implemented.

## Features

### Available

- User registration and login
- Session-based authentication and logout
- Current-user profile endpoint
- CSRF token endpoint for clients making authenticated requests

### Planned

- Record and manage income
- Record, update, and categorize expenses
- Create and track monthly budgets
- Generate monthly financial summaries
- Export financial reports as PDF
- Automatically calculate monthly budgets
- Send spending notifications
- Provide financial analytics and spending insights

## Technology

| Tool | Purpose |
| --- | --- |
| Java 17 | Application runtime and language |
| Spring Boot | Application framework and API foundation |
| Spring Web MVC | REST API endpoints |
| Spring Data JPA / Hibernate | Persistence and database access |
| PostgreSQL | Relational database for users and financial records |
| Spring Security | Authentication, session management, CSRF protection, and password hashing |
| Jakarta Bean Validation | Request validation |
| Maven | Build and dependency management |
| Cloudinary *(planned)* | Optional cloud storage for user-uploaded images, such as profile photos or category icons; not for storing financial records |
| PDF generation library *(to be selected)* | Planned PDF report export |

## Requirements

- Java 17 or newer
- PostgreSQL
- Maven (or use the included Maven Wrapper)

## Getting started

1. Clone the repository and open the project directory.
2. Create a PostgreSQL database for the application.
3. Set the environment variables below in your shell or in a local `.env` file at the project root. Keep real credentials out of source control.
4. Start the application:

   ```bash
   ./mvnw spring-boot:run
   ```

### Environment variables

| Variable | Description | Example |
| --- | --- | --- |
| `DB_URL` | PostgreSQL JDBC connection URL | `jdbc:postgresql://localhost:5432/budget_management` |
| `DB_USERNAME` | PostgreSQL username | `postgres` |
| `DB_PASSWORD` | PostgreSQL password | Set locally; do not commit it |
| `SESSION_TIMEOUT` | HTTP session timeout | `30m` |
| `SESSION_COOKIE_SAME_SITE` | SameSite policy for the session cookie | `Lax` |

The application currently uses Hibernate schema update (`ddl-auto=update`) for development. Use a managed schema migration approach before deploying to production.

## Authentication API

The current authentication routes are:

| Method | Route | Description |
| --- | --- | --- |
| `POST` | `/api/auth/register` | Register a user |
| `POST` | `/api/auth/login` | Log in and create an authenticated session |
| `GET` | `/api/auth/me` | Get the authenticated user's profile |
| `GET` | `/api/auth/csrf` | Retrieve a CSRF token for subsequent requests |
| `POST` | `/api/auth/logout` | Log out and invalidate the session |

Registration, login, and CSRF token routes are public. Other routes require authentication. The API uses an HTTP session cookie; clients should retain the session cookie and include the returned CSRF token in the configured request header for state-changing requests.

## Build and tests

Run the test suite:

```bash
./mvnw test
```

Build the application:

```bash
./mvnw package
```

## Roadmap

1. Complete the authentication foundation and add API tests.
2. Add income and expense records with spending categories.
3. Add monthly budgets and budget progress calculations.
4. Add monthly summaries, analytics, and spending notifications.
5. Add PDF report export and, if needed, Cloudinary-backed image uploads.