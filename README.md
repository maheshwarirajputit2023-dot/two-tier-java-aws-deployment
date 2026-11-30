
# Two-Tier Java Web Application with AWS Deployment

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Database](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![AWS](https://img.shields.io/badge/AWS-EC2%20%7C%20VPC%20%7C%20IAM-yellow.svg)](https://aws.amazon.com/)
[![Swagger](https://img.shields.io/badge/OpenAPI-Swagger%20UI-green.svg)](https://swagger.io/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED.svg)](https://www.docker.com/)

A production-grade **Two-Tier Architecture Backend Web Application** engineered with **Java 17, Spring Boot 3, and Spring Data JPA**, backed by a **MySQL Database Layer**, and automated for deployment on an **AWS EC2 Linux** instance within a custom **Virtual Private Cloud (VPC)**.

---

## 🏛️ System Architecture

```text
       +-------------------------------------------------------------+
       |                         AWS Cloud                           |
       |  +-------------------------------------------------------+  |
       |  |                      Custom VPC                       |  |
       |  |  +-----------------------+  +----------------------+  |  |
       |  |  |     Public Subnet     |  |    Private Subnet    |  |  |
       |  |  |   [AWS EC2 Instance]  |  |      [MySQL DB]      |  |  |
User ->|  |  |  Spring Boot REST API |  |   Relational Layer   |  |  |
       |  |  |      (Port 8080)      |->|     (Port 3306)      |  |  |
       |  |  |   Systemd / Docker    |  |     HikariCP Pool    |  |  |
       |  |  +-----------------------+  +----------------------+  |  |
       |  +-------------------------------------------------------+  |
       +-------------------------------------------------------------+
```

### Key Architectural Highlights:
1. **Tier 1 (Application Layer)**: Java Spring Boot RESTful API handling request validation, DTO transformation, business logic, and transaction management (`@Transactional`).
2. **Tier 2 (Database Layer)**: Relational MySQL database with Hibernate ORM, indexed queries, connection pooling via HikariCP, and automated schema migration.
3. **Cloud Infrastructure**: Hosted on an AWS EC2 instance running Ubuntu Linux with custom security groups allowing inbound HTTP traffic on port `8080` and restricted MySQL access on port `3306`.

---

## ✨ Features
- **RESTful Endpoints**: Full CRUD operations for product catalog management with pagination and sorting.
- **Data Validation**: Strict payload validation using `jakarta.validation` (`@NotBlank`, `@DecimalMin`, `@Size`).
- **Global Exception Handling**: Centralized error interceptor (`@RestControllerAdvice`) returning standardized JSON error payloads.
- **Interactive API Documentation**: Swagger UI / OpenAPI 3 integration accessible right from the browser.
- **Cloud Health Check**: Dedicated `/api/v1/health` endpoint tailored for AWS Application Load Balancers (ALB) and EC2 health probes.
- **Containerization**: Multi-stage `Dockerfile` and `docker-compose.yml` for reproducible environments.
- **Daemon Service**: Systemd service unit (`twotier-app.service`) ensuring auto-restart and background execution on Linux servers.

---

## 📡 REST API Reference

| HTTP Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/health` | Health check endpoint for AWS monitoring | `200 OK` |
| `POST` | `/api/v1/products` | Create a new product record | `201 Created` |
| `GET` | `/api/v1/products` | Retrieve all products (supports pagination & sorting) | `200 OK` |
| `GET` | `/api/v1/products/{id}` | Retrieve single product by Database ID | `200 OK` |
| `GET` | `/api/v1/products/sku/{sku}` | Retrieve product by unique SKU code | `200 OK` |
| `GET` | `/api/v1/products/category/{cat}` | Filter products by category | `200 OK` |
| `GET` | `/api/v1/products/search?keyword=` | Full-text search on product name & description | `200 OK` |
| `PUT` | `/api/v1/products/{id}` | Update existing product details | `200 OK` |
| `DELETE` | `/api/v1/products/{id}` | Delete product by ID | `200 OK` |

---

## 🚀 Getting Started

### Prerequisites
- **JDK 17** or higher
- **Maven 3.8+**
- **MySQL 8.0+** (or Docker)

### 1. Run with Docker Compose (Fastest)
Run the entire Two-Tier stack (Spring Boot + MySQL) with a single command:
```bash
docker compose up -d --build
```
- Access API: `http://localhost:8080/api/v1/products`
- Access Swagger Documentation: `http://localhost:8080/swagger-ui.html`

### 2. Run Locally with Maven
1. Create database:
   ```sql
   CREATE DATABASE twotierdb;
   ```
2. Verify credentials in `src/main/resources/application.properties`.
3. Build and launch:
   ```bash
   mvn clean package -DskipTests
   mvn spring-boot:run
   ```

---

## ☁️ Deployment Guide for AWS EC2

### Step 1: Provision EC2 Instance
- **AMI**: Ubuntu Server 22.04 LTS (or Amazon Linux 2023)
- **Instance Type**: `t2.micro` (AWS Free Tier eligible)
- **Security Group Inbound Rules**:
  - `SSH (22)`: Your IP
  - `Custom TCP (8080)`: Anywhere (`0.0.0.0/0`)

### Step 2: Deploy Application
SSH into your EC2 instance and execute the automated setup script:
```bash
# Clone the repository
git clone https://github.com/maheshwarirajputit2023-dot/two-tier-java-aws-deployment.git
cd two-tier-java-aws-deployment

# Make deployment script executable and run
chmod +x aws/deploy-ec2.sh
./aws/deploy-ec2.sh
```

### Step 3: Monitor Service
```bash
# Check service status
sudo systemctl status twotier-app

# View live application logs
journalctl -u twotier-app -f
```

---

## 📂 Project Structure

```text
two-tier-java-aws-deployment/
├── aws/
│   ├── deploy-ec2.sh               # AWS EC2 Automated Provisioning Script
│   └── twotier-app.service         # Systemd Unit File for Background Execution
├── src/
│   ├── main/
│   │   ├── java/com/maheshwari/twotier/
│   │   │   ├── config/             # OpenAPI / Swagger Configuration
│   │   │   ├── controller/         # REST Controllers & Health Check
│   │   │   ├── dto/                # Request, Response & Error DTOs
│   │   │   ├── entity/             # JPA Entities
│   │   │   ├── exception/          # Custom Exceptions & Global Handler
│   │   │   ├── repository/         # Spring Data JPA Repositories
│   │   │   ├── service/            # Business Logic & Service Implementation
│   │   │   └── TwoTierAwsApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql            # Initial Seed Data
│   └── test/                       # Unit & Integration Tests
├── Dockerfile                      # Multi-stage Docker Containerfile
├── docker-compose.yml              # Local Two-Tier Orchestration
├── pom.xml                         # Maven Dependencies
└── README.md
```

---

## 👤 Author
- **Maheshwari Rajput**
- **GitHub**: [@maheshwarirajputit2023-dot](https://github.com/maheshwarirajputit2023-dot)
- **LinkedIn**: [Maheshwari Rajput](https://www.linkedin.com/in/maheshwari-rajput-500446378)
=======
# two-tier-java-aws-deployment
Two-Tier Java Web Application with Spring Boot, MySQL, and AWS EC2 Deployment
