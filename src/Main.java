import com.payroll.dao.DatabaseConnection;
import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      EmployeeDAO employeeDAO = new EmployeeDAO();

      while (true) {
          System.out.println("\n=== Employee Payroll System ===");
          System.out.println("1. Add Employee");
          System.out.println("2. Update Employee");
          System.out.println("3. Delete Employee");
          System.out.println("4. View All Employee");
          System.out.println("5. View A Employee Details");
          System.out.println("6. Exit");
          System.out.println("Choose an option: ");
          int choice = input.nextInt();
          input.nextLine();
          switch (choice) {
              case 1:
                  System.out.println("Enter Employee Name: ");
                  String name = input.nextLine();


                  System.out.println("Enter Employment Type(e.g Contract, Part-Time, etc): ");
                  String employment_type = input.nextLine();

                  System.out.println("Enter Employee Department: ");
                  String department = input.nextLine();
                  System.out.println("Enter Salary: ");
                  double salary = input.nextDouble();

                  if(name.isEmpty() || salary<0 || employment_type.isEmpty() || department.isEmpty()){
                      System.out.println("Invalid Input");

                  }
                  Employee employee = new Employee(name,department,employment_type,salary);
                  employeeDAO.addEmployee(employee);
                  break;
          }
      }
    }
}


