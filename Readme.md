# Student Management System

## 📌 Project Description
A simple Student Management System developed using Java, JDBC, and MySQL.

This project allows users to manage student records through a console-based application. It performs basic CRUD (Create, Read, Update, Delete) operations using JDBC connectivity.

## 🛠️ Technologies Used
- Java
- JDBC (Java Database Connectivity)
- MySQL
- IntelliJ IDEA

## ✨ Features
- Add Student Details
- View All Student Details
- Search Student Details
- Update Student Details
- Delete Student Details

## 📂 Project Structure
```text
Student-Management-System/
│
├── src/
│   └── Main.java
│
├── database/
│   └── student.sql
│
└── README.md
```

## ⚙️ Requirements
- Java JDK 17 or above
- MySQL Server
- MySQL JDBC Driver
- IntelliJ IDEA or any Java IDE

## 🚀 How to Run the Project

1. Clone this repository:
```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database.

4. Import and execute the SQL file from the `database` folder.

5. Add the MySQL JDBC Driver to the project.

6. Update your database connection details in the Java code.

7. Run `Main.java`.

## 🗄️ Database Configuration

Update your database connection:

```java
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/practice",
    "root",
    "YOUR_PASSWORD"
);
```

**Note:** Replace `YOUR_PASSWORD` with your local MySQL password. Never upload your actual database password to GitHub.

## 👨‍💻 Author
Vignesh

## 📄 License
This project is open-source and available for learning purposes.
