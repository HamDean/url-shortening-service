# URL Shortening Service

A RESTful URL shortening service built with Spring Boot that allows users to create, retrieve, update, and delete shortened URLs.

## Features

* Shorten long URLs into 5-character short codes
* Retrieve original URLs using short codes
* Update existing shortened URLs
* Delete shortened URLs
* Track access count for each shortened URL
* Automatic deduplication (returns existing short code for duplicate URLs)

## Tech Stack

* **Java 25**
* **Spring Boot 3.x**
* **Spring Data JPA**
* **Spring MVC**
* **Lombok**
* **MapStruct**
* **Flyway** (Database migrations)
* **MySQL/MariaDB** (Database)
* **Maven** (Build tool)

## Prerequisites

* JDK 25 or higher
* MySQL/MariaDB database
* Maven 3.6+

## Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd url-shortening-service
```

### 2. Configure Environment Variables

Copy `.env.example` to `.env` and configure your database credentials:

```properties
DB_URL=jdbc:mysql://localhost:3306/url_shortener
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

### 3. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## API Endpoints

### Shorten a URL

```http
POST /shorten
Content-Type: application/json

{
  "url": "https://example.com/very/long/url"
}
```

#### Response

```json
{
  "id": 1,
  "url": "https://example.com/very/long/url",
  "shortCode": "aBc12",
  "createdAt": "2026-06-16",
  "updatedAt": "2026-06-16",
  "accessCount": 0
}
```

---

### Retrieve Original URL

```http
GET /shorten/{shortCode}
```

#### Response

```json
{
  "id": 1,
  "url": "https://example.com/very/long/url",
  "shortCode": "aBc12",
  "createdAt": "2026-06-16",
  "updatedAt": "2026-06-16",
  "accessCount": 1
}
```

---

### Update URL

```http
PATCH /shorten/{shortCode}
Content-Type: application/json

{
  "url": "https://example.com/new/url"
}
```

#### Response

```json
{
  "id": 1,
  "url": "https://example.com/new/url",
  "shortCode": "aBc12",
  "createdAt": "2026-06-16",
  "updatedAt": "2026-06-16",
  "accessCount": 1
}
```

---

### Delete URL

```http
DELETE /shorten/{shortCode}
```

#### Response

```http
204 No Content
```

---

## Database Schema

The application uses Flyway for database migrations.

### urls Table

| Column       | Description                               |
| ------------ | ----------------------------------------- |
| id           | Primary Key                               |
| url          | Original URL                              |
| short_code   | Generated short code                      |
| created_at   | Creation timestamp                        |
| updated_at   | Last update timestamp                     |
| access_count | Number of times the URL has been accessed |

---

## Project Structure

```text
src/
├── main/
│   ├── java/com/hamdeen/urlshorteningservice/
│   │   ├── controllers/      # REST controllers
│   │   ├── dtos/             # Data Transfer Objects
│   │   ├── entities/         # JPA entities
│   │   ├── exceptions/       # Custom exceptions
│   │   ├── mappers/          # MapStruct mappers
│   │   ├── repositories/     # JPA repositories
│   │   └── services/         # Business logic
│   └── resources/
│       ├── db/migration/     # Flyway migrations
│       └── application.yaml  # Application configuration
└── test/                     # Test files
```

---

## License

This project is licensed under the MIT License.
