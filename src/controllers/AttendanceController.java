/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import utils.DBConnection;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AttendanceController {

    // RECORD TIME IN
    public boolean recordTimeIn(int empId, String timeIn, java.util.Date date) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO ATTENDANCE (EMPID,DATE,TIMEIN) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ps.setDate(2, new java.sql.Date(date.getTime()));
            ps.setString(3, timeIn);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // RECORD TIME OUT
    public boolean recordTimeOut(int attendanceId, String timeOut) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE ATTENDANCE SET TIMEOUT=? WHERE ATTENDANCEID=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, timeOut);
            ps.setInt(2, attendanceId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // GET ATTENDANCE BY EMPLOYEE
    public DefaultTableModel getAttendanceByEmpId(int empId) {
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"ATTENDANCEID","DATE","TIMEIN","TIMEOUT"}, 0);
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM ATTENDANCE WHERE EMPID=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ATTENDANCEID"),
                    rs.getDate("DATE"),
                    rs.getString("TIMEIN"),
                    rs.getString("TIMEOUT")
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
        return model;
    }

    // GET ALL ATTENDANCE (Admin)
    public DefaultTableModel getAllAttendance() {
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"ATTENDANCEID","EMPID","DATE","TIMEIN","TIMEOUT"}, 0);
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM ATTENDANCE";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ATTENDANCEID"),
                    rs.getInt("EMPID"),
                    rs.getDate("DATE"),
                    rs.getString("TIMEIN"),
                    rs.getString("TIMEOUT")
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
        return model;
    }
    
    // CHECK IF EMPLOYEE HAS TIMED IN TODAY
public boolean hasTimedIn(int empId, java.util.Date date) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM ATTENDANCE WHERE EMPID=? AND DATE=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ps.setDate(2, new java.sql.Date(date.getTime()));
        ResultSet rs = ps.executeQuery();
        return rs.next(); // true if a record exists
    } catch (Exception e) { e.printStackTrace(); }
    return false;
}

// GET TODAY'S ATTENDANCE ID
public int getTodayAttendanceId(int empId, java.util.Date date) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT ATTENDANCEID FROM ATTENDANCE WHERE EMPID=? AND DATE=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ps.setDate(2, new java.sql.Date(date.getTime()));
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("ATTENDANCEID");
        }
    } catch (Exception e) { e.printStackTrace(); }
    return -1; // return -1 if not found
}

    public DefaultTableModel searchAttendance(int empId, String keyword) {
    DefaultTableModel model = new DefaultTableModel(
        new String[]{"Date", "Time In", "Time Out"}, 0);

    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT DATE, TIMEIN, TIMEOUT FROM ATTENDANCE " +
                     "WHERE EMPID=? AND (DATE LIKE ? OR CAST(EMPID AS CHAR) LIKE ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getDate("DATE"),
                rs.getString("TIMEIN"),
                rs.getString("TIMEOUT")
            });
        }
    } catch (Exception e) { e.printStackTrace(); }

    return model;
}


}

