# Enterprise Resource Allocation & Skill Management System (ERASM)

A secure and scalable backend application developed using **Spring Boot** for managing employees, skills, projects, resource requests, allocations, audit logs, and reports within an enterprise environment.

The application streamlines resource allocation by matching employees based on their skills and availability while providing secure authentication, role-based authorization, workflow management, reporting, and audit logging.

---

# Project Overview

Enterprise Resource Allocation & Skill Management System (ERASM) is designed to simplify enterprise resource planning by maintaining a centralized repository of employees, projects, technical skills, certifications, and project allocations.

The system automates the complete resource request lifecycle from request creation to project allocation while ensuring secure access through JWT-based authentication and role-based authorization.

---

# Key Features

## Authentication & User Management

- User Registration
- Secure Login
- JWT Authentication
- Refresh Token
- Logout
- Change Password
- Update User
- Delete User

---

## Role Management

- Role-Based Access Control (RBAC)
- Automatic Role Initialization
- Predefined Roles:
  - ADMIN
  - RESOURCE_MANAGER
  - DELIVERY_MANAGER
  - EMPLOYEE
  - AUDITOR

---

## Skill Management

- Create Skill
- Update Skill
- Delete Skill
- View Skills
- Employee Skill Mapping

---

## Employee Management

- Employee CRUD Operations
- Skill Mapping
- Certification Mapping
- Employee Utilization
- Skill-Based Employee Matching

---

## Certification Management

- Add Certification
- Update Certification
- Delete Certification
- View Certifications

---

## Project Management

- Create Project
- Update Project
- Delete Project
- Close Project
- Technology Stack Management

---

## Resource Request Workflow

Supports complete request lifecycle:

```
DRAFT
   ↓
SUBMITTED
   ↓
REVIEW
   ↓
APPROVED
   ↓
ALLOCATED
   ↓
COMPLETED
   ↓
CLOSED
```

Workflow operations include:

- Create Request
- Submit Request
- Review Request
- Approve Request
- Reject Request
- Close Request

---

## Allocation Management

- Allocate Employee
- Update Allocation
- Release Employee
- Reallocate Employee

Business validations include:

- Employee allocation cannot exceed 100%
- Released allocations are excluded from utilization calculation

---

## Audit Logging

Tracks important system activities including:

- User Login
- User Logout
- Resource Allocation
- Resource Release
- Project Operations
- User Operations

---

## Reports

The application provides the following reports:

- Skill Report
- Employee Utilization Report
- Project Allocation Report

---

# Technology Stack

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

## Database

- MySQL

## Authentication

- JWT (JSON Web Token)
- BCrypt Password Encoder

## Testing

- JUnit 5
- Mockito

## Build Tool

- Maven

## Version Control

- Git
- GitHub

## API Testing

- Postman

---

# Project Architecture

The application follows a layered architecture.

```
Client

↓

Controller Layer

↓

Service Layer

↓

Repository Layer

↓

MySQL Database
```

---

# Database Tables

- Users
- Roles
- Employees
- Skills
- Employee_Skills
- Certifications
- Projects
- Resource_Requests
- Allocations
- Audit_Logs
- Refresh_Tokens

---

# Security Features

- JWT Authentication
- Role-Based Authorization
- BCrypt Password Encryption
- Spring Security
- Method-Level Security using @PreAuthorize

---

# REST APIs

The project exposes RESTful APIs for:

- Authentication
- User Management
- Role Management
- Skill Management
- Employee Management
- Certification Management
- Project Management
- Resource Request Management
- Allocation Management
- Audit Logs
- Reports

---

# Testing

The application includes unit tests implemented using **JUnit 5** and **Mockito**.

Tested modules include:

- User Service
- Employee Service
- Skill Service
- Certification Service
- Project Service
- Resource Request Service
- Allocation Service
- Audit Log Service
- Report Service

---

# Git Branching Strategy

The repository follows the following branching strategy:

```
main
develop
feature/*
release/*
hotfix/*
```

---

# Project Structure

```
src
├── main
│   ├── java
│   │   └── com.erasm
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       └── service
│   └── resources
│
└── test
    └── java
        └── com.erasm
```

---

# Getting Started

## Prerequisites

- Java 21
- Maven
- MySQL
- Git
- Eclipse / IntelliJ IDEA
- Postman

---

## Clone Repository

```bash
git clone https://github.com/priyanshukrgupta/Enterprise-Resource-Allocation-Skill-Management-System.git
```

---

## Configure Database

Update the following properties in:

```
src/main/resources/application.properties
```

```
spring.datasource.url=YOUR_DATABASE_URL
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the **ErasmApplication.java** class from your IDE.

---

# API Testing

Import the exported Postman Collection into Postman and test the available REST APIs.

---

# Future Improvements

Possible enhancements include:

- Frontend Application (React/Angular)
- Docker Containerization
- CI/CD Pipeline
- Email Notifications
- Dashboard & Analytics
- Cloud Deployment (AWS/Azure)

---

# Author

**Priyanshu Kumar Gupta**

---

# License

This project was developed for academic and learning purposes.
