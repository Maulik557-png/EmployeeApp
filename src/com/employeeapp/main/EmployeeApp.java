package com.employeeapp.main;

import com.employeeapp.model.Employee;
import com.employeeapp.service.EmployeeService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Main class with menu-driven CLI for Employee Management.
 */
public class EmployeeApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService employeeService = new EmployeeService();

    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println("     Employee Database Application     ");
        System.out.println("=======================================");

        boolean exit = false;
        while (!exit) {
            showMenu();
            pause(250);
            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> findEmployeeById();
                case 6 -> {
                    System.out.println("Exiting Application. Goodbye!");
                    pause(500); 
                    exit = true;
                }
                default -> System.out.println("Oops, Invalid choice. Please try again.");
            }
        }
    }

    // --- MENU ---
    private static void showMenu() {
        System.out.println("\n--------- Menu ---------");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Find Employee by ID");
        System.out.println("6. Exit");
        System.out.println("------------------------");
    }

    // --- ADD ---
    private static void addEmployee() {
        System.out.println("\n<<< Add Employee >>>");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        double salary = getDoubleInput("Salary: ");
        LocalDate hireDate = getDateInput("Hire Date (YYYY-MM-DD): ");

        boolean success = employeeService.addEmployee(name, email, department, salary, hireDate);
        if (success) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Oops, Failed to add employee.");
        }
        pause(500);
    }

    // --- VIEW ---
    private static void viewEmployees() {
        System.out.println("\n<<< All Employees >>>");
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("Oh-no, No employees found.");
        } else {
            employees.forEach(System.out::println);
        }
        pause(500);
    }

    // --- UPDATE ---
    private static void updateEmployee() {
        System.out.println("\n<<< Update Employee >>>");
        int id = getIntInput("Enter Employee ID: ");

        // Check if employee exists first
        Employee emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Oops, Employee not found with ID: " + id);
            pause(500);
            return;
        }

        System.out.println("Leave field empty to keep current value.\n");

        System.out.print("Name (" + emp.getName() + "): ");
        String name = scanner.nextLine();
        if (name.isEmpty()) name = emp.getName();

        System.out.print("Email (" + emp.getEmail() + "): ");
        String email = scanner.nextLine();
        if (email.isEmpty()) email = emp.getEmail();

        System.out.print("Department (" + emp.getDepartment() + "): ");
        String department = scanner.nextLine();
        if (department.isEmpty()) department = emp.getDepartment();

        String salaryStr;
        double salary;
        while (true) {
            System.out.print("Salary (" + emp.getSalary() + "): ");
            salaryStr = scanner.nextLine();
            if (salaryStr.isEmpty()) {
                salary = emp.getSalary();
                break;
            }
            try {
                salary = Double.parseDouble(salaryStr);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Oops, Invalid number. Try again.");
            }
        }

        LocalDate hireDate = emp.getHireDate();
        System.out.print("Hire Date (" + emp.getHireDate() + " - YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        if (!dateStr.isEmpty()) {
            try { hireDate = LocalDate.parse(dateStr); }
            catch (Exception e) { System.out.println("Oops, Invalid date. Keeping existing."); }
        }

        boolean success = employeeService.updateEmployee(id, name, email, department, salary, hireDate);
        if (success) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Oops, Failed to update employee.");
        }

        pause(500); 
    }


    // --- DELETE ---
    private static void deleteEmployee() {
        System.out.println("\n<<< Delete Employee >>>");
        int id = getIntInput("Enter Employee ID: ");

        // Check if employee exists
        Employee emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            System.out.println("Oops, Employee not found with ID: " + id);
            pause(500);
            return;
        }

        System.out.println("Are you sure you want to delete: " + emp + " ? (Y/N)");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            boolean success = employeeService.deleteEmployee(id);
            if (success) System.out.println("Employee deleted successfully!");
            else System.out.println("Oops, Failed to delete employee.");
        } else {
            System.out.println("Delete cancelled.");
        }

        pause(500); 
    }


    // --- FIND BY ID ---
    private static void findEmployeeById() {
        System.out.println("\n<<< Find Employee >>>");
        int id = getIntInput("Enter Employee ID: ");
        Employee emp = employeeService.getEmployeeById(id);
        if (emp != null) {
            System.out.println("Employee Found: " + emp);
        } else {
            System.out.println("Oops, No employee found with that ID.");
        }
    }

    // ------------------------
    // Input Helper Methods
    // ------------------------
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Oops, Please enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Oh-no, Please enter a valid decimal number.");
            }
        }
    }

    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Oops, Please enter date in format YYYY-MM-DD.");
            }
        }
    }
    
    private static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
