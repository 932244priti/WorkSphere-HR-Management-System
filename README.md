
# 🏢 WorkSphere – Complete HR Management System

<p align="center">
  <b>A Modern, Secure and Professional Human Resource Management System</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?logo=springboot" />
  <img src="https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql" />
  <img src="https://img.shields.io/badge/Thymeleaf-Template%20Engine-green" />
  <img src="https://img.shields.io/badge/Security-Spring%20Security-red" />
</p>

## 📌 Project Overview

WorkSphere is a web-based Human Resource Management System (HRMS) developed using Java and Spring Boot.

It helps organizations manage their HR activities through a centralized platform. The system provides employee management, department management, attendance tracking, leave management, payroll management, and role-based user access.

The application includes a professional dashboard with a light theme and sidebar navigation for easy access to different modules.

## 🎯 Objectives

- Simplify employee management processes.
- Maintain employee records digitally.
- Manage attendance and leave requests.
- Handle payroll information efficiently.
- Provide secure role-based access.
- Improve HR operations through a centralized system.

## ✨ Key Features

### 1. Employee Management
- Add new employees.
- Update employee information.
- View employee details.
- Delete employee records.
- Search and pagination functionality.

### 2. Department Management
- Create and manage departments.
- Update department information.
- View department records.

### 3. Attendance Management
- Record employee attendance.
- View attendance details.
- Manage attendance records.

### 4. Leave Management
- Submit leave requests.
- View leave records.
- Manage employee leave information.

### 5. Payroll Management
- Maintain employee salary records.
- Manage payroll information.
- View payroll details.

### 6. User Management & Security
- Secure login and authentication.
- Role-based authorization.
- ADMIN, HR and EMPLOYEE roles.
- Password encryption using BCrypt.
- Spring Security integration.

### 7. Employee Self-Service Portal
- Employee dashboard.
- View personal profile.
- Access employee-specific information.

### 8. Dashboard
- Professional light-themed interface.
- Sidebar navigation.
- Centralized HR management modules.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend Programming |
| Spring Boot 4.2.0 | Application Framework |
| Spring MVC | Web Application Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| Spring Security | Authentication & Authorization |
| MySQL 8.0 | Database |
| Thymeleaf | Frontend Template Engine |
| HTML5 | Page Structure |
| CSS3 | Styling |
| Maven | Dependency Management |
| Git & GitHub | Version Control |
| IntelliJ IDEA | Development Environment |

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
WorkSphere
    |
    |-- Controller Layer
    |      |-- EmployeeController
    |      |-- DepartmentController
    |      |-- AttendanceController
    |      |-- LeaveRequestController
    |      |-- PayrollController
    |      |-- UserController
    |
    |-- Service Layer
    |      |-- EmployeeService
    |      |-- DepartmentService
    |      |-- AttendanceService
    |      |-- LeaveRequestService
    |      |-- PayrollService
    |      |-- UserService
    |
    |-- Repository Layer
    |      |-- EmployeeRepository
    |      |-- DepartmentRepository
    |      |-- AttendanceRepository
    |      |-- LeaveRequestRepository
    |      |-- PayrollRepository
    |      |-- UserRepository
    |
    |-- Entity Layer
    |      |-- Employee
    |      |-- Department
    |      |-- Attendance
    |      |-- LeaveRequest
    |      |-- Payroll
    |      |-- User
    |
    |-- Database
           |-- MySQL
```

## 🔐 User Roles

| Role | Access |
|---|---|
| ADMIN | Administrative and user management |
| HR | Employee and HR operations |
| EMPLOYEE | Personal dashboard and profile |

## ⚙️ Installation & Setup

### Prerequisites

Make sure you have installed:

- Java JDK 21
- MySQL 8.0
- IntelliJ IDEA
- Git

### Step 1: Clone Repository

```bash
git clone https://github.com/932244priti/WorkSphere-HR-Management-System.git
```

### Step 2: Open Project

Open the cloned project in IntelliJ IDEA.

### Step 3: Create MySQL Database

```sql
CREATE DATABASE employee_management;
```

### Step 4: Configure Database

Open:

`src/main/resources/application.properties`

Configure your local database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:change_me}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the environment variable values with your local MySQL configuration. Never commit actual passwords to GitHub.

### Step 5: Run Application

Using IntelliJ IDEA, run:

`EmployeeManagementSystemApplication.java`

Or use the terminal:

```bash
.\mvnw.cmd spring-boot:run
```

### Step 6: Open Application

```text
http://localhost:8088
```

## 📂 Project Structure

```text
EmployeeManagementSystem/
│
├── src/main/java/
│   └── com/employee/employeemanagementsystem/
│       ├── Controller/
│       ├── config/
│       ├── entity/
│       ├── repository/
│       └── service/
│
├── src/main/resources/
│   ├── templates/
│   └── application.properties
│
├── src/test/
├── pom.xml
├── mvnw
└── README.md
```

## 🔒 Security

- Spring Security-based authentication.
- Role-based access control.
- BCrypt password hashing.
- Protected employee and administration routes.

## 🚀 Future Enhancements

- Email notifications.
- Employee document management.
- Advanced HR analytics and reports.
- Attendance reports and export functionality.
- Enhanced payroll calculations.
- Cloud deployment.

## 👩‍💻 Developer

**Priti Bhagwan Gawai**

MCA Student | Java Full Stack Developer

GitHub: [932244priti](https://github.com/932244priti)

## ⭐ Support

If you find this project useful, consider giving it a star ⭐ on GitHub.

---

<p align="center">
  <b>WorkSphere – Simplifying HR Management Through Technology.</b>
</p>
