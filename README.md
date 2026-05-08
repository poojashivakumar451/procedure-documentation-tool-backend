# Tool-32: Procedure Documentation Tool

A robust, enterprise-grade system for documenting, managing, and tracking Standard Operating Procedures (SOPs). Built with a modern microservices-ready architecture using Spring Boot, React, PostgreSQL, and Redis.

## 🚀 Overview

Tool-32 is designed to ensure organizational compliance and operational efficiency. It provides a secure platform for creating procedures, tracking deadlines, and automating communication via email notifications.

### Key Features
- **JWT Authentication**: Secure login, registration, and token refreshing.
- **RBAC (Role-Based Access Control)**: Restricted administrative actions (POST/PUT/DELETE) to ADMIN users.
- **Redis Caching**: High-performance data retrieval with 10-minute TTL.
- **Automated Notifications**: Daily morning reminders and hourly deadline alerts via JavaMail.
- **Dockerized Environment**: One-command orchestration for all 5 services.
- **Premium UI**: Professional interface with Glassmorphism, skeletons, and brand-compliant (#1B4F8A) styling.

---

## 🏗 Architecture

```mermaid
graph TD
    User((User)) -->|HTTPS| Frontend[React Frontend - Nginx]
    Frontend -->|API Requests| Backend[Spring Boot Backend]
    Backend -->|Store/Retrieve| DB[(PostgreSQL)]
    Backend -->|Cache| Redis((Redis))
    Backend -->|Process AI| AI[AI Service - Python]
    Backend -->|Send Alerts| Mail[SMTP Server]
    
    subgraph "Docker Containerized Environment"
        Frontend
        Backend
        DB
        Redis
        AI
    end
```

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed:
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- [Java 17+](https://adoptium.net/) (for local development)
- [Node.js 18+](https://nodejs.org/) (for local frontend development)
- [Maven 3.8+](https://maven.apache.org/) (optional, as Docker handles builds)

---

## 🛠 Setup Steps

### 1. Clone the Repository
```bash
git clone https://github.com/your-repo/documentationtool.git
cd documentationtool
```

### 2. Configure Environment Variables
Create a `.env` file in the root directory (see the reference table below).

### 3. Launch the Application
Run the following command to build and start all 5 services:
```bash
docker-compose up --build
```

### 4. Access the Services
- **Frontend UI**: [http://localhost:80](http://localhost:80)
- **Backend API**: [http://localhost:8080/api](http://localhost:8080/api)
- **Swagger Docs**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **Actuator Health**: [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health)

---

## 🔑 .env Reference Table

| Variable | Description | Default Value |
| :--- | :--- | :--- |
| `DB_URL` | PostgreSQL JDBC Connection URL | `jdbc:postgresql://db:5432/tool32` |
| `DB_USERNAME` | Database username | `postgres` |
| `DB_PASSWORD` | Database password | `root123` |
| `REDIS_HOST` | Redis host name | `redis` |
| `JWT_SECRET` | Secret key for signing JWT tokens | `myVeryStrongSecretKey...` |
| `JWT_EXPIRATION` | Token validity in milliseconds | `86400000` (24h) |
| `MAIL_HOST` | SMTP server host | `smtp.gmail.com` |
| `MAIL_USERNAME` | Email for notifications | `your-email@gmail.com` |
| `MAIL_PASSWORD` | App password for email | `your-app-password` |

---

## 🧪 Testing

### Backend Unit Tests
Run the 10+ JUnit 5 tests using Maven:
```bash
./mvnw test
```

### Docker Integration Test
To perform a clean reset and test the full integration:
```bash
docker-compose down -v && docker-compose up --build
```

---

## 🛡 Security & Compliance
- **Authentication**: JWT (JSON Web Tokens) with Refresh Token support.
- **Authorization**: Role-Based Access Control (RBAC) via `@PreAuthorize`.
- **Audit Logging**: Automatic tracking of `created_at` and `updated_at` for all records.

---

*Developed with ❤️ for the Procedure Documentation Team.*
