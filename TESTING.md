# Testing & Verification

## What was verified

- **Frontend (client):** `npm install` and `npm run build` succeed. TypeScript compiles and Vite produces a production build.
- **Backend:** Project structure, POMs, and the single unit test in `user-service` are in place. Backend build and tests require JDK 17+ and Maven (or the included Maven wrapper).

## Run tests locally

### Frontend

```bash
cd client
npm install
npm run build
# or
npm test
```

To run the dev server:

```bash
npm run dev
```

Then open http://localhost:5173 and test:

- Sign up (first name, email .com/.org/.in, password 8–16 with upper, lower, digit, special).
- Log in, then open Dashboard and post a tweet (280 chars), delete a tweet.

### Backend (requires JDK 17+ and Maven or Maven wrapper)

From the project root:

**Option A – Maven wrapper (no global Maven):**

```bash
chmod +x mvnw
./mvnw clean install
```

**Option B – Maven installed:**

```bash
mvn clean install
```

This will:

- Build all modules (gateway, user, tweet, following, search, media).
- Run unit tests (e.g. `UserServiceTest` in user-service).

To run tests only (no install):

```bash
./mvnw test
# or
mvn test
```

### Run a single service’s tests

```bash
./mvnw test -pl user-service
# or
mvn test -pl user-service
```

### Integration / manual API checks

1. Start MySQL and (optionally) Consul.
2. Start each backend service (e.g. gateway on 8080, user-service on 8081, etc.).
3. Use the frontend (with dev server and proxy to gateway) or Postman:

- `POST /api/users/register` – register.
- `POST /api/users/login` – login.
- `GET /api/tweets/user/{id}` – list tweets.
- `POST /api/tweets` with header `X-User-Id: 1` – create tweet.

## Current test coverage

- **user-service:** `UserServiceTest` – register (success, email already registered, passwords do not match).
- **Other services:** No unit tests yet; add JUnit + Mockito tests for service methods to reach the desired coverage (e.g. 80%).

## Troubleshooting

- **Frontend build fails:** Run `npm ci` in `client/`, then `npm run build` again.
- **Backend “mvn: command not found”:** Use the wrapper: `./mvnw clean install` from the project root.
- **Backend “JAVA_HOME not set”:** Set `JAVA_HOME` to your JDK 17+ installation.
- **Tests fail (e.g. Consul):** Run with `-DskipTests` to only build: `./mvnw clean install -DskipTests`.
