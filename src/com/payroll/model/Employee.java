package com.payroll.model;

import com.payroll.dao.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Employee {

    private String name;
    private String department;
    private double salary;
    private String employment_type;

    public Employee(String name, String department, String employmentType, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.employment_type = employmentType;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public double getSalary() {
        return salary;
    }
    public String getEmployment_type() {
        return employment_type;
    }

}
