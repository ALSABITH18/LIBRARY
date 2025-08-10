package Library;

import java.sql.*;

public class DBconnection { 
	 private static final String URL = "jdbc:mysql://localhost:3306/library_db"; // replace librarydb with your DB name
	    private static final String USER = "root"; // your MySQL username
	    private static final String PASSWORD = "STrOMO@987"; // your MySQL password

	    static {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	        } catch (ClassNotFoundException e) {
	            throw new RuntimeException("MySQL JDBC driver not found", e);
	        }
	    }

	    public static Connection getConnection() {
	        try {
	            return DriverManager.getConnection(URL, USER, PASSWORD);
	        } catch (SQLException e) {
	            e.printStackTrace();
	            throw new RuntimeException("Unable to connect to DB", e);
	        }
	    }
}