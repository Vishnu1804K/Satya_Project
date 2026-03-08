# Twitter — Blogging Platform

A Twitter-like application where users can register, log in, post short messages (tweets), follow others, and search. Built as **microservices** (Spring Boot backend, React frontend).

---

## Table of Contents

- [What You Need](#what-you-need)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [Screenshots](#screenshots)
- [Quick Start](#quick-start)
- [Running the Application](#running-the-application)
- [APIs](#apis)
- [Testing](#testing)
- [Implementation Notes](#implementation-notes)
- [Troubleshooting](#troubleshooting)

---

## What You Need

| Requirement | Version / Notes |
|-------------|-----------------|
| **JDK** | 17 or higher |
| **Maven** | 3.8+ (or use the included `./mvnw` — no install needed) |
| **Node.js** | 18+ (for the React frontend) |
| **MySQL** | 8+ |
| **Consul** | Optional (for service discovery). You can run without it. |

---

## Project Structure

```
satya_project/
├── pom.xml                    # Parent POM (all modules)
├── mvnw                       # Maven wrapper — use this if Maven is not installed
├── gateway-service/           # API Gateway (entry point for all requests)
├── user-service/              # Registration, login, profile
├── tweet-service/             # Create, read, update, delete tweets
├── following-service/         # Follow / unfollow users
├── search-service/            # Search users and tweets
├── media-service/             # Upload and serve media (images, videos)
├── database/
│   └── ddl/                   # SQL scripts to create databases
│       ├── 01_users.sql
│       ├── 02_tweets.sql
│       └── 03_following.sql
├── client/                    # React + TypeScript frontend (Vite)
├── docs/
│   └── screenshots/           # Frontend UI screenshots (for README)
├── README.md
└── TESTING.md                 # How to run tests
```

---

## Architecture

| Service | Port | Purpose |
|---------|------|---------|
| **Gateway** | 8080 | Single entry point. Routes `/api/*` to the right microservice. Use this URL from the frontend. |
| **User** | 8081 | Register, login, get/update profile. |
| **Tweet** | 8082 | Create, read, update, delete tweets (max 280 characters). |
| **Following** | 8083 | Follow, unfollow, list followers and following. |
| **Search** | 8084 | Search users and tweets (calls user-service and tweet-service). |
| **Media** | 8085 | Upload and serve media for tweets. |

- **Frontend** runs on **port 5173** (Vite dev server) and proxies `/api` to the gateway at `http://localhost:8080`.
- Each backend service can use **Consul** for discovery; if Consul is not running, you can disable it in config.

---

## Screenshots

| Landing | Login |
|--------|-------|
| ![Landing page](docs/screenshots/landing.png) | ![Login page](docs/screenshots/login.png) |

| Sign up | Dashboard |
|---------|-----------|
| ![Sign up page](docs/screenshots/register.png) | ![Dashboard with tweet composer and feed](docs/screenshots/dashboard.png) |

---

## Quick Start

All commands below are from the **project root** (`satya_project/`), unless stated otherwise.

### Step 1: Database (MySQL)

Create the databases. Either run the DDL scripts:

```bash
mysql -u root -p < database/ddl/01_users.sql
mysql -u root -p < database/ddl/02_tweets.sql
mysql -u root -p < database/ddl/03_following.sql
```

Or use default settings and let the apps create the DBs on first run (`createDatabaseIfNotExist=true` in config). Set these if your MySQL is different:

- `MYSQL_HOST` (default: localhost)
- `MYSQL_PORT` (default: 3306)
- `MYSQL_USER` (default: root)
- `MYSQL_PASSWORD`
- `MYSQL_DATABASE` (per service: e.g. `twitter_users`, `twitter_tweets`, `twitter_following`)

### Step 2: Build the backend

Use the Maven wrapper (no Maven install required):

```bash
./mvnw clean install -DskipTests
```

If you have Maven installed:

```bash
mvn clean install -DskipTests
```

To run tests as well (requires MySQL and optionally Consul, or tests may be skipped):

```bash
./mvnw clean install
```

### Step 3: Install and run the frontend

```bash
cd client
npm install
npm run dev
```

Then open the URL shown in the terminal (e.g. **http://localhost:5173**). The frontend will talk to the gateway at `http://localhost:8080` via the Vite proxy.

---

## Running the Application

You need **all backend services** and the **gateway** running so that the frontend (and any API client) can reach them through the gateway.

### Start backend services

Open **separate terminals** for each. From the project root:

**Terminal 1 — Gateway (start this first if you use Consul):**

```bash
cd gateway-service && ../mvnw spring-boot:run
```

**Terminal 2 — User service:**

```bash
cd user-service && ../mvnw spring-boot:run
```

**Terminal 3 — Tweet service:**

```bash
cd tweet-service && ../mvnw spring-boot:run
```

**Terminal 4 — Following service:**

```bash
cd following-service && ../mvnw spring-boot:run
```

**Terminal 5 — Search service:**

```bash
cd search-service && ../mvnw spring-boot:run
```

**Terminal 6 — Media service:**

```bash
cd media-service && ../mvnw spring-boot:run
```

### Start the frontend

From the project root:

```bash
cd client
npm run dev
```

Then open **http://localhost:5173** in your browser.

### Optional: Consul (service discovery)

If you want to use Consul:

1. Install and start Consul (e.g. `consul agent -dev`).
2. Keep the default config in each service (Consul discovery enabled).

If Consul is **not** running, either start it or disable discovery in each service’s `application.yml` (e.g. set `spring.cloud.consul.enabled=false` and `spring.cloud.consul.discovery.enabled=false`).

---

## APIs

All requests from the frontend go to the **gateway** at **http://localhost:8080**. The gateway forwards by path:

| Path | Service | Examples |
|------|---------|----------|
| `/api/users` | User | Register, login, get/update profile |
| `/api/tweets` | Tweet | Create tweet, get by user, get by id, update, delete |
| `/api/following` | Following | Follow, unfollow, list followers/following |
| `/api/search` | Search | Search users, search tweets |
| `/api/media` | Media | Upload file, get file by name |

**Base URL when using the app:** `http://localhost:8080`

Examples:

- Register: `POST http://localhost:8080/api/users/register`
- Login: `POST http://localhost:8080/api/users/login`
- Create tweet: `POST http://localhost:8080/api/tweets` (body: `{ "content": "Hello" }`, header: `X-User-Id: 1`)

**Swagger UI** (when calling a service directly, not via gateway):

- User service: http://localhost:8081/api/users/swagger-ui.html  
- Tweet service: http://localhost:8082/api/tweets/swagger-ui.html  
- (Same pattern for other services on their ports.)

---

## Testing

- **Frontend:** From `client/`, run `npm run build` or `npm test` to verify the app builds.
- **Backend:** From the project root, run `./mvnw test` to run all tests, or `./mvnw test -pl user-service` for only user-service tests.

See **[TESTING.md](TESTING.md)** for detailed steps, including how to run with tests and how to skip them (e.g. `-DskipTests`).

---

## Implementation Notes

- **Layers:** Controller → Service → Repository. DTOs for requests/responses; entities are not exposed.
- **Validation:** Bean Validation plus custom rules (e.g. first name format, email domain .com/.org/.in, password strength).
- **Errors:** Custom exceptions and a global exception handler; consistent error messages.
- **Database:** Spring Data JPA; each service has its own DB/schema.
- **API docs:** Swagger/OpenAPI (springdoc) per service.
- **Circuit breaker:** Resilience4j in tweet-service and search-service (timeout, failure threshold, open duration as per SRS).

---

## Troubleshooting

| Problem | What to do |
|--------|------------|
| `mvn: command not found` | Use the wrapper: `./mvnw` instead of `mvn` (e.g. `./mvnw clean install -DskipTests`). |
| Tests fail (e.g. Consul or DB) | Build without tests: `./mvnw clean install -DskipTests`. Fix MySQL/Consul if you need tests. |
| Frontend cannot reach API | Ensure the **gateway** is running on 8080 and the frontend is using the dev server (proxy to 8080). |
| Port already in use | Set another port, e.g. `SERVER_PORT=9081` when starting that service. |
| MySQL connection refused | Check MySQL is running and that `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_USER`, `MYSQL_PASSWORD` match your setup. |

---

## Deliverables

- **Runnable JARs:** After `./mvnw clean install`, each service has a JAR under its `target/` folder (e.g. `user-service/target/user-service-1.0.0-SNAPSHOT.jar`).
- **Database scripts:** `database/ddl/` (users, tweets, follows).
- **Source code:** This repository (backend + `client/` frontend).
- **Docs:** This README and [TESTING.md](TESTING.md).
