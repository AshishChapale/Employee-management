# Employee Management System

## Project Overview

The Employee Management System is a web-based application developed using Spring Boot, MySQL, HTML, CSS, and JavaScript. This project allows the admin to manage employee records by performing basic CRUD operations such as adding, viewing, updating, and deleting employee details.

This project is created as part of the InternPe Java Development Internship task.

## Features

- Add new employee
- View all employees
- Update employee details
- Delete employee records
- Form validation
- MySQL database integration
- Simple and responsive frontend
- REST API based backend

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate

### Frontend
- HTML
- CSS
- JavaScript

### Database
- MySQL

### IDE
- Eclipse IDE

## Employee Details Stored

- Employee ID
- Name
- Email
- Department
- Designation
- Salary
- Phone Number

## Project Structure

```text
employee-management-system
│
├── src/main/java/com/project
│   ├── controller
│   │   └── EmployeeController.java
│   ├── model
│   │   └── Employee.java
│   ├── repository
│   │   └── EmployeeRepository.java
│   ├── security
│   │   └── SecurityConfig.java
│   └── EmployeeManagementSystemApplication.java
│
├── src/main/resources
│   ├── static
│   │   ├── employee.html
│   │   └── style.css
│   └── application.properties
│
└── pom.xml
