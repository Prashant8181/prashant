import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Table_Demo {

    private static final String TABLE_NAME = "demo";

    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "name VARCHAR(100) NOT NULL, "
            + "mobile VARCHAR(15) NOT NULL, "
            + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";

    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.err.println("Database connection returned null.");
                return;
            }

            conn.setAutoCommit(false);

            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(CREATE_TABLE_SQL);
                conn.commit();
                System.out.println("Demo table ready.");

                logTableMetadata(conn, TABLE_NAME);
            } catch (SQLException e) {
                rollbackQuietly(conn);
                System.err.println("Error creating table '" + TABLE_NAME + "': " + e.getMessage());
                e.printStackTrace();
            }
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void logTableMetadata(Connection conn, String tableName) {
        try {
            DatabaseMetaData meta = conn.getMetaData();
            System.out.println("Connected to: " + meta.getDatabaseProductName()
                    + " " + meta.getDatabaseProductVersion());

            try (ResultSet columns = meta.getColumns(conn.getCatalog(), null, tableName, null)) {
                System.out.println("Columns in " + tableName + ":");
                while (columns.next()) {
                    String colName = columns.getString("COLUMN_NAME");
                    String colType = columns.getString("TYPE_NAME");
                    int size = columns.getInt("COLUMN_SIZE");
                    String nullable = columns.getString("IS_NULLABLE");
                    System.out.printf("  - %s (%s(%d), nullable=%s)%n",
                            colName, colType, size, nullable);
                }
            }
        } catch (SQLException e) {
            System.err.println("Could not read table metadata: " + e.getMessage());
        }
    }

    private static void rollbackQuietly(Connection conn) {
        try {
            conn.rollback();
            System.out.println("Transaction rolled back.");
        } catch (SQLException rollbackEx) {
            System.err.println("Rollback failed: " + rollbackEx.getMessage());
        }
    }
}
