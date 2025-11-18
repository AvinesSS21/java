public class InsertTest {
    public static void main(String[] args) {
        boolean ok = DatabaseConnection.insertComplaint(
            "Test User", "test@example.com", "1234567890", "Other", "Low", "Inserted by InsertTest"
        );

        if (ok) {
            System.out.println("InsertTest: row inserted successfully.");
        } else {
            System.out.println("InsertTest: insert failed.");
        }
    }
}
