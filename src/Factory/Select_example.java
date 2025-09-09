package Factory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Select_example {
  public static void main(String[] args) throws Exception {
    // Get connection from DBConn class
    Connection con = DBConn.getConn();
    Statement stmt = con.createStatement();


    // Execute SELECT query
    ResultSet rs = stmt.executeQuery("SELECT * FROM emp");

    // Display column headers
    System.out.println("ID\tName\t\tDepartment\tSalary");
    System.out.println("----------------------------------------------");
    // Loop through the ResultSet and print each record
    while (rs.next()) {
      String empid = rs.getString("empid"); // 'id' is empid
      String emp_name = rs.getString("emp_name");
      String department = rs.getString("department");
      double salary = rs.getDouble("salary");
      System.out.println(empid + "\t" + emp_name + "\t\t" + department + "\t\t" + salary);
    }


    // Close resources
    rs.close();
    stmt.close();
    con.close();
  }
}