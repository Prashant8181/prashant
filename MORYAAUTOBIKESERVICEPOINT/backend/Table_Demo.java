import java.sql.Connection;
import java.sql.Statement;

public class Table_Demo {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();
            System.out.printIn("Database Connected Successfully");

            String query = "CREATE TABLEb IF NOT EXISTS demo (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "mobile VARCHAR(15))";

            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Demo Table Created");

        } catch (Exception e) {
            System.out.println("Error creating table");
            e.printStackTrace();
        }
    }
}import java.sql.Connection;
import java.sql.Statement;

public class Table_Demo {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();

            String query = "CREATE TABLE demo (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "mobile VARCHAR(15))";

            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Demo Table Created");

        } catch (Exception e) {
            System.out.println("Error creating table");
            e.printStackTrace();
        }
    }
}
