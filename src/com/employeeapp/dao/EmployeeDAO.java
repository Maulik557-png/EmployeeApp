package com.employeeapp.dao;

import com.employeeapp.model.Employee;
import com.employeeapp.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) class for Employee table.
 * Handles all database CRUD operations.
 */
public class EmployeeDAO {

    // --- CREATE (INSERT Employee) ---
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employees (name, email, department, salary, hire_date) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, employee.getName());
            stmt.setString(2, employee.getEmail());
            stmt.setString(3, employee.getDepartment());
            stmt.setDouble(4, employee.getSalary());
            stmt.setDate(5, Date.valueOf(employee.getHireDate()));

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("❌ Error: Duplicate email found. Each employee must have a unique email.");
        } catch (SQLException e) {
            System.err.println("❌ Error inserting employee: " + e.getMessage());
        }
        return false;
    }

    // --- READ (Fetch All Employees) ---
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getDate("hire_date").toLocalDate()
                );
                employees.add(emp);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching employees: " + e.getMessage());
        }
        return employees;
    }

    // --- UPDATE (Employee by ID) ---
    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET name=?, email=?, department=?, salary=?, hire_date=? WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employee.getName());
            stmt.setString(2, employee.getEmail());
            stmt.setString(3, employee.getDepartment());
            stmt.setDouble(4, employee.getSalary());
            stmt.setDate(5, Date.valueOf(employee.getHireDate()));
            stmt.setInt(6, employee.getId());

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated == 0) {
                System.err.println("⚠️ No employee found with ID: " + employee.getId());
                return false;
            }
            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("❌ Error: Email already exists for another employee.");
        } catch (SQLException e) {
            System.err.println("❌ Error updating employee: " + e.getMessage());
        }
        return false;
    }

    // --- DELETE (Employee by ID) ---
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted == 0) {
                System.err.println("⚠️ No employee found with ID: " + id);
                return false;
            }
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error deleting employee: " + e.getMessage());
        }
        return false;
    }

    // --- FIND by ID ---
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getDate("hire_date").toLocalDate()
                );
            } else {
                System.err.println("⚠️ Employee not found with ID: " + id);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching employee: " + e.getMessage());
        }
        return null;
    }
}
