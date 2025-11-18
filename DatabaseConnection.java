import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseConnection {

    // ✅ Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/complaint_system";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "2007"; // <-- your MySQL root password

    // ✅ Method to establish connection
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            System.out.println("✅ Database Connected Successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found. Please add Connector/J to classpath!");
        } catch (SQLException e) {
            System.out.println("❌ Database Connection Failed: " + e.getMessage());
        }

        return conn;
    }

    // ✅ Optional: method to close connection safely
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("🔒 Database Connection Closed.");
            } catch (SQLException e) {
                System.out.println("⚠ Error closing connection: " + e.getMessage());
            }
        }
    }

    // Test the connection
    public static void main(String[] args) {
        Connection testConn = getConnection();
        closeConnection(testConn);
    }

    // Insert a complaint into the complaints table
    public static boolean insertComplaint(String name, String email, String phone,
                                          String category, String priority, String details) {
        String sql = "INSERT INTO complaints (name, email, phone, category, priority, details) VALUES (?,?,?,?,?,?)";
        Connection conn = getConnection();

        if (conn == null) {
            System.out.println("❌ No DB connection available for insert. Check that Connector/J is on the classpath and the DB is reachable.");
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, category);
            ps.setString(5, priority);
            ps.setString(6, details);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Insert failed: " + e.getMessage());
            return false;
        } finally {
            closeConnection(conn);
        }
    }
}
