# Employee Management System

![Java](https://img.shields.io/badge/Java-11%2B-blue?logo=java)
![MySQL](https://img.shields.io/badge/Database-MySQL-orange?logo=mysql)
![JDBC](https://img.shields.io/badge/Connectivity-JDBC-green)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-blueviolet)

A desktop-based Employee Management System developed using Java Swing and MySQL. The application provides a graphical interface to manage employee information, perform database operations, search employee records, and validate user inputs.

## Features

- **Add Employee:** Add new employees with personal and employment details.
- **Delete Employee:** Remove existing employee records from the database.
- **Update Employee:** Modify employee information.
- **Display Employees:** View employee records in a JTable.
- **Search Employees:** Search employee records using Employee ID or name.
- **Input Validation:** Validate mandatory fields, employee names, and salary inputs before database operations.
- **Database Connectivity:** Connect to MySQL using JDBC.
- **SQL Operations:** Perform CRUD operations using SQL queries and PreparedStatement.

## Technologies Used

- Java
- Java Swing
- JDBC (Java Database Connectivity)
- MySQL
- SQL
- MySQL Connector/J
- VS Code / Eclipse

## Project Structure

```text
Employee-Management-System/
│
├── src/
│   └── project/
│       ├── CreateConnection.java
│       ├── Employee.java
│       ├── Operations.java
│       ├── Query.java
│       └── Window.java
│
├── Resources/
│   ├── Script.sql
│   └── mysql-connector-java-8.0.30.jar
│
├── .gitignore
└── README.md
```

## Class Description

| Class | Responsibility |
|---|---|
| `CreateConnection.java` | Establishes a connection to MySQL using JDBC. |
| `Employee.java` | Represents employee information using Java objects. |
| `Operations.java` | Handles database operations such as adding, deleting, updating, displaying and searching employees. |
| `Query.java` | Stores SQL queries used by the application. |
| `Window.java` | Implements the Java Swing GUI and handles user interactions. |

## Database Setup

The application uses MySQL to store employee records.

The SQL script located at `Resources/Script.sql` creates the required database schema, tables, and database function.

### Prerequisites

- JDK 11 or later
- MySQL Server
- MySQL Workbench (recommended)
- MySQL Connector/J

### Installation and Execution

**1. Clone the repository**

```bash
git clone https://github.com/akashsenani/Employee-Management-System.git
```

**2. Open the project**

Open the project folder in VS Code, Eclipse, or another Java IDE.

**3. Configure MySQL**

- Start your MySQL server.
- Open MySQL Workbench.
- Execute `Resources/Script.sql`.
- Verify that the `employee` database and required tables have been created.

**4. Configure database credentials**

The application reads database credentials from environment variables.

In Windows PowerShell:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Set these variables in the terminal session from which you launch the application.

**5. Compile the application**

For Java 11:

```powershell
javac --release 11 -cp "Resources\mysql-connector-java-8.0.30.jar" -d bin src\project\*.java
```

**6. Run the application**

```powershell
java -cp "bin;Resources\mysql-connector-java-8.0.30.jar" project.Window
```

The Employee Management System GUI will open, allowing you to manage employee records.

## Key Learning Outcomes

- Implementing Object-Oriented Programming concepts in Java.
- Developing desktop applications using Java Swing.
- Establishing database connectivity using JDBC.
- Performing CRUD operations with MySQL.
- Using PreparedStatement for parameterized SQL queries.
- Implementing SQL JOIN operations.
- Handling exceptions and validating user inputs.
- Implementing employee search functionality.

## Project Origin

This project is an adapted and extended version of an existing Employee Management System. It includes additional functionality and modifications made during development.

Original repository: https://github.com/PrathameshDhande22/Employee-Management-System

Please refer to the original repository's applicable licence and attribution requirements.

## Maintainer

**Akash Kumar Senani**

GitHub: https://github.com/akashsenani
