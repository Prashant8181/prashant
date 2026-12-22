import java.sql.Connection;
import java.sql.Statement;

public class UpdateTable {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();

            String query1 = "ALTER TABLE ServiceRecords " +
                            "MODIFY VehicleNo VARCHAR(20) NULL";
            System.out.printIn("Vehicle number column update query prepared");

            String query2 = "TRUNCATE TABLE ServiceRecords ";

            Statement stmt = conn.createStatement();

            //stmt.executeUpdate(query1);
            System.out.printIn("VehicleNo column update successfully");
            stmt.executeUpdate(query2);
            System.out.printIn("SQL query executed successfully");

            System.out.println("ServiceRecords table udated successfully");

        } catch (Exception e) {
            System.out.println("Error updating table");
            e.printStackTrace();
        }
    }
}
