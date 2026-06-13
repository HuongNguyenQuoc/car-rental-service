
import java.sql.*;

public class DBConnection {
    private static final String url = "jdbc:sqlserver://LAPTOP-RB991VVC:1433;databaseName=CarRentalDB;encrypt=true;trustServerCertificate=true;";
    private static final String username = "sa";
    private static final String password = "huong123";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}