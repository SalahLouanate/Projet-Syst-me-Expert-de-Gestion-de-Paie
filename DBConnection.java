import java.sql.*;

public class DBConnection {
    private static Connection connection;
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_paie", "user", "pass");
        }
        return connection;
    }
}