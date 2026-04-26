/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import models.User;
import utils.DBConnection;
import utils.Session;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserController {

    // LOGIN
    public boolean login(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM USERS WHERE USERNAME=? AND PASSWORD=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Session.setSession(rs.getInt("EMPID"), rs.getString("ROLE"));
                return true;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // ADD USER
    public boolean addUser(User user) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO USERS (EMPID,PASSWORD,FIRSTNAME,LASTNAME,ROLE,BIRTHDATE,CONTACTNO,SSS,TIN,PHILHEALTH,PAGIBIG) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, user.getEmpId());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName());
            ps.setString(4, user.getLastName());
            ps.setString(5, user.getRole());
            ps.setDate(6, new java.sql.Date(user.getBirthDate().getTime()));
            ps.setString(7, user.getContactNo());
            ps.setString(8, user.getSss());
            ps.setString(9, user.getTin());
            ps.setString(10, user.getPhilhealth());
            ps.setString(11, user.getPagibig());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // UPDATE USER
    public boolean updateUser(User user) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE USERS SET PASSWORD=?,FIRSTNAME=?,LASTNAME=?,ROLE=?,BIRTHDATE=?,CONTACTNO=?,SSS=?,TIN=?,PHILHEALTH=?,PAGIBIG=? WHERE EMPID=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getPassword());
            ps.setString(2, user.getFirstName());
            ps.setString(3, user.getLastName());
            ps.setString(4, user.getRole());
            ps.setDate(5, new java.sql.Date(user.getBirthDate().getTime()));
            ps.setString(6, user.getContactNo());
            ps.setString(7, user.getSss());
            ps.setString(8, user.getTin());
            ps.setString(9, user.getPhilhealth());
            ps.setString(10, user.getPagibig());
            ps.setInt(11, user.getEmpId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // DELETE USER
    public boolean deleteUser(int empId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM USERS WHERE EMPID=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, empId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // GET ALL USERS (for AdminDashboard)
    public DefaultTableModel getAllUsers() {
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"EMPID","FIRSTNAME","LASTNAME","ROLE","CONTACTNO","SSS","TIN","PHILHEALTH","PAGIBIG"}, 0);
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM USERS";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("EMPID"),
                    rs.getString("FIRSTNAME"),
                    rs.getString("LASTNAME"),
                    rs.getString("ROLE"),
                    rs.getString("CONTACTNO"),
                    rs.getString("SSS"),
                    rs.getString("TIN"),
                    rs.getString("PHILHEALTH"),
                    rs.getString("PAGIBIG")
                });
            }
        } catch (Exception e) { e.printStackTrace(); }
        return model;
    }
}

