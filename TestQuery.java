import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestQuery {

    public static void main(String[] args) {
        String sql = "SELECT COUNT(*) AS cnt FROM complaints";

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                System.out.println("❌ Could not obtain a database connection. Check previous errors.");
                System.exit(1);
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    int count = rs.getInt("cnt");
                    System.out.println("Complaints table row count: " + count);
                } else {
                    System.out.println("No result returned from COUNT query.");
                }
            }

        } catch (SQLException e) {
            System.out.println("SQL error while querying complaints: " + e.getMessage());
            System.exit(1);
        }
    }
}
