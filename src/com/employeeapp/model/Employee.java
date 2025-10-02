package com.employeeapp.model;

import java.time.LocalDate;

/**
 * Employee Model (POJO) class
 * Represents one record in the employees table.
 */
public class Employee {
    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private LocalDate hireDate;

    // --- Constructors ---
    public Employee() {}

    public Employee(String name, String email, String department, double salary, LocalDate hireDate) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public Employee(int id, String name, String email, String department, double salary, LocalDate hireDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }
    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    // --- toString() for pretty printing ---
    @Override
    public String toString() {
        return String.format("Employee %d -> Name=%s, Email=%s, Dept=%s, Salary=%.2f, HireDate=%s ]",
                id, name, email, department, salary, hireDate);
    }
}
