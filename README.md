# Distributed Job Scheduler

## Overview

A Spring Boot based Distributed Job Scheduler with secure JWT authentication, priority-based scheduling, retry mechanism, worker assignment, and REST APIs.

---

## Features

- User Registration
- User Login
- JWT Authentication
- Spring Security
- Job CRUD Operations
- Job Scheduler
- Priority Queue
- Retry Mechanism
- Worker Assignment
- Queue Statistics
- H2 Database
- Logging
- Exception Handling

---

## Tech Stack

- Java 24
- Spring Boot 3
- Spring Security
- Spring Data JPA
- H2 Database
- Gradle
- JWT

---

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── security
 ├── scheduler
 └── worker
```

---

## REST APIs

| Method | Endpoint |
|---------|----------|
| POST | /auth/register |
| POST | /auth/login |
| GET | /api/jobs |
| POST | /api/jobs |
| PUT | /api/jobs/{id} |
| DELETE | /api/jobs/{id} |
| GET | /api/jobs/stats |

---

## Run

```
./gradlew bootRun
```