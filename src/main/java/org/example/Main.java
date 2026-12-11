package org.example;

import org.example.dao.EmployeeDAO;
import org.example.model.Employee;
import org.example.model.FullTimeEmployee;
import org.example.model.PartTimeEmployee;
import java.util.Scanner;





public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n=== Employee Payroll System ===");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String ftName = sc.nextLine();
                    System.out.print("Enter Monthly Salary: ");
                    double monthlySalary = sc.nextDouble();
                    Employee ftEmp = new FullTimeEmployee(ftName, monthlySalary);
                    dao.addEmployee(ftEmp);
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    String ptName = sc.nextLine();
                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();
                    System.out.print("Enter Hourly Rate: ");
                    double rate = sc.nextDouble();
                    Employee ptEmp = new PartTimeEmployee(ptName, hours, rate);
                    dao.addEmployee(ptEmp);
                    break;

                case 3:
                    dao.viewAllEmployees();
                    break;

                case 4:
                    System.out.print("Enter Employee ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteEmployee(id);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
