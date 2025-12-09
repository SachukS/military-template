# Stage-1 Submission Guide

## 1. Prerequisites

Переконайтеся, що встановлено:
- **Java 17+** (`java -version`)
- **Maven 3.8+** (`mvn -version`)
- **PostgreSQL** (або Docker для контейнера)

## 2. Database Setup

### Option A: Local PostgreSQL
```bash
# На вашій локальній машині (PowerShell або Command Prompt)
psql -U postgres
```

Створіть БД:
```sql
CREATE DATABASE military_db;
\c military_db
```

### Option B: Docker
```bash
docker run --name postgres-warehouse \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=military_db \
  -p 5432:5432 \
  -d postgres:15
```

## 3. Configure Application

Відкрийте `src/main/resources/application.yaml` і встановіть параметри БД:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/military_db
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: false
  application:
    name: military-template
```

## 4. Build & Run

```bash
# Перейти в корінь репозиторію
cd c:\Users\Артем\Documents\GitHub\military-template

# Build
mvn clean package -DskipTests

# Run
mvn spring-boot:run
```

Додаток стартує на порту **8080**.

## 5. Test API через Swagger UI

1. Відкрийте у браузері: **http://localhost:8080/swagger-ui.html**
2. Розгорніть **Items** endpoint
3. Протестуйте CRUD:

### POST /api/items (Create)
```json
{
  "sku": "ITEM-001",
  "name": "Ammunition Box",
  "quantity": 100,
  "location": "Warehouse A"
}
```

### GET /api/items (List all)
Без параметрів — повернеться список всіх предметів.

### GET /api/items/{id} (Get by ID)
Замість `{id}` встановіть ID з POST запиту.

### PUT /api/items/{id} (Update)
```json
{
  "name": "Ammunition Box Updated",
  "quantity": 150,
  "location": "Warehouse B"
}
```

### DELETE /api/items/{id} (Delete)
Видаляє предмет по ID.

## 6. Test Business Rules (Exceptions)

### SKU Uniqueness
```bash
# POST з однаковим SKU — має повернутися 400 Bad Request
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{
    "sku": "ITEM-001",
    "name": "Another Item",
    "quantity": 50
  }'
```

### Negative Quantity
```bash
# PUT з від'ємною кількістю — має повернутися 400 Bad Request
curl -X PUT http://localhost:8080/api/items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Item",
    "quantity": -10
  }'
```

### Not Found
```bash
# GET неіснуючого ID — має повернутися 404 Not Found
curl http://localhost:8080/api/items/999
```

## 7. Validation Errors

Спробуйте POST без обов'язкових полів:
```json
{
  "sku": "",
  "name": "",
  "quantity": -5
}
```

Отримаєте 400 з деталями помилок в ProblemDetail форматі.

## 8. Push до GitHub

```bash
# На вашій локальній машині
git remote add origin https://github.com/YOUR-USERNAME/military-warehouse-template.git
git push -u origin stage-1
```

(Замініть `YOUR-USERNAME` на свій GitHub username.)

## 9. Submission Checklist

- [ ] Код скомпільований без помилок (`mvn clean package`)
- [ ] Додаток запускається (`mvn spring-boot:run`)
- [ ] Swagger UI доступний на http://localhost:8080/swagger-ui.html
- [ ] Всі 5 CRUD endpoints роблять:
  - [ ] POST /api/items (201 Created)
  - [ ] GET /api/items (200 OK)
  - [ ] GET /api/items/{id} (200 OK або 404)
  - [ ] PUT /api/items/{id} (200 OK)
  - [ ] DELETE /api/items/{id} (204 No Content)
- [ ] Валідація працює (400 Bad Request на невалідні дані)
- [ ] Exception handling працює (404, 400 з ProblemDetail)
- [ ] Гілка `stage-1` push на GitHub
- [ ] Code ready for review

## 10. What to Show in Class

1. **Запустити додаток** — демонструвати старт без помилок
2. **Открить Swagger UI** — показати документацію API
3. **Виконати CRUD операції** через Swagger UI
4. **Показати обробку помилок** — спробувати невалідні запити
5. **Пояснити архітектуру** — Entity → Repository → Service → Controller
6. **Code Review** — пояснити валідацію, exception handling, OpenAPI annotations

---

**Успіхів з здачею! 🚀**
