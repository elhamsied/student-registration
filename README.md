# Student Registration System

**A complete Java Servlet web application** that allows users to register students and view all registered students in a table.

**Project completed on December 29, 2025**

## Features
- Registration form (Name, Email, Year)
- Data validation and insertion into MySQL database
- View all students in a clean HTML table
- Redirect after successful registration

## Requirements Fully Met
- POST `/register` → Validate and insert record
- GET `/show_all` → Display all students in table
- MySQL table `students` with:
  - `id` (INT, Primary Key, Auto Increment)
  - `name` (VARCHAR(100), Not Null)
  - `email` (VARCHAR(100), Not Null, Unique)
  - `year` (INT, Not Null)

## Technologies Used
- Java 11+
- Java Servlets
- JDBC + MySQL
- Apache Tomcat 9
- Maven
- HTML/CSS

## How to Run
1. Create MySQL database `student_db`
2. Run:
   ```sql
   CREATE TABLE students (
     id INT AUTO_INCREMENT PRIMARY KEY,
     name VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL UNIQUE,
     year INT NOT NULL
   );
