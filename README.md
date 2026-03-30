# WinWin Test

## How to Run

```bash
# Build JARs
./gradlew :auth-api:bootJar :data-api:bootJar -x test

# Start everything
docker compose up -d --build
```

## API Endpoints

| Method | URL | Auth | Description |
|--------|-----|------|-------------|
| POST | `/api/auth/register` | No | `{ "email": "a@a.com", "password": "pass" }` → 201 |
| POST | `/api/auth/login` | No | `{ "email": "a@a.com", "password": "pass" }` → JWT token |
| POST | `/api/process` | Bearer token | `{ "text": "hello" }` → `{ "result": "OLLEH" }` |
| POST | `/api/transform` | X-Internal-Token | `{ "text": "hello" }` → `{ "result": "OLLEH" }` (data-api, internal only) |
