package org.example.dao;

import org.example.model.Employee;
import java.sql.*;

public class EmployeeDAO {

    // CREATE: Add employee to database
    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees (name, emp_type, salary) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, emp.getName());
            stmt.setString(2, emp.getEmployeeType());
            stmt.setDouble(3, emp.calculateSalary()); // Runtime Polymorphism in action!

            stmt.executeUpdate();
            System.out.println("Employee added successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // READ: Display all employees
    public void viewAllEmployees() {
        String sql = "SELECT * FROM employees";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Employee Payroll List ---");
            System.out.printf("%-5s %-20s %-15s %-10s%n", "ID", "Name", "Type", "Salary");
            System.out.println("------------------------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-15s ₹%.2f%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("emp_type"),
                        rs.getDouble("salary"));
            }
            if (!found) {
                System.out.println("No employees found.");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // DELETE: Remove employee by ID
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("No employee found with ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
