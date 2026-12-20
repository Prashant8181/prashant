import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://caboose.proxy.rlwy.net:38408/railway?useSSl=false&allowPublicKeyRetrieval=true";

    public static Connection getConnection() {
            String url = System.getenv().getOrDefault("DB_URL",DEFAULT_URL);
            String user =System.getenv().getOrDefault("DB_USER","root");
            String password = System.getenv().getOrDefault("DB_password","");
            try {
                Class.Forname("com.mysql.cj.jdbc.Driver");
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
