# Library Management System — CRUD REST API

Layered-architecture CRUD REST API built with **Spring Boot 3**, **Gradle**, and **PostgreSQL**.

The project is developed incrementally, checkpoint by checkpoint. Each checkpoint lives on its own Git branch and is merged into `main` once complete. This README is updated at the end of every checkpoint.

## Tech Stack
- Java 21
- Spring Boot 4.1.0
- Spring Data JPA / Hibernate
- PostgreSQL 16
- Gradle
- Lombok
- Manual DTO converters (no MapStruct)
- springdoc-openapi (Swagger UI)
- spring-dotenv (.env support)
- Docker Compose (PostgreSQL container)
- JUnit 5, Mockito

## Progress / Checkpoints

| # | Checkpoint | Branch | Status |
|---|------------|--------|--------|
| 1 | Project structure + Entity design + Docker/env setup | `checkpoint-1-project-setup-entity` | ✅ Done |
| 2 | Layered architecture (Controller → Service → Repository) + DTOs | `checkpoint-2-layered-architecture-dto` | ⏳ Pending |
| 3 | Full CRUD endpoints (GET/POST/PUT/DELETE) | `checkpoint-3-crud-endpoints` | ⏳ Pending |
| 4 | Validation + centralized exception handling | `checkpoint-4-validation-exception-handling` | ⏳ Pending |
| 5 | Pagination & sorting | `checkpoint-5-pagination-sorting` | ⏳ Pending |
| 6 | Swagger / OpenAPI documentation | `checkpoint-6-swagger` | ⏳ Pending |
| 7 | Unit / integration testing (service layer) | `checkpoint-7-testing` | ⏳ Pending |

---

## ✅ Checkpoint 1 — Project Structure, Entity Design & Environment Setup

### What was done

**1. Project skeleton**
Initialized a Gradle-based Spring Boot 3 project (Java 17) with the base layered-architecture package layout: