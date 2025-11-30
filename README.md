
# File Sharing Backend (Spring Boot)

A simple one-time file sharing backend built with **Spring Boot**, supporting secure upload, retrieval, TTL-based auto deletion, and unique access codes.

---

## 🚀 Features
- Upload files with auto-generated unique access codes  
- Download files using the code  
- Automatic deletion using Quartz Scheduler  
- PostgreSQL database support  
- CORS enabled for frontend integration  
- Configurable TTL  
- Clean service-layer architecture  

---

## 📂 Project Structure
```
src/main/java/com/backend/filesharing
│── configuration      # Quartz scheduler config
│── controller         # REST API endpoints
│── model              # Entity classes
│── payload            # DTOs
│── repository         # Spring Data JPA repository
│── scheduler          # Auto-delete scheduler job
│── service            # Business logic interfaces
│── service/implementation  # Service implementations
```

---

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot**
  - Spring Web
  - Spring JPA
  - Multipart support
- **PostgreSQL**
- **Quartz Scheduler**
- **Maven**

---

## ⚙️ Environment Configuration

The project uses a `.env` file for external variables.  
Example:

```
SPRING_DATASOURCE_URL=jdbc:postgresql://YOUR_DB
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=1234
FRONTEND_URL=https://your-frontend-url.netlify.app
FILE_TTL_MINUTES=15
```

Make sure to enable dotenv support using:

```
spring.config.import=optional:file:.env[.properties]
```

---

## 📌 API Endpoints

### 1️⃣ Upload File  
**POST** `/upload-file`

| Parameter | Type | Description |
|----------|------|-------------|
| file | MultipartFile | The file to be uploaded |

**Response**
```json
{
  "code": "A1B2C3",
  "expiry": "2025-01-01T12:00:00"
}
```

---

### 2️⃣ Download File  
**GET** `/download-file/{code}`

Returns the file as a byte stream.

---

## 🗑️ Auto Deletion (Quartz Scheduler)

The `DeleteExpiredFiles` job runs every X minutes based on configuration:

```
file.ttl.minutes=15
```

Expired files are automatically removed from the database.

---

## 🧱 Build & Run

### Maven Build
```
mvn clean package
```

### Run App
```
java -jar target/file-sharing-0.0.1-SNAPSHOT.jar
```

---

## 🧪 Testing
You can test API using:
- Postman
- Thunder Client
- cURL

---

## 🛡️ CORS Setup
CORS is configured using:

```java
@CrossOrigin(origins = "${frontend.url}")
```

Set frontend URL in `.env`.

---

## 📄 License
This project is free to use and modify.

---

## 🙌 Author
Generated README based on your project structure.
