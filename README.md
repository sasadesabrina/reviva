# ReViva

### Technology for food redistribution and social impact.

ReViva is a food redistribution platform designed to connect surplus food donors with social institutions, helping reduce food waste and strengthen food security.

The project aims to build a technology-driven ecosystem where food donations can be registered, classified, matched, reserved, collected, and tracked through a structured and reliable digital platform.

---

## The Problem

A significant amount of food is discarded while social institutions continue to face challenges in accessing food supplies.

The problem is not only the availability of surplus food, but also the lack of efficient coordination between those who have it and those who need it.

ReViva aims to bridge this gap through technology, improving the process of food redistribution and creating opportunities for measurable social impact.

## The Solution

ReViva is being designed around three main capabilities:

- **Donation Management:** registration and management of surplus food donations.
- **Smart Matching:** identifying compatible donors and receiving institutions based on relevant criteria such as location, food category, availability, and capacity.
- **Food Intelligence:** classifying food descriptions to support more structured donation information.

The platform also aims to provide traceability throughout the donation lifecycle, from registration to receipt.

---

## Architecture

The proposed architecture follows a service-oriented approach, with a central backend responsible for business rules and transactional consistency.

| Component | Technology | Responsibility |
|---|---|---|
| Core Backend | Java 17, Spring Boot | Main business logic and transactions |
| Matching Service | C#, ASP.NET Core | Compatibility analysis and matching scores |
| Food Intelligence | Python, FastAPI | Food description classification |
| Frontend | React, Next.js, TypeScript | User interface |
| Database | Oracle Database XE | Persistent data storage |
| Cloud Infrastructure | Microsoft Azure | Planned hosting and cloud services |

### Architectural Principles

- Centralized transaction ownership in the Java Core.
- Separation of responsibilities between services.
- API-based communication between components.
- Data consistency and traceability.
- Independent evolution of specialized services.

The Java Core is intended to remain the authoritative source for donation and reservation transactions. External services will provide recommendations and classification results without directly modifying core business data.

---

## Technology Stack

**Backend**
- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- Liquibase

**Database**
- Oracle Database XE 21c

**Development & Testing**
- Git
- GitHub
- Postman / Insomnia
- Podman / Docker

**Planned Technologies**
- C# / ASP.NET Core
- Python / FastAPI
- React / Next.js / TypeScript
- Microsoft Azure

---

## Current Development Status

ReViva is under active development. The initial backend foundation has been established.

### Implemented

- Spring Boot backend initialized.
- Oracle Database connection configured.
- Database versioning with Liquibase.
- Initial relational schema created.
- Organization domain implemented.
- Organization registration endpoint.
- Organization listing endpoint.
- Organization retrieval by ID.
- Request validation.
- Centralized exception handling.
- Manual API testing.

### Planned

- User authentication and authorization.
- Donation management.
- Reservation lifecycle.
- Collection and receipt tracking.
- Automated testing.
- Matching service.
- Food classification service.
- Frontend application.
- Cloud deployment and infrastructure.

---

## Project Structure

```text
reviva/
├── backend/
│   └── reviva-core/
├── contracts/
├── docs/
├── frontend/
├── infrastructure/
├── ml/
└── .github/
```

The repository is organized to support the gradual development of the platform and its independent components.

---

## Project Goals

ReViva aims to explore how software architecture, distributed systems, data management, and intelligent classification can contribute to a real-world social challenge.

Beyond building an application, the project focuses on engineering practices such as maintainability, separation of concerns, data consistency, and system traceability.

---

**ReViva | Technology connecting surplus food to social impact.**
