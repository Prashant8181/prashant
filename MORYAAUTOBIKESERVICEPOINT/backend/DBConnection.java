import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://caboose.proxy.rlwy.net:38408/railway?useSSL=false&allowPublicKeyRetrieval=true";
            String user = "root";
            String password = "DB_password";

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to Cloud DB");

            return conn;

        } catch (Exception e) {
            System.out.println("Connection Failed");
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        getConnection();
    }
}