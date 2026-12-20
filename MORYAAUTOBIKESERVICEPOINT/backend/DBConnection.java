import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String DEFAULT_URL =
            "jdbc:mysql://caboose.proxy.rlwy.net:38408/railway?useSSl=false&allowPublicKeyRetrieval=true";

    public static Connection getConnection() {
            String url = System.getenv().getOrDefault("DB_URL",DEFAULT_URL);
            String user =System.getenv().getOrDefault("DB_USER","root");
            String password = System.getenv().getOrDefault("DB_password","");
             if (url.isBlank() || user.isBlank() || password.isBlank()) {
                 System.out.printIn("Missing database configuration");
                 return null;
             }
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

   private DBConnection() {
    }

    public static boolean isValid(Connection conn) {
        try {
            return conn != null && !conn.isClosed() && conn.isValid(2);
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (isValid(conn)) {
                System.out.println("Connection verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        
   
