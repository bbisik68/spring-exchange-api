# 💱 Spring Exchange Rate API

A lightweight Spring Boot REST API that fetches real-time currency exchange rates using the
[ExchangeRate API](https://www.exchangerate-api.com/).

This project demonstrates containerized backend development with clean environment-based configuration and Docker networking.

---

## 🚀 Tech Stack

* Java 21
* Spring Boot 4
* Spring Data JPA
* MySQL 8.4
* Docker
* Docker Compose

---

## 📌 Features

* Dynamic currency conversion
* External API integration
* Runtime environment-based secret injection
* Fully Dockerized (API + MySQL)
* Clean container networking
* Persistent MySQL volume

---

## 📡 Endpoint

```http
GET /api?from=USD&to=TRY
```

### Example

```bash
curl "http://localhost/api?from=USD&to=EUR"
```

Or open in browser:

```
http://localhost/api?from=USD&to=EUR
```

### Response

```
0.92
```

Returns only the numeric conversion rate as `Double`.

---

## 🔐 Environment Variables

The application requires the following environment variables:

| Variable            | Description                       |
| ------------------- | --------------------------------- |
| DB_USER             | MySQL username                    |
| DB_PASSWORD         | MySQL password                    |
| MYSQL_ROOT_PASSWORD | MySQL root password               |
| MYSQL_DATABASE      | Database name                     |
| ExchangeRate_API    | API key from exchangerate-api.com |

> Secrets are injected at runtime.
> No credentials or API keys are stored in this repository.

---

## 🐳 Running with Docker Compose

### PowerShell (single-line execution)

```powershell
$env:DB_USER="appuser"; `
$env:DB_PASSWORD="1234"; `
$env:MYSQL_ROOT_PASSWORD="root123"; `
$env:MYSQL_DATABASE="appdb"; `
$env:ExchangeRate_API="YOUR_API_KEY"; `
docker compose up -d --build
```

After startup, access:

```
http://localhost/api?from=USD&to=EUR
```

---

## 🗄 Database Configuration

Spring datasource:

```properties
jdbc:mysql://mysql:3306/${MYSQL_DATABASE}
```

* Uses Docker bridge network
* MySQL data persisted via Docker volume

---

## ⚠ Notes

* Swagger should be disabled in production.
* This project is intended for educational/demo purposes.
* Secrets are never committed.
* Runtime environment injection is required for execution.

---

## 📂 Project Structure

```
.
├── docker-compose.yml
├── Dockerfile
├── src/
│   └── main/java/...
├── build.gradle
└── README.md
```

---

## 🧠 Author

Built as a containerized Spring Boot backend example focused on clean configuration and deployment practices.
