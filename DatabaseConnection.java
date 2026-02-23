import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class DatabaseConnection {

    static final String URL = "jdbc:mysql://localhost:3306/fraud_simulation";
    static final String USER = "root";
    static final String PASSWORD = "srishakthi@16";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
