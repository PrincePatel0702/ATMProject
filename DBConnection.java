import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection()
            throws SQLException {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");

        if (url == null || user == null || password == null) {
            throw new SQLException(
                "Database environment variables are missing"
            );
        }

        return DriverManager.getConnection(
            url, user, password
        );
    }
}
