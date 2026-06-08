import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DRIVER = "org.postgresql.Driver";
    private static final String URL    = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String USER   = "postgres";
    private static final String PASS   = "bao0327093784";

    static {
        try {
            Class.forName(DRIVER);
            System.out.println("✅ JDBC Driver loaded.");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy Driver: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}