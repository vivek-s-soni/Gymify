🏋️ Gymify – Fitness Management System

Gymify is a Java-based fitness management system designed to manage gym users, admins, workouts, diet plans, and fitness tracking.
The project focuses on clean architecture, Data Structures, and DBMS integration using JDBC.

This project is built as a learning + real-world clone to understand how backend systems work in fitness applications.


FEATURES

User Module
- User signup & login
- BMI calculation
- View workout plans
- View diet plans
- Track daily fitness activities
- Membership management

Admin Module
- Admin login
- Add / manage users
- Create and manage workout plans
- Create and manage diet plans
- Monitor user progress

Core Concepts Used
- Object-Oriented Programming (OOP)
- Data Structures (HashSet, Queue, Arrays)
- JDBC for database connectivity
- MySQL database integration


TECH STACK
- Language: Java
- Database: MySQL
- Connectivity: JDBC
- Data Structures: HashSet, Queue (Array-based)
- IDE: VS Code / IntelliJ
- Version Control: Git & GitHub


PROJECT STRUCTURE

Gymify/

├── src/

│   └── main/

│       ├── admin/

│       ├── user/

│       ├── database/

│       └── utils/

├── db/

│   └── gymify.sql

├── README.txt

└── .gitignore


DATABASE SETUP

1. Create database:
CREATE DATABASE gymify;

2. Import SQL file from /db/gymify.sql

3. Update JDBC credentials:
String url = "jdbc:mysql://localhost:3306/gymify";
String user = "root";
String password = "";


AUTHOR
Vivek Soni
Aspiring Software Developer | Java | DBMS | DSA
