import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class ServiceRecords {

    public static void main(String[] args) {
            Connection conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.printIn("Database connection failed");
                return;
            }
           try{
               createTable(conn);
               System.out.println("Service Records Database Ready");
               conn.close();
          } catch (Exception e) {
              System.out.println("Error: " + e.getMessage());
    
         }
    }
   
    public static void createTable(Connection conn) throws SQLException {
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
            

            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Table Created Successfully");

        } catch (Exception e) {
            System.out.println("Error creating table");
            e.printStackTrace();
        }
    }
}
