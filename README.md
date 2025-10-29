# 🏦 Bank Account Management REST API

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-25-orange.svg)
![JAX-RS](https://img.shields.io/badge/JAX--RS-3.1.1-blue.svg)
![H2 Database](https://img.shields.io/badge/H2-Database-lightgrey.svg)
![License](https://img.shields.io/badge/license-MIT-blue.svg)

A RESTful web service built with **Spring Boot** and **JAX-RS (Jersey)** for managing bank accounts. This application provides a complete CRUD API that supports both **JSON** and **XML** response formats.

</div>

---

## ✨ Features

- 🔄 **Full CRUD Operations** - Create, Read, Update, and Delete bank accounts
- 📊 **Dual Format Support** - JSON and XML response formats
- 💾 **In-Memory Database** - H2 database for rapid development and testing
- 🏗️ **RESTful Architecture** - Clean and standardized REST API design
- 🎯 **Account Types** - Support for Current Accounts (COURANT) and Savings Accounts (EPARGNE)
- 🚀 **Spring Boot Integration** - Leverages Spring Boot's auto-configuration and dependency injection

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 3.5.7 | Application framework |
| **Jersey (JAX-RS)** | 3.1.1 | RESTful web services |
| **H2 Database** | Latest | In-memory database |
| **Spring Data JPA** | Latest | Data persistence |
| **Lombok** | Latest | Boilerplate code reduction |
| **JAXB** | 4.0.0 | XML binding |

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- ☕ **Java 25** (or compatible version)
- 📦 **Maven 3.6+** (or use the included Maven Wrapper)

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd jaxrs
```

### 2. Build the Project

Using Maven Wrapper:

```bash
# Windows
mvnw.cmd clean install

# Linux/Mac
./mvnw clean install
```

### 3. Run the Application

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

The application will start on **`http://localhost:8082`**

### 4. Access H2 Console

Once the application is running, you can access the H2 Database Console at:

**URL:** `http://localhost:8082/h2-console`

**Connection Details:**
- **JDBC URL:** `jdbc:h2:mem:banque`
- **Username:** `sa` (or your configured username)
- **Password:** (leave empty or your configured password)

---

## 📡 API Endpoints

### Base URL
```
http://localhost:8082/banque
```

### Available Endpoints

| Method | Endpoint | Description | Content-Type |
|--------|----------|-------------|--------------|
| `GET` | `/comptes` | Get all accounts | `application/json` or `application/xml` |
| `GET` | `/comptes/{id}` | Get account by ID | `application/json` or `application/xml` |
| `POST` | `/comptes` | Create a new account | `application/json` or `application/xml` |
| `PUT` | `/comptes/{id}` | Update an existing account | `application/json` or `application/xml` |
| `DELETE` | `/comptes/{id}` | Delete an account | `application/json` or `application/xml` |

---

## 📖 API Usage Examples

### Get All Accounts (JSON)

```bash
curl -X GET http://localhost:8082/banque/comptes \
  -H "Accept: application/json"
```

### Get All Accounts (XML)

```bash
curl -X GET http://localhost:8082/banque/comptes \
  -H "Accept: application/xml"
```

### Get Account by ID

```bash
curl -X GET http://localhost:8082/banque/comptes/1 \
  -H "Accept: application/json"
```

### Create a New Account

```bash
curl -X POST http://localhost:8082/banque/comptes \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "solde": 5000.0,
    "dateCreation": "2025-10-29",
    "type": "COURANT"
  }'
```

### Update an Account

```bash
curl -X PUT http://localhost:8082/banque/comptes/1 \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "solde": 7500.0,
    "dateCreation": "2025-10-29",
    "type": "EPARGNE"
  }'
```

### Delete an Account

```bash
curl -X DELETE http://localhost:8082/banque/comptes/1
```

---

## 📊 Database Schema

### Compte Entity

| Field | Type | Description |
|-------|------|-------------|
| `id` | `Long` | Primary key (auto-generated) |
| `solde` | `Double` | Account balance |
| `dateCreation` | `Date` | Account creation date |
| `type` | `TypeCompte` | Account type (COURANT or EPARGNE) |

### Account Types

- **COURANT** - Current Account
- **EPARGNE** - Savings Account

---

## 📸 Screenshots

### H2 Database Console

The H2 Console provides direct access to the in-memory database, allowing you to view and query account data directly.

![H2 Console Screenshot](H2_Console_Capture.PNG)

As shown in the screenshot, you can execute SQL queries against the `COMPTE` table to view account information including:
- Account ID
- Balance (Solde)
- Creation Date
- Account Type

### Postman API Testing

Example of retrieving all accounts using Postman with XML format response.

![Postman GET Request Screenshot](Postman_Get_Capture.PNG)

This screenshot demonstrates:
- **Endpoint:** `GET http://localhost:8082/banque/comptes`
- **Accept Header:** `application/xml`
- **Response:** XML format with account details including ID, balance, creation date, and type

---

## 🏗️ Project Structure

```
jaxrs/
├── src/
│   ├── main/
│   │   ├── java/ma/ws/jaxrs/
│   │   │   ├── config/
│   │   │   │   └── MyConfig.java          # Jersey configuration
│   │   │   ├── controllers/
│   │   │   │   └── CompteRestJaxRSAPI.java # REST endpoints
│   │   │   ├── entities/
│   │   │   │   ├── Compte.java            # Account entity
│   │   │   │   └── TypeCompte.java        # Account type enum
│   │   │   ├── repositories/
│   │   │   │   └── CompteRepository.java  # JPA repository
│   │   │   └── JaxrsApplication.java      # Main application class
│   │   └── resources/
│   │       └── application.properties     # Configuration
│   └── test/
├── pom.xml                                # Maven dependencies
├── mvnw                                   # Maven wrapper
└── README.md                              # This file
```

---

## ⚙️ Configuration

### Application Properties

The application is configured in `src/main/resources/application.properties`:

```properties
spring.application.name=jaxrs
spring.datasource.url=jdbc:h2:mem:banque
server.port=8082
```

### Initial Data

On application startup, three sample accounts are automatically created with random balances:
- 1 EPARGNE account
- 1 COURANT account
- 1 EPARGNE account

---

## 🧪 Testing

To run the tests:

```bash
mvnw test
```

Or using Maven directly:

```bash
mvn test
```

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

---

## 📄 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

**Kazaz Mohammed - JAX-RS Project**

---

<div align="center">

**Made with ❤️ using Spring Boot and JAX-RS**

⭐ Star this repo if you find it helpful!

</div>

