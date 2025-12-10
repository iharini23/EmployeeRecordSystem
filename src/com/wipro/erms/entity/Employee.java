package com.wipro.erms.entity;

public class Employee {
    private String employeeId;
    private String name;
    private String designation;
    private String department;

    public Employee(String employeeId, String name, String designation, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.designation = designation;
        this.department = department;
    }
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return String.format("Employee[id=%s, name=%s, designation=%s, department=%s]",
                employeeId, name, designation, department);
    }
}
