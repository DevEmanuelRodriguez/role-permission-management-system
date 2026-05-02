# 🔐 Role & Permission Management System

Java-based desktop application that implements user authentication and role-based access control (RBAC).

The system allows managing users, roles, and permissions, simulating real-world security mechanisms used in enterprise applications.

---

## ✨ Features

* User authentication (login system)
* Role-based access control
* User management
* Permission assignment
* Credential validation
* Desktop graphical interface

---

## 🔐 Authentication & Authorization

* Users must log in to access the system
* Credentials are validated against stored data
* Each user is assigned a role
* System behavior changes depending on user permissions
* Invalid login attempts trigger error messages

---

## 🧱 Tech Stack

* Java 8+
* Swing (GUI)
* MySQL 
* JPA 

---

## 🏗️ Architecture

The application follows a layered architecture:

* `igu/` → User interface (Swing)
* `logica/` → Business logic (authentication & authorization)
* `persistencia/` → Data access layer

This structure improves maintainability and separation of concerns.

---

## ⚙️ Installation

### 1. Clone the repository

```bash
git clone https://github.com/DevEmanuelRodriguez/role-permission-management-system.git
```

### 2. Configure database

Update database credentials in configuration files if needed.

### 3. Run the application

Open the project in IntelliJ or NetBeans and execute the main class.

---

## 📌 Notes

This project demonstrates key backend-related concepts such as authentication and authorization, adapted to a desktop environment.

---

## 👨‍💻 Author

Emanuel Rodriguez
GitHub: https://github.com/DevEmanuelRodriguez
