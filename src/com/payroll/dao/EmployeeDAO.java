package com.payroll.dao;

import com.payroll.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {


    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = DatabaseConnection.getConnection();
           PreparedStatement statement = conn.prepareStatement(sql);
           ResultSet result = statement.executeQuery()) {
          while (result.next()) {
              Employee employee = new Employee(
                      result.getString("name"),
                      result.getString("department"),
                      result.getString("employment_type"),
                      result.getDouble("salary"));
              employees.add(employee);
          }
        }catch (SQLException e){
          e.printStackTrace();
        }
        return employees;
    }

    public void addEmployee(Employee employee) {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement statement = conn.prepareStatement(sql)){
            statement.setString(1,employee.getName());
            statement.setString(2,employee.getDepartment());
            statement.setString(3,employee.getEmployment_type());
            statement.setDouble(4,employee.getSalary());
            statement.executeUpdate();
            System.out.println("Successfully added employee " + employee.getName());
        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}
