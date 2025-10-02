# Employee Database App (Java JDBC)

A **console-based Employee Management System** written in **Java** using **JDBC** and **MySQL**.  
This program allows users to **add, view, update, delete, and search employees** via a **menu-driven CLI interface**.  
It demonstrates practical usage of **Java OOP, JDBC, input validation, exception handling, and modular design**.

---

## Features

- **Add Employee**

  - Enter **name, email, department, salary, hire date**.
  - Prevents **duplicate emails**.
  - Validates **positive salary**, **valid email format**, and **hire date not in the future**.

- **View Employees**

  - Displays all employees in the database.
  - Handles empty database gracefully.

- **Update Employee**

  - Check if employee exists before updating.
  - Shows **current values** and allows skipping fields by pressing Enter.
  - Only updates fields entered by the user.

- **Delete Employee**

  - Checks if employee exists before deleting.
  - Confirms deletion to avoid accidental removal.

- **Find Employee by ID**

  - Search for an employee using their ID.
  - Returns detailed employee info or a friendly message if not found.

- **Input Validation & Error Handling**

  - Handles invalid numbers, dates, and strings.
  - Prevents program crashes due to unexpected input.
  - Friendly messages guide the user for corrections.

- **Smooth CLI Experience**
  - Small delays (`pause(500)`) after actions for smooth transitions.
  - Menu-driven interface is easy to navigate.

---

## Project Structure

```
EmployeeApp/
|- src/
|  |- com/employeeapp/main/EmployeeApp.java       # Main CLI program
|  |- com/employeeapp/model/Employee.java        # Employee model class
|  |- com/employeeapp/dao/EmployeeDAO.java       # DAO class with CRUD methods
|  |- com/employeeapp/service/EmployeeService.java # Service layer with validation
|  |- com/employeeapp/util/DBConnection.java     # Database connection utility
|- README.md                                     # Project documentation
|- lib/                                         # MySQL JDBC driver JAR (mysql-connector-j-x.x.xx.jar)
```

---

## How to Run

1. **Setup MySQL Database**
   - Create database and table as shown below:

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50),
    salary DOUBLE NOT NULL CHECK (salary >= 0),
    hire_date DATE NOT NULL
);
```

2. **Add MySQL JDBC Driver**

   - Download `mysql-connector-j-x.x.xx.jar`.
   - Add it to your project's **build path** (Eclipse) or **classpath** (command line).

3. **Compile & Run**

```bash
# Compile
javac -d bin -cp "lib/mysql-connector-j-8.3.0.jar" src/com/employeeapp/**/*.java

# Run
java -cp "bin;lib/mysql-connector-j-8.3.0.jar" com.employeeapp.main.EmployeeApp
```

---

## Example Usage

**Adding an Employee:**

```text
<<< Add Employee >>>
Name: Rohit
Email: Roh12@gmail.com
Department: CP
Salary: 1200000
Hire Date (YYYY-MM-DD): 2025-09-12
Employee added successfully!
```

**Updating an Employee:**

```text
<<< Update Employee >>>
Enter Employee ID: 1
Leave field empty to keep current value.

Name (Rohit): Rohit
Email (Roh12@gmail.com):
Department (CP): Development
Salary (1200000):
Hire Date (2025-09-12):
Employee updated successfully!
```

**Deleting an Employee:**

```text
<<< Delete Employee >>>
Enter Employee ID: 1
Are you sure you want to delete: Employee{id=1, name='Rohit', email='Roh12@gmail.com', department='CP', salary=1200000.0, hireDate=2025-09-12} ? (Y/N)
Y
Employee deleted successfully!
```

**Error Handling Example (Invalid Email):**

```text
Name: Jane Smith
Email: jane.smith#example.com
Oops, Invalid email format.
```

---

## Concepts Showcased

- **Java OOP & Modular Design**

  - Separate **Model, DAO, Service, Main** classes.
  - Clear **responsibility separation** for maintainability.

- **JDBC Database Connectivity**

  - `Connection`, `PreparedStatement`, `ResultSet`.
  - Parameterized queries to prevent SQL injection.

- **Input Validation & Exception Handling**
  - Validates name, email, salary, hire date.
  - Handles invalid input without crashing.
  - Friendly error messages guide the user.

---

## Future Enhancements

- Add **persistent logging** of actions.
- Implement **search by department or salary range**.
- Add **sorting and filtering** options.
- Create **GUI version using Java Swing or JavaFX**.
- Add **role-based authentication** for admin and HR users.
