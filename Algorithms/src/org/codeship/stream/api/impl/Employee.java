package org.codeship.stream.api.impl;

public class Employee {

    private int empId;
    private String name;
    private String email;
    private String gender;
    private String deptName;
    private String designation;
    private double salary;

    public Employee(int empId, String name, String email,
                    String gender, String deptName,
                    String designation, double salary) {

        this.empId = empId;
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.deptName = deptName;
        this.designation = designation;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", deptName='" + deptName + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                '}';
    }
}
