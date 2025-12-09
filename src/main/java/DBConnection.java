import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final String jdbcUrl = "jdbc:postgresql://localhost:5432/product_management_db";
    private final String username = "product_manager_user";
    private final String password = "123456";

    public Connection getDBConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL non trouvé", e);
        }

        return DriverManager.getConnection(jdbcUrl, username, password);
    }
}