/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;

public class Payroll {
    private int payrollId;
    private int empId;
    private double hoursWorked;
    private double overtime;
    private int leaveDays;
    private double grossSalary;
    private double sss;
    private double tax;
    private double philhealth;
    private double pagibig;
    private double netSalary;
    private java.util.Date payrollDate;
    private double ratePerHour; 
    
    public double getRatePerHour() { return ratePerHour; }
    public void setRatePerHour(double ratePerHour) { this.ratePerHour = ratePerHour; }

    // Getters and Setters
    public int getPayrollId() { return payrollId; }
    public void setPayrollId(int payrollId) { this.payrollId = payrollId; }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(double hoursWorked) { this.hoursWorked = hoursWorked; }

    public double getOvertime() { return overtime; }
    public void setOvertime(double overtime) { this.overtime = overtime; }

    public int getLeaveDays() { return leaveDays; }
    public void setLeaveDays(int leaveDays) { this.leaveDays = leaveDays; }

    public double getGrossSalary() { return grossSalary; }
    public void setGrossSalary(double grossSalary) { this.grossSalary = grossSalary; }

    public double getSss() { return sss; }
    public void setSss(double sss) { this.sss = sss; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }

    public double getPhilhealth() { return philhealth; }
    public void setPhilhealth(double philhealth) { this.philhealth = philhealth; }

    public double getPagibig() { return pagibig; }
    public void setPagibig(double pagibig) { this.pagibig = pagibig; }

    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }

    public Date getPayrollDate() { return payrollDate; }
    public void setPayrollDate(Date payrollDate) { this.payrollDate = payrollDate; }
}

