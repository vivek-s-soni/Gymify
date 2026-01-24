# 🏋️ Gymify – Fitness Management System

Gymify is a **Java-based fitness management system** designed to manage gym users, admins, workouts, diet plans, and fitness tracking.  
The project focuses on **clean architecture**, **Data Structures**, and **DBMS integration** using **JDBC**.

This project is built as a **learning + real-world clone** to understand how backend systems work in fitness applications.

---

## 🚀 Features

### 👤 User Module
- User signup & login
- BMI calculation
- View workout plans
- View diet plans
- Track daily fitness activities
- Membership management

### 🛠 Admin Module
- Admin login
- Add / manage users
- Create and manage workout plans
- Create and manage diet plans
- Monitor user progress

### 🧠 Core Concepts Used
- Object-Oriented Programming (OOP)
- Data Structures (`HashSet`, Queues, Arrays)
- JDBC for database connectivity
- MySQL database integration

---

## 🧰 Tech Stack

- **Language:** Java  
- **Database:** MySQL  
- **Connectivity:** JDBC  
- **Data Structures:** HashSet, Queue (Array-based)  
- **IDE:** VS Code / IntelliJ  
- **Version Control:** Git & GitHub  

---

## 🗂 Project Structure

Gymify/
--│
--├── src/
--│ ├── main/
--│ │ ├── admin/
--│ │ ├── user/
--│ │ ├── database/
--│ │ └── utils/
--│
--├── db/
--│ └── gymify.sql
--│
--├── README.md
--└── .gitignore

---

## 🛢 Database Setup

1. Create a MySQL database:
   ```sql
   CREATE DATABASE gymify;
Import the SQL file from /db/gymify.sql

Update database credentials in your JDBC connection file:

java
Copy code
String url = "jdbc:mysql://localhost:3306/gymify";
String user = "root";
String password = "your_password";
