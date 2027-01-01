import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDemo {

    private static final String INSERT_SQL =
            "INSERT INTO demo (name, mobile) VALUES (?, ?)";

    public static void main(String[] args) {
        String name = "Prashant";
        String mobile = "9876543210";

        try {
            validateCustomer(name, mobile);
            int rowsAffected = insertDemoRecord(name, mobile);
            System.out.println("Data inserted successfully. Rows affected: " + rowsAffected);
        } catch (IllegalArgumentException e) {
            System.err.println("Validation failed: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error inserting data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void validateCustomer(String name, String mobile) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (mobile == null || !mobile.matches("\\d{10}")) {
            throw new IllegalArgumentException("Mobile must be a 10-digit number.");
        }
    }

    private static int insertDemoRecord(String name, String mobile) throws SQLException {
        String normalizedName = name.trim();
        String normalizedMobile = mobile.trim();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setString(1, normalizedName);
            ps.setString(2, normalizedMobile);
            return ps.executeUpdate();
        }
    }
}
