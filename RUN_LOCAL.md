Local run instructions

Prerequisites:
- Docker Desktop (or Docker Engine) and docker-compose installed
- Java 17 and Maven installed

Start services (PowerShell):

```powershell
cd C:\rsk\military-template
# start Postgres and Redis
docker-compose up -d postgres redis
```

Verify containers are healthy:

```powershell
docker ps
# or
docker inspect -f "{{.State.Health.Status}}" military-db
docker inspect -f "{{.State.Health.Status}}" military-redis
```

Run application:

```powershell
mvn -DskipTests spring-boot:run
```

Quick smoke flows (replace TOKEN where needed):

```bash
# register
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{"username":"user1","password":"pass123"}'
# login
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"username":"user1","password":"pass123"}'
# use token for movements (replace TOKEN)
curl -X POST http://localhost:8080/api/movements -H "Authorization: Bearer TOKEN" -H "Content-Type: application/json" -d '{"entityType":"EQUIPMENT","entityId":1,"quantity":5,"type":"ISSUE"}'
```

Notes:
- `app.jwt.secret` is set in `application.yaml` for development. Override via environment variable in production.
- If Liquibase has already run with different checksums, consider running against a fresh DB or addressing checksums.
