/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Obaidullah
 */
public class JDBC_Connection {
  private static final String DB_URL = "jdbc:mysql://localhost:3306/cafe_management_db";
  private static final String USER_NAME = "root";
  private static final String PASSWORD = "";
  
  public static Connection getDatabaseConnection() throws SQLException
  {
      Connection link = DriverManager.getConnection(DB_URL, USER_NAME, PASSWORD);
      if(link != null)
      {
          System.out.println("Connected Successfully...!");
      }
      
      return link;
  }
  
  public static void main(String[] args) throws SQLException
  {
      JDBC_Connection.getDatabaseConnection();
  }
}
