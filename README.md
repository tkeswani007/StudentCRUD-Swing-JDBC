# Student Management System (Java Swing + JDBC + MySQL)

A desktop CRUD (Create, Read, Update, Delete) application built in Java using **Java Swing**, **JDBC**, and **MySQL**. The application combines a console-based menu launcher (`Main.java`) with dedicated, modular Swing GUI windows for managing student records stored in a MySQL database.

This project demonstrates clean package organization, GUI event handling without heavy external frameworks, and direct database connectivity via JDBC.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Architecture](#project-architecture)
- [Folder Structure](#folder-structure)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Database Configuration](#database-configuration)
- [Compile and Run](#compile-and-run)
- [Troubleshooting](#troubleshooting)
- [License](#license)

---

## Features

- **Insert Student (`Insert.java`):** Opens a Swing form to add a new student record with `ID`, `Name`, `Course`, and `City` into the MySQL database.
- **Retrieve Student (`Retrieve.java`):** Allows searching for a student record by `ID` and displaying the corresponding details directly in the GUI.
- **Update Student (`Update.java`):** Supports both full and partial updates for a student's `Name`, `Course`, or `City`. Leaving any field blank preserves its existing value in the database.
- **Delete Student (`Delete.java`):** Removes a student record from the database by `ID` with built-in empty-input validation to prevent accidental blank submissions.
- **Continuous Console Menu (`Main.java`):** Uses a `do-while` loop and `switch` statement so you can launch multiple CRUD operations in a single session until selecting `5. Exit`.
- **Non-blocking Window Lifecycle:** Each Swing window uses `DISPOSE_ON_CLOSE` instead of `EXIT_ON_CLOSE`, ensuring that closing a form returns control to the console menu instead of terminating the entire application.
- **String-based ID Handling:** Student IDs are handled as `String` values throughout the application.

---

## Tech Stack

- **Language:** Java (JDK)
- **GUI Framework:** Java Swing (`JFrame`, `JLabel`, `JTextField`, `JButton`, `JOptionPane`)
- **Database Connectivity:** JDBC (MySQL Connector/J)
- **Database:** MySQL

---

## Project Architecture

The project is split into a root launcher class and a dedicated package (`Java_Working_Files`) containing the individual CRUD modules:

| Component | Role |
| :--- | :--- |
| `Main.java` | Entry point. Displays the console menu inside a `do-while` loop and calls the static methods of each CRUD class. |
| `Java_Working_Files.Insert` | Launches the Insert Swing window and executes `INSERT` queries. |
| `Java_Working_Files.Retrieve` | Launches the Retrieve Swing window and executes `SELECT` queries. |
| `Java_Working_Files.Update` | Launches the Update Swing window and executes `UPDATE` queries. |
| `Java_Working_Files.Delete` | Launches the Delete Swing window and executes `DELETE` queries. |

---

## Folder Structure

```text
StudentCRUD/
├── Main.java
└── Screenshots (Output)
└── Java_Working_Files/
    ├── Insert.java
    ├── Retrieve.java
    ├── Update.java
    ├── Delete.java
    └── mysql-connector-j-26.10.0.jar
```

---

## Prerequisites

Before compiling and running the application, make sure you have the following installed and configured:

1. **Java Development Kit (JDK):** Installed and added to your system `PATH` (verify with `java -version` and `javac -version`).
2. **MySQL Server:** Installed and actively running on `localhost:3306`.
3. **MySQL Connector/J:** The JDBC driver JAR (`mysql-connector-j-26.10.0.jar`) placed inside the `Java_Working_Files/` directory.

---

## Database Setup

Open **MySQL Command Line Client** or **MySQL Workbench** and execute the following SQL script to create the required database and table:

```sql
CREATE DATABASE bca_db;
USE bca_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(30),
    course VARCHAR(30),
    city VARCHAR(30)
);
```

To verify that the table was created properly:

```sql
DESCRIBE students;
```

---

## Database Configuration

All four CRUD classes connect to MySQL using the following default parameters:

| Parameter | Default Value |
| :--- | :--- |
| **URL** | `jdbc:mysql://localhost:3306/bca_db` |
| **Username** | `root` |
| **Password** | `""` (empty string) |

If your local MySQL server uses a password or runs on a different port, update the `DriverManager.getConnection(...)` credentials inside:

- `Java_Working_Files/Insert.java`
- `Java_Working_Files/Retrieve.java`
- `Java_Working_Files/Update.java`
- `Java_Working_Files/Delete.java`

---

## Compile and Run

Open **Command Prompt** inside the root `StudentCRUD/` directory and run the following commands:

**1. Compile all Java files:**

```cmd
javac Main.java Java_Working_Files\*.java
```

**2. Run the application with the MySQL JDBC driver on the classpath:**

```cmd
java -cp ".;Java_Working_Files\*" Main
```

Alternatively, specify the exact JAR filename if wildcard expansion is slow in your terminal:

```cmd
java -cp ".;Java_Working_Files\mysql-connector-j-26.10.0.jar" Main
```

**Example Console Output:**

```text
====== Student Management System ======
1. Insert Student
2. Retrieve Student
3. Update Student
4. Delete Student
5. Exit

Enter Your Choice:
```

---

## Troubleshooting

| Issue | Cause & Fix |
| :--- | :--- |
| **Terminal appears stuck after running `java`** | Check your taskbar (`Alt + Tab`) to ensure a Swing window did not open behind Command Prompt, or confirm that no leftover `java.exe` processes are hanging from a previous run (`taskkill /F /IM java.exe`). |
| **`Communications link failure` / connection hangs** | Make sure the MySQL service is started on port `3306` before selecting a CRUD option. |
| **`No suitable driver found for jdbc:mysql://...`** | Ensure `mysql-connector-j-26.10.0.jar` is located inside `Java_Working_Files/` and that you included `-cp ".;Java_Working_Files\*"` when running the `java` command. |
| **`java.util.NoSuchElementException`** | Occurs if standard input is interrupted (`Ctrl + C`) while `Scanner.nextInt()` is waiting for menu input. Always exit cleanly using option `5`. |

---

## License

This project is open-source and available for educational and personal use. 
