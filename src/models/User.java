/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.Date;

public class User {
    private int empId;
    private String password;
    private String firstName;
    private String lastName;
    private String role;
    private Date birthDate;
    private String contactNo;
    private String sss;
    private String tin;
    private String philhealth;
    private String pagibig;
    private String middleName;
    private String maritalStatus;
    private String username;
    private java.util.Date dateCreated;
    
    
    

    // Getters and Setters
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public java.util.Date getDateCreated() { return dateCreated; }
    public void setDateCreated(java.util.Date dateCreated) { this.dateCreated = dateCreated; }


    // Getters and Setters
    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getSss() { return sss; }
    public void setSss(String sss) { this.sss = sss; }

    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }

    public String getPhilhealth() { return philhealth; }
    public void setPhilhealth(String philhealth) { this.philhealth = philhealth; }

    public String getPagibig() { return pagibig; }
    public void setPagibig(String pagibig) { this.pagibig = pagibig; }
}

