import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertDemo {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO demo (name, mobile) VALUES (?, ?)")
        ) {        

            ps.setString(1, "Prashant");
            ps.setString(2, "9876543210");

            ps.executeUpdate();

            System.out.println("Data Inserted Successfully");

        } catch (Exception e) {
            System.out.println("Error inserting data");
            e.printStackTrace();
        }
    }
}
