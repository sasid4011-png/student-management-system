
# Student Management System

A Java-based Student Management System using JDBC and MySQL.

## Project Description

This project helps users manage student records through a simple
menu-driven application.

## Technologies Used

- Java 17
- JDBC
- MySQL
- Maven
- GitHub

## Features

1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit Application

## Project Structure

student-management-system/
├── database/
│   └── schema.sql
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── sasi/
│                   └── sms/
│                       ├── DBConnection.java
│                       ├── Student.java
│                       ├── StudentDAO.java
│                       └── Main.java
├── pom.xml
└── README.md

## Database Configuration

This project requires a MySQL-compatible database.

1. Create a cloud database.
2. Execute the SQL commands in database/schema.sql.
3. Configure these environment variables:

MYSQL_URL
MYSQL_USER
MYSQL_PASSWORD

Never publish your database password in GitHub.

## Build and Run

Use Java 17 and Maven in a suitable Java environment.

Build:

mvn clean compile

Run:

mvn exec:java -Dexec.mainClass="com.sasi.sms.Main"

## Author

Sasi
