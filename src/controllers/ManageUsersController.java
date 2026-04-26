/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import models.User;
import utils.DBConnection;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.List;
import java.util.ArrayList;



public class ManageUsersController {
    
        

    // ADD USER
    public boolean addUser(User user) {
    try (Connection conn = DBConnection.getConnection()) {

        // ✅ Confirmation dialog
        int choice = JOptionPane.showConfirmDialog(null,
                "Do you want to proceed to add this account?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) return false;

        // ✅ Validate contact number (digits only)
        if (!user.getContactNo().matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Contact number must contain only digits.");
            return false;
        }

        // ✅ Validate age (must be at least 19 years old)
        LocalDate birthdate = user.getBirthDate().toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        if (Period.between(birthdate, LocalDate.now()).getYears() < 19) {
            JOptionPane.showMessageDialog(null, "Employee must be at least 19 years old.");
            return false;
        }
        
        if (!isValidPassword(user.getPassword())) {
    JOptionPane.showMessageDialog(null,
        "Password must be at least 8 characters, include 1 uppercase, and 1 special character.");
    return false;
        }

        // ✅ Prevent duplication (same lastname, firstname, birthdate)
        String sqlCheck = "SELECT * FROM USERS WHERE LASTNAME=? AND FIRSTNAME=? AND BIRTHDATE=?";
        PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
        psCheck.setString(1, user.getLastName());
        psCheck.setString(2, user.getFirstName());
        psCheck.setDate(3, java.sql.Date.valueOf(birthdate));
        ResultSet rsCheck = psCheck.executeQuery();
        if (rsCheck.next()) {
            JOptionPane.showMessageDialog(null, "Account duplication not allowed. Employee already exists.");
            return false;
        }

        // ✅ Insert user (USERNAME = EMPID)
        String sql = "INSERT INTO USERS (EMPID, PASSWORD, FIRSTNAME, LASTNAME, ROLE, BIRTHDATE, CONTACTNO, SSS, TIN, PHILHEALTH, PAGIBIG, USERNAME) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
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
        ps.setString(12, String.valueOf(user.getEmpId())); // USERNAME = EMPID

        boolean success = ps.executeUpdate() > 0;
        if (success) {
            JOptionPane.showMessageDialog(null, "User added successfully!");
        }
        return success;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

    
    public void updateMaritalStatus(int empId, String newStatus) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "UPDATE USERS SET MARITALSTATUS=? WHERE EMPID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, newStatus);
        ps.setInt(2, empId);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    
    public User login(int empId, String password) {
        
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM USERS WHERE EMPID=? AND PASSWORD=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            User user = new User();
            user.setEmpId(rs.getInt("EMPID"));
            user.setFirstName(rs.getString("FIRSTNAME"));
            user.setLastName(rs.getString("LASTNAME"));
            user.setRole(rs.getString("ROLE"));
            return user;
        }
    } catch (Exception e) { e.printStackTrace(); }
    return null;
}

    // UPDATE USER
            // UPDATE USER
public boolean updateUser(User user) {
    try (Connection conn = DBConnection.getConnection()) {

        // ✅ Confirmation dialog
        int choice = JOptionPane.showConfirmDialog(null,
            "Do you want to proceed to update this account?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) return false;

        // ✅ Contact number validation
        if (!user.getContactNo().matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Contact number must contain only digits.");
            return false;
        }

        // ✅ Age validation (must be at least 19 years old)
        LocalDate birthdate = user.getBirthDate().toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        if (Period.between(birthdate, LocalDate.now()).getYears() < 19) {
            JOptionPane.showMessageDialog(null, "Employee must be at least 19 years old.");
            return false;
        }

        // ✅ Password validation
        if (!isValidPassword(user.getPassword())) {
            JOptionPane.showMessageDialog(null,
                "Password must be at least 8 characters, include 1 uppercase, and 1 special character.");
            return false;
        }

        // ✅ Prevent duplication (same lastname, firstname, birthdate, excluding current EMPID)
        String sqlCheck = "SELECT * FROM USERS WHERE LASTNAME=? AND FIRSTNAME=? AND BIRTHDATE=? AND EMPID<>?";
        PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
        psCheck.setString(1, user.getLastName());
        psCheck.setString(2, user.getFirstName());
        psCheck.setDate(3, java.sql.Date.valueOf(birthdate));
        psCheck.setInt(4, user.getEmpId());
        ResultSet rsCheck = psCheck.executeQuery();
        if (rsCheck.next()) {
            JOptionPane.showMessageDialog(null, "Account duplication not allowed. Employee already exists.");
            return false;
        }

        // ✅ Update user record
        String sql = "UPDATE USERS SET LASTNAME=?, FIRSTNAME=?, MIDDLENAME=?, MARITALSTATUS=?, CONTACTNO=?, BIRTHDATE=?, " +
                     "SSS=?, PHILHEALTH=?, TIN=?, PAGIBIG=?, ROLE=?, PASSWORD=? WHERE EMPID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, user.getLastName());
        ps.setString(2, user.getFirstName());
        ps.setString(3, user.getMiddleName());
        ps.setString(4, user.getMaritalStatus());
        ps.setString(5, user.getContactNo());
        ps.setDate(6, new java.sql.Date(user.getBirthDate().getTime()));
        ps.setString(7, user.getSss());
        ps.setString(8, user.getPhilhealth());
        ps.setString(9, user.getTin());
        ps.setString(10, user.getPagibig());
        ps.setString(11, user.getRole());
        ps.setString(12, user.getPassword());
        ps.setInt(13, user.getEmpId());

        boolean success = ps.executeUpdate() > 0;
        return success;

    } catch (Exception e) {
        e.printStackTrace();
    }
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

    // GET ALL USERS (for AdminDashboard or ManageUsers frame)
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
    
    
public void updatePassword(int empId, String newPassword) { 

}

public List<User> findAllUsers() {
    List<User> users = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM USERS";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            User u = new User();
            u.setEmpId(rs.getInt("EMPID"));
            u.setFirstName(rs.getString("FIRSTNAME"));
            u.setLastName(rs.getString("LASTNAME"));
            u.setMiddleName(rs.getString("MIDDLENAME"));
            u.setBirthDate(rs.getDate("BIRTHDATE"));
            u.setContactNo(rs.getString("CONTACTNO"));
            u.setMaritalStatus(rs.getString("MARITALSTATUS"));
            u.setPassword(rs.getString("PASSWORD"));
            u.setRole(rs.getString("ROLE"));
            u.setPagibig(rs.getString("PAGIBIG"));
            u.setSss(rs.getString("SSS"));
            u.setPhilhealth(rs.getString("PHILHEALTH"));
            u.setTin(rs.getString("TIN"));
            users.add(u);
        }
    } catch (Exception e) { e.printStackTrace(); }
    return users;
}
            
                // ✅ Password validation: min 8 chars, 1 uppercase, 1 special character
private boolean isValidPassword(String password) {
    String regex = "^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/]).{8,}$";
    return password != null && password.matches(regex);
}

public List<User> searchUsers(String keyword) {
    List<User> users = new ArrayList<>();
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM USERS WHERE CAST(EMPID AS CHAR) LIKE ? OR FIRSTNAME LIKE ? OR LASTNAME LIKE ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User u = new User();
            u.setEmpId(rs.getInt("EMPID"));
            u.setFirstName(rs.getString("FIRSTNAME"));
            u.setLastName(rs.getString("LASTNAME"));
            u.setMiddleName(rs.getString("MIDDLENAME"));
            u.setBirthDate(rs.getDate("BIRTHDATE"));
            u.setContactNo(rs.getString("CONTACTNO"));
            u.setMaritalStatus(rs.getString("MARITALSTATUS"));
            u.setPassword(rs.getString("PASSWORD"));
            u.setRole(rs.getString("ROLE"));
            u.setSss(rs.getString("SSS"));
            u.setPagibig(rs.getString("PAGIBIG"));
            u.setPhilhealth(rs.getString("PHILHEALTH"));
            u.setTin(rs.getString("TIN"));
            users.add(u);
        }
    } catch (Exception e) { e.printStackTrace(); }
    return users;
}




    
    // FIND USER BY ID
public User findUserById(int empId) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT * FROM USERS WHERE EMPID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, empId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            User user = new User();
            user.setEmpId(rs.getInt("EMPID"));
            user.setFirstName(rs.getString("FIRSTNAME"));
            user.setLastName(rs.getString("LASTNAME"));
            user.setRole(rs.getString("ROLE"));
            user.setMiddleName(rs.getString("MIDDLENAME"));
            user.setMaritalStatus(rs.getString("MARITALSTATUS"));
            user.setUsername(rs.getString("USERNAME"));
            user.setDateCreated(rs.getDate("DATECREATED"));

            // add other fields if needed
            return user;
        }
    } catch (Exception e) { e.printStackTrace(); }
    return null;
}

        

}

