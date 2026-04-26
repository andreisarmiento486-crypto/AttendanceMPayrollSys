/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import utils.DBConnection;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import models.Payroll;


public class PayrollController {

    // GENERATE PAYROLL (Insert)
    public boolean generatePayroll(int empId, double hoursWorked, double overtime, int leaveDays,
                                   double grossSalary, double sss, double tax, double philhealth,
                                   double pagibig, double netSalary, java.util.Date payrollDate) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO PAYROLL (EMPID,HOURSWORKED,OVERTIME,LEAVEDAYS,GROSSSALARY,SSS,TAX,PHILHEALTH,PAGIBIG,NETSALARY,PAYROLLDATE) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setDouble(2, hoursWorked);
            ps.setDouble(3, overtime);
            ps.setInt(4, leaveDays);
            ps.setDouble(5, grossSalary);
            ps.setDouble(6, sss);
            ps.setDouble(7, tax);
            ps.setDouble(8, philhealth);
            ps.setDouble(9, pagibig);
            ps.setDouble(10, netSalary);
            ps.setDate(11, new java.sql.Date(payrollDate.getTime()));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
        


    // GET PAYROLL BY EMPLOYEE (EmployeeDashboard)
public DefaultTableModel getPayrollByEmpId(int empId) {
    DefaultTableModel model = new DefaultTableModel(
        new String[]{"PAYROLLID","EMPID","NAME","HOURSWORKED","OVERTIME","LEAVEDAYS","GROSSSALARY","SSS","TAX","PHILHEALTH","PAGIBIG","NETSALARY","PAYROLLDATE"}, 0);

    try (Connection conn = DBConnection.getConnection()) {
        // ✅ Join PAYROLL with USERS to get surname
        String sql = "SELECT p.PAYROLLID, p.EMPID, u.LASTNAME, p.HOURSWORKED, p.OVERTIME, p.LEAVEDAYS, " +
                     "p.GROSSSALARY, p.SSS, p.TAX, p.PHILHEALTH, p.PAGIBIG, p.NETSALARY, p.PAYROLLDATE " +
                     "FROM PAYROLL p INNER JOIN USERS u ON p.EMPID = u.EMPID WHERE p.EMPID=?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("PAYROLLID"),
                rs.getInt("EMPID"),
                rs.getString("LASTNAME"),   // ✅ surname displayed in NAME column
                rs.getDouble("HOURSWORKED"),
                rs.getDouble("OVERTIME"),
                rs.getInt("LEAVEDAYS"),
                rs.getDouble("GROSSSALARY"),
                rs.getDouble("SSS"),
                rs.getDouble("TAX"),
                rs.getDouble("PHILHEALTH"),
                rs.getDouble("PAGIBIG"),
                rs.getDouble("NETSALARY"),
                rs.getDate("PAYROLLDATE")
            });
        }
    } catch (Exception e) { e.printStackTrace(); }
    return model;
}


    // GET ALL PAYROLLS (AdminDashboard)
    public DefaultTableModel getAllPayrolls() {
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"PAYROLLID","EMPID","HOURSWORKED","OVERTIME","LEAVEDAYS","GROSSSALARY","SSS","TAX","PHILHEALTH","PAGIBIG","NETSALARY","PAYROLLDATE"}, 0);
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM PAYROLL";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("PAYROLLID"),
                    rs.getInt("EMPID"),
                    rs.getDouble("HOURSWORKED"),
                    rs.getDouble("OVERTIME"),
                    rs.getInt("LEAVEDAYS"),
                    rs.getDouble("GROSSSALARY"),
                    rs.getDouble("SSS"),
                    rs.getDouble("TAX"),
                    rs.getDouble("PHILHEALTH"),
                    rs.getDouble("PAGIBIG"),
                    rs.getDouble("NETSALARY"),
                    rs.getDate("PAYROLLDATE")
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
        return model;
    }
    
    public Payroll findLatestPayrollByEmpId(int empId) {
    Payroll payroll = null;
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM PAYROLL WHERE EMPID=? ORDER BY PAYROLLDATE DESC FETCH FIRST ROW ONLY";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            payroll = new Payroll();
            payroll.setPayrollId(rs.getInt("PAYROLLID"));
            payroll.setEmpId(rs.getInt("EMPID"));
            payroll.setRatePerHour(rs.getDouble("RATEPHR")); // ✅ here
            // (populate other fields if needed)
        }
    } catch (Exception e) { e.printStackTrace(); }
    return payroll;
}

}
