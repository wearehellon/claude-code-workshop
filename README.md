# Aurora — Facility Monitoring

A small facility-monitoring system used as the hands-on codebase in Hellon's
**Claude Code workshop**. Sensors around a facility report temperature
readings to a Spring Boot backend; a React dashboard shows each device's
latest value, status, and reading history.

This is a training application. It is intentionally imperfect: it contains
a few bugs and a backlog of feature requests — see [`docs/TASKS.md`](docs/TASKS.md).

## Architecture

```
frontend/   React 19 + TypeScript + Vite  (dev server on :5173, proxies /api)
backend/    Spring Boot 4 + Java 25       (REST API on :8080, H2 in-memory DB)
```

The backend seeds a fleet of devices with 48 hours of history on startup and
simulates live sensor traffic every 10 seconds. Data lives in an in-memory
H2 database — nothing to install, and every restart gives you a clean slate.

## Prerequisites

- **JDK 21 or newer** (25 LTS recommended) — check with `java -version`
- **Node.js 22 or newer** (24 LTS recommended) — check with `node --version`
- **Git**

No database, Docker, or other services needed.

## Running the app

**Terminal 1 — backend:**

```bash
cd backend
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The first run downloads Maven and dependencies; give it a few minutes.

**Terminal 2 — frontend:**

```bash
cd frontend
npm install
npm run dev
```

Open <http://localhost:5173>.

## Running the tests

```bash
cd backend && ./mvnw test     # Windows: mvnw.cmd test
cd frontend && npm test
```

## Useful extras

- H2 console: <http://localhost:8080/h2-console> (JDBC URL `jdbc:h2:mem:aurora`, user `sa`, empty password)
- API examples:
  - `GET http://localhost:8080/api/devices`
  - `GET http://localhost:8080/api/devices/1/readings?hours=24`
  - `POST http://localhost:8080/api/readings` with `{"deviceId": 1, "value": 22.5}`

## Workshop notes

Your tasks for the session live in [`docs/TASKS.md`](docs/TASKS.md) (also
published as GitHub issues). A reference `CLAUDE.md` is provided at
[`docs/CLAUDE.md.example`](docs/CLAUDE.md.example) — but creating your own is
part of the exercise, so don't peek too early.

## License

MIT — see [LICENSE](LICENSE).
