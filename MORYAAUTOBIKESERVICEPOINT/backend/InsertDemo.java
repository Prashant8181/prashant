import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertDemo {

    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO demo (name, mobile) VALUES (?, ?)")
        ) {        

            String name = "Prashant";
            String mobile = "9876543210";
            if (name.isBlank() || mobile.isBlank()) {
                throw new IllegalArgumentException("Name and mobile must not be blank");
            }
            ps.setString(1, name);
            ps.setString(2, mobile);    

            ps.executeUpdate();

            System.out.println("Data Inserted Successfully");

        } catch (Exception e) {
            System.out.println("Error inserting data");
            e.printStackTrace();
        }
    }
}
