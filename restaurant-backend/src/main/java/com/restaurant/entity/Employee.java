package com.restaurant.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @Column(name = "EmployeeID", length = 8)
    private String employeeId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "Position", length = 20)
    private String role;
    
    @Column(name = "password")
    private String password;
    
    @Column(name = "Gender", length = 2)
    private String gender;
    
    @Column(name = "Age")
    private Integer age;

    public Employee() {}

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
