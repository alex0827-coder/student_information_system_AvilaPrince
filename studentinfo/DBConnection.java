/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // URL points to 'mydatabase' as seen in your MySQL screenshot
    private static final String URL = "jdbc:mysql://localhost:3306/mydatabase";
    private static final String USER = "root";
    private static final String PASSWORD = "alex0827"; 

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // This loads the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // This establishes the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found! Ensure the Connector/J JAR is added to Libraries.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed! Check if MySQL is running and your password is correct.");
            e.printStackTrace();
        }
        return connection;
    }
}