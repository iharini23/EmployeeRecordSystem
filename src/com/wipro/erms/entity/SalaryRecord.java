package com.wipro.erms.entity;

public class SalaryRecord {
    private String salaryId;
    private String employeeId;
    private double basicSalary;
    private double allowances;
    private double deductions;
    private double netSalary;

    public SalaryRecord(String salaryId, String employeeId,
                        double basicSalary, double allowances, double deductions) {
        this.salaryId = salaryId;
        this.employeeId = employeeId;
        setBasicSalary(basicSalary);
        setAllowances(allowances);
        setDeductions(deductions);
        recalcNetSalary();
    }

    public String getSalaryId() { return salaryId; }
    public String getEmployeeId() { return employeeId; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
        recalcNetSalary();
    }

    public double getAllowances() { return allowances; }
    public void setAllowances(double allowances) {
        this.allowances = allowances;
        recalcNetSalary();
    }

    public double getDeductions() { return deductions; }
    public void setDeductions(double deductions) {
        this.deductions = deductions;
        recalcNetSalary();
    }

    public double getNetSalary() { return netSalary; }

    private void recalcNetSalary() {
        this.netSalary = this.basicSalary + this.allowances - this.deductions;
    }

    @Override
    public String toString() {
        return String.format("SalaryRecord[id=%s, emp=%s, basic=%.2f, allow=%.2f, ded=%.2f, net=%.2f]",
                salaryId, employeeId, basicSalary, allowances, deductions, netSalary);
    }
}
