# Weather Sensor API

A full-stack application for collecting and querying weather sensor data. Built with Spring Boot (backend), React (frontend), and PostgreSQL.

## Tech Stack

| Layer    | Technology                              |
|----------|-----------------------------------------|
| Backend  | Spring Boot 4, Java 21, Gradle          |
| Frontend | React 19, TypeScript, Vite              |
| Database | PostgreSQL 18                           |
| Infra    | Docker, Docker Compose                  |

## Project Structure

```
weather/
├── src/                          # Backend (Spring Boot)
│   ├── main/java/.../weather/
│   │   ├── controller/           # REST controllers + request/response DTOs
│   │   ├── entity/               # JPA entities (Sensor, SensorMetrics)
│   │   ├── repository/           # Spring Data JPA repositories
│   │   ├── service/              # Business logic
│   │   ├── mapper/               # MapStruct entity→DTO mappers
│   │   └── exception/            # Global exception handling
│   └── main/resources/
│       └── application.properties
│
├── weather-front-end/            # Frontend (React + TypeScript)
│   └── src/
│       ├── components/
│       │   ├── SensorList.tsx    # Lists all sensors
│       │   └── SensorDetails.tsx # Sensor metrics view
│       └── App.tsx               # Router setup
│
└── docker/                       # Docker configuration
    ├── docker-compose.yml        # Orchestrates all services
    ├── backend/Dockerfile        # Multi-stage Spring Boot build
    ├── frontend/Dockerfile       # Nginx-served React build
    └── postgres/
        └── init.sql              # Schema + seed data
```

## API Endpoints

**Sensors** — `GET /sensor/{guid}` · `GET /sensor/all` · `POST /sensor/list` · `POST /sensor/registration`

**Metrics** — `POST /metrics` · `GET /metrics/{guid}` · `POST /metrics/range` · `GET /metrics/avg/temperature[/{guid}]` · `GET /metrics/avg/humidity[/{guid}]`

## Running

**Docker (recommended):**
```bash
mkdir -p docker/postgres/data
docker-compose up --build 
```

Services: backend on `:8091`, frontend on `:5173`, postgres on `:5432`.

**Local dev:**
```bash
mkdir -p docker/postgres/data
docker-compose up --build postgres
./gradlew clean bootRun
```
