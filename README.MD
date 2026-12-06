# Property Rental & Lease Administration System

A full-stack property management application built with **Angular**, **Spring Boot**, and **MySQL** for administering properties, rental units, tenants, lease agreements, and maintenance requests.

---

## Tech Stack

- **Frontend:** Angular (Standalone Components, TypeScript, Signals, HttpClient), HTML5, CSS3
- **Backend:** Java 17, Spring Boot 3.4.3, Spring Web, Spring Data JPA, Hibernate
- **Database:** MySQL 8.4.9 (`property_rental_db`)
- **Build & Runtime Tools:** Maven 3.9.9, Node.js v26.13.1, Angular CLI

---

## Project Structure

```text
Rental and Lease Administration System/
├── Database/
│   ├── schema.sql                # MySQL tables and foreign key constraints
│   └── sample-data.sql           # Optional seed data
├── backend/                      # Spring Boot REST API (Port 8080)
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/property/backend/
│       │   ├── BackendApplication.java
│       │   ├── controller/       # REST endpoints (/api/*)
│       │   ├── entity/           # JPA entities
│       │   ├── exception/        # Global exception handling
│       │   ├── repository/       # Spring Data JPA repositories
│       │   └── service/          # Business logic
│       └── resources/
│           └── application.properties
├── frontend/                     # Angular Web Application (Port 4200)
│   ├── angular.json
│   ├── package.json
│   └── src/app/
│       ├── models/rental.models.ts
│       ├── services/rental-api.service.ts
│       ├── app.config.ts
│       ├── app.ts
│       ├── app.html
│       └── app.css
└── README.md
```

---

## Prerequisites

1. **Java Development Kit (JDK) 17**
2. **Apache Maven 3.9+**
3. **MySQL Server 8.0+** (running on `localhost:3306`)
4. **Node.js & npm** + **Angular CLI** (`npm install -g @angular/cli`)

---

## Setup & Running Commands

### 1. Initialize the MySQL Database

Log in to MySQL and execute `Database/schema.sql` to create `property_rental_db` and its 5 tables (`property`, `rental_unit`, `tenant`, `lease`, `maintenance_request`):

```sql
CREATE DATABASE IF NOT EXISTS property_rental_db;
USE property_rental_db;
SOURCE Database/schema.sql;
```

*(Ensure `backend/src/main/resources/application.properties` matches your local MySQL username and password.)*

---

### 2. Start the Spring Boot Backend (Terminal 1)

Open a terminal in VS Code, navigate to the `backend` directory, and start the server:

```powershell
cd "C:\Rental and Lease Administration System\backend"
mvn spring-boot:run
```

*(If `mvn` is not recognized in an existing VS Code terminal session, refresh the Windows `Path` first:)*

```powershell
$env:Path = [Environment]::GetEnvironmentVariable("Path","Machine") + ";" + [Environment]::GetEnvironmentVariable("Path","User")
mvn spring-boot:run
```

- **Backend URL:** `http://localhost:8080`
- **Health Check:** `http://localhost:8080/api/properties`

---

### 3. Start the Angular Frontend (Terminal 2)

Open a **second** terminal tab in VS Code (keep Terminal 1 running), navigate to `frontend`, and launch the dev server:

```powershell
cd "C:\Rental and Lease Administration System\frontend"
npm install
ng serve
```

- **Frontend URL:** `http://localhost:4200`

---

## REST API Endpoints

| Module | Base Endpoint | Supported Methods |
| :--- | :--- | :--- |
| **Properties** | `/api/properties` | `GET`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Rental Units** | `/api/units` | `GET`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Tenants** | `/api/tenants` | `GET`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Leases** | `/api/leases` | `GET`, `GET /expiring`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Maintenance** | `/api/maintenance-requests` | `GET`, `POST`, `PUT /{id}`, `DELETE /{id}` |