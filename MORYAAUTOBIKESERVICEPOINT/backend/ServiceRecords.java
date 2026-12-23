import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ServiceRecords {

    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("Database connection failed");
            return;
        }
       try {
            createTable(conn);
            System.out.println("Service Records Database Ready");

            conn.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void createTable(Connection conn)
            throws SQLException {

        String query = "CREATE TABLE IF NOT EXISTS ServiceRecords (" +
                "RowNo INT AUTO_INCREMENT PRIMARY KEY, " +
                "Name VARCHAR(100) NULL, " +
                "Mob VARCHAR(15) NULL, " +
                "VehicleNo VARCHAR(20) NOT NULL, " +
                "Model VARCHAR(50) NOT NULL, " +
                "RunningKM INT NULL, " +
                "NextDueKM INT NULL, " +
                "ServiceDate DATE, " +
                "NextServiceDate DATE, " +
                "InvoiceNo VARCHAR(20) UNIQUE)";

        Statement stmt = conn.createStatement();

        stmt.executeUpdate(query);
        stmt.close();

        System.out.println("Table Created Successfully");
    }

    public static void insertRecord(
            Connection conn,
            String name,
            String mob,
            String vehicleNo,
            String model,
            int runningKM,
            int nextDueKM) throws SQLException {

        String query = "INSERT INTO ServiceRecords " +
                "(Name, Mob, VehicleNo, Model, RunningKM, NextDueKM) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, name);
        ps.setString(2, mob);
        ps.setString(3, vehicleNo);
        ps.setString(4, model);
        ps.setInt(5, runningKM);
        ps.setInt(6, nextDueKM);

        ps.executeUpdate();
        ps.close();

        System.out.println("Service Record Added Successfully");
    }

    public static void displayRecords(Connection conn)
            throws SQLException {

        String query = "SELECT * FROM ServiceRecords";

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {

            System.out.println("Row No: " + rs.getInt("RowNo"));
            System.out.println("Customer: " + rs.getString("Name"));
            System.out.println("Mobile: " + rs.getString("Mob"));
            System.out.println("Vehicle: " + rs.getString("VehicleNo"));
            System.out.println("Model: " + rs.getString("Model"));
            System.out.println("Running KM: " + rs.getInt("RunningKM"));
            System.out.println("Next Due KM: " + rs.getInt("NextDueKM"));

            System.out.println("--------------------------");
        }

        rs.close();
        stmt.close();
    }

    public static void updateRecord(
            Connection conn,
            int rowNo,
            int nextDueKM) throws SQLException {

        String query = "UPDATE ServiceRecords " +
                "SET NextDueKM = ? WHERE RowNo = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1, nextDueKM);
        ps.setInt(2, rowNo);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Service Record Updated Successfully");
        } else {
            System.out.println("Record Not Found");
        }

        ps.close();
    }

    public static void deleteRecord(
            Connection conn,
            int rowNo) throws SQLException {

        String query = "DELETE FROM ServiceRecords WHERE RowNo = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1, rowNo);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Record Deleted Successfully");
        } else {
            System.out.println("Record Not Found");
        }

        ps.close();
    }
}
