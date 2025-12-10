package com.wipro.erms.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.wipro.erms.entity.*;
import com.wipro.erms.service.EmployeeRecordService;
import com.wipro.erms.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> employees = new ArrayList<>();
        ArrayList<SalaryRecord> salaryRecords = new ArrayList<>();
        ArrayList<PerformanceRecord> performanceRecords = new ArrayList<>();

        EmployeeRecordService service =
                new EmployeeRecordService(employees, salaryRecords, performanceRecords);

        int choice = -1;

        while (choice != 7) {

            System.out.println("\nEMPLOYEE RECORD MANAGEMENT");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee Details");
            System.out.println("3. Add Salary Record");
            System.out.println("4. Add Performance Record");
            System.out.println("5. Calculate Average Rating");
            System.out.println("6. Generate Employee Summary");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter Employee ID: ");
                        String id = sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Designation: ");
                        String des = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        Employee e = new Employee(id, name, des, dept);
                        service.addEmployee(e);

                        System.out.println("Employee added successfully!");

                    } catch (DuplicateEmployeeException ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter Employee ID: ");
                        String id = sc.nextLine();

                        System.out.print("Enter New Designation: ");
                        String des = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String dept = sc.nextLine();

                        service.updateEmployeeDetails(id, des, dept);
                        System.out.println("Employee updated successfully!");

                    } catch (EmployeeNotFoundException | InvalidUpdateException ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter Salary ID: ");
                        String sid = sc.nextLine();

                        System.out.print("Enter Employee ID: ");
                        String eid = sc.nextLine();

                        System.out.print("Enter Basic Salary: ");
                        double basic = sc.nextDouble();

                        System.out.print("Enter Allowances: ");
                        double allow = sc.nextDouble();

                        System.out.print("Enter Deductions: ");
                        double deduct = sc.nextDouble();
                        sc.nextLine();

                        SalaryRecord sr = new SalaryRecord(sid, eid, basic, allow, deduct);
                        service.addSalaryRecord(sr);

                        System.out.println("Salary record added!");

                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Enter Review ID: ");
                        String rid = sc.nextLine();

                        System.out.print("Enter Employee ID: ");
                        String pid = sc.nextLine();

                        System.out.print("Enter Review Period: ");
                        String period = sc.nextLine();

                        System.out.print("Enter Rating (0–10): ");
                        double rating = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Remarks: ");
                        String remarks = sc.nextLine();

                        PerformanceRecord pr = new PerformanceRecord(rid, pid, period, rating, remarks);
                        service.addPerformanceRecord(pr);

                        System.out.println("Performance record added!");

                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 5:
                    try {
                        System.out.print("Enter Employee ID: ");
                        String id = sc.nextLine();

                        double avg = service.calculateAverageRating(id);
                        System.out.println("Average Rating: " + avg);

                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 6:
                    try {
                        System.out.print("Enter Employee ID: ");
                        String id = sc.nextLine();

                        String summary = service.generateEmployeeSummary(id);
                        System.out.println("\n" + summary);

                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;

                case 7:
                    System.out.println("Exited!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
