package com.employeeapp.service;

import com.employeeapp.dao.EmployeeDAO;
import com.employeeapp.model.Employee;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Service Layer for Employee operations.
 * Handles input validation + business rules before DAO calls.
 */
public class EmployeeService {

    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
    }

    // --- Add Employee with Validation ---
    public boolean addEmployee(String name, String email, String department, double salary, LocalDate hireDate) {
        if (!isValidName(name)) {
            System.err.println("❌ Invalid name. It cannot be empty.");
            return false;
        }
        if (!isValidEmail(email)) {
            System.err.println("❌ Invalid email format.");
            return false;
        }
        if (salary < 0) {
            System.err.println("❌ Salary must be a positive number.");
            return false;
        }
        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            System.err.println("❌ Hire date cannot be in the future or null.");
            return false;
        }

        Employee emp = new Employee(name, email, department, salary, hireDate);
        return employeeDAO.addEmployee(emp);
    }

    // --- Update Employee with Validation ---
    public boolean updateEmployee(int id, String name, String email, String department, double salary, LocalDate hireDate) {
        if (id <= 0) {
            System.err.println("❌ Invalid ID.");
            return false;
        }
        if (!isValidName(name)) {
            System.err.println("❌ Invalid name.");
            return false;
        }
        if (!isValidEmail(email)) {
            System.err.println("❌ Invalid email format.");
            return false;
        }
        if (salary < 0) {
            System.err.println("❌ Salary must be positive.");
            return false;
        }

        Employee emp = new Employee(id, name, email, department, salary, hireDate);
        return employeeDAO.updateEmployee(emp);
    }

    // --- Delete Employee ---
    public boolean deleteEmployee(int id) {
        if (id <= 0) {
            System.err.println("❌ Invalid ID.");
            return false;
        }
        return employeeDAO.deleteEmployee(id);
    }

    // --- Fetch All Employees ---
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    // --- Fetch Employee by ID ---
    public Employee getEmployeeById(int id) {
        if (id <= 0) {
            System.err.println("❌ Invalid ID.");
            return null;
        }
        return employeeDAO.getEmployeeById(id);
    }

    // -----------------------------
    // Validation Helpers
    // -----------------------------
    private boolean isValidEmail(String email) {
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        return email != null && Pattern.matches(regex, email);
    }

    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}
