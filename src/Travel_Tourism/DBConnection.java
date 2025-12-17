package Travel_Tourism;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/travel_tourism";
    private static final String USER = "root"; // your MySQL username
    private static final String PASSWORD = "Root"; // your MySQL password

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // load driver
            con = DriverManager.getConnection(URL, USER, PASSWORD); // connect
        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return con;
    }
}

