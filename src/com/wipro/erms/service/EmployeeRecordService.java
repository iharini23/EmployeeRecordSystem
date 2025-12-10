package com.wipro.erms.service;

import com.wipro.erms.entity.*;
import com.wipro.erms.util.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeRecordService {
    private final List<Employee> employees;
    private final List<SalaryRecord> salaries;
    private final List<PerformanceRecord> performanceRecords;

    public EmployeeRecordService(ArrayList<Employee> employees,
                                 ArrayList<SalaryRecord> salaries,
                                 ArrayList<PerformanceRecord> performanceRecords) {

        this.employees = employees == null ? new ArrayList<>() : employees;
        this.salaries = salaries == null ? new ArrayList<>() : salaries;
        this.performanceRecords = performanceRecords == null ? new ArrayList<>() : performanceRecords;
    }

    public void addEmployee(Employee emp) throws DuplicateEmployeeException {
        if (emp == null || emp.getEmployeeId() == null)
            throw new IllegalArgumentException("Employee or ID cannot be null");

        boolean exists = employees.stream()
                .anyMatch(e -> e.getEmployeeId().equalsIgnoreCase(emp.getEmployeeId()));

        if (exists)
            throw new DuplicateEmployeeException("Employee " + emp.getEmployeeId() + " already exists");

        employees.add(emp);
    }

    public Employee findEmployee(String employeeId) throws EmployeeNotFoundException {
        return employees.stream()
                .filter(e -> e.getEmployeeId().equalsIgnoreCase(employeeId))
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("Employee " + employeeId + " not found"));
    }

    public void updateEmployeeDetails(String employeeId, String newDesignation, String newDepartment)
            throws EmployeeNotFoundException, InvalidUpdateException {

        Employee emp = findEmployee(employeeId);

        if (newDesignation == null || newDesignation.trim().isEmpty())
            throw new InvalidUpdateException("Designation cannot be empty");

        if (newDepartment == null || newDepartment.trim().isEmpty())
            throw new InvalidUpdateException("Department cannot be empty");

        emp.setDesignation(newDesignation.trim());
        emp.setDepartment(newDepartment.trim());
    }

    public void addSalaryRecord(SalaryRecord record)
            throws EmployeeNotFoundException, InvalidUpdateException {

        findEmployee(record.getEmployeeId());

        if (record.getBasicSalary() < 0 || record.getAllowances() < 0 || record.getDeductions() < 0)
            throw new InvalidUpdateException("Salary values cannot be negative");

        salaries.add(record);
    }

    public void updateSalary(String salaryId, double newBasic, double newAllow, double newDeduct)
            throws RecordNotFoundException, InvalidUpdateException {

        Optional<SalaryRecord> opt = salaries.stream()
                .filter(s -> s.getSalaryId().equalsIgnoreCase(salaryId))
                .findFirst();

        if (!opt.isPresent())
            throw new RecordNotFoundException("Salary record " + salaryId + " not found");

        if (newBasic < 0 || newAllow < 0 || newDeduct < 0)
            throw new InvalidUpdateException("Negative salary values not allowed");

        SalaryRecord sr = opt.get();
        sr.setBasicSalary(newBasic);
        sr.setAllowances(newAllow);
        sr.setDeductions(newDeduct);
    }

    public void addPerformanceRecord(PerformanceRecord pr)
            throws EmployeeNotFoundException, InvalidUpdateException {

        findEmployee(pr.getEmployeeId());

        if (pr.getRating() < 0 || pr.getRating() > 10)
            throw new InvalidUpdateException("Rating must be between 0 and 10");

        performanceRecords.add(pr);
    }

    public double calculateAverageRating(String employeeId)
            throws EmployeeNotFoundException, RecordNotFoundException {

        findEmployee(employeeId);

        List<PerformanceRecord> list = performanceRecords.stream()
                .filter(p -> p.getEmployeeId().equalsIgnoreCase(employeeId))
                .collect(Collectors.toList());

        if (list.isEmpty())
            throw new RecordNotFoundException("No performance records for employee " + employeeId);

        return list.stream()
                .mapToDouble(PerformanceRecord::getRating)
                .average()
                .orElse(0.0);
    }

    public double computeYearlySalary(String employeeId)
            throws EmployeeNotFoundException, RecordNotFoundException {

        findEmployee(employeeId);

        List<SalaryRecord> list = salaries.stream()
                .filter(s -> s.getEmployeeId().equalsIgnoreCase(employeeId))
                .collect(Collectors.toList());

        if (list.isEmpty())
            throw new RecordNotFoundException("No salary records for employee " + employeeId);

        return list.stream()
                .mapToDouble(SalaryRecord::getNetSalary)
                .sum();
    }

    public String generateEmployeeSummary(String employeeId)
            throws EmployeeNotFoundException, RecordNotFoundException {

        Employee emp = findEmployee(employeeId);

        StringBuilder sb = new StringBuilder();
        sb.append("Employee Details\n");
        sb.append(emp.toString()).append("\n");

        try {
            double avgRating = calculateAverageRating(employeeId);
            sb.append(String.format("Average Performance Rating: %.2f\n", avgRating));
        } catch (RecordNotFoundException ex) {
            sb.append("Average Performance Rating: No reviews found\n");
        }

        try {
            double yearly = computeYearlySalary(employeeId);
            sb.append(String.format("Total Net Salary (all records): %.2f\n", yearly));
        } catch (RecordNotFoundException ex) {
            sb.append("Total Net Salary: No salary records found\n");
        }

        return sb.toString();
    }
}
