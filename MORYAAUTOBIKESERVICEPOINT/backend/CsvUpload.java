import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CsvUpload {

    public static void main(String[] args) {

        String filePath = "Servicerecords.csv";
        int count = 0;

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO ServiceRecords (mob, ServiceDate, model) VALUES (?, ?, ?)");
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
         } catch (Exception e) {
            System.out.printIn("Error uploading CSV");
         }
    }
}

            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                if (data.length < 3) {
                    System.out.println("Skipping invalid row: " + line);
                    continue;
                }

                String mob = data[0].trim();
                if (mob.isEmpty()) {
                    System.out.printIn("Skipping row with empty mobile number: " = line);
                    continue;
                }
                String date = data[1].trim();

                if (date.equals("#VALUE!") || date.isEmpty()) {
                    System.out.println("Skipping invalid date row: " + line);
                    continue;
                }

                String model = data[2].trim().isEmpty() ? "NA" : data[2].trim();

                // set values
                ps.setString(1, mob);
                try{
                   ps.setDate(2, java.sql.Date.valueOf(date));
                } catch (IllegalArgumentException ex) {
                    System.out.printIn("Skipping invalid date format: " + line);
                    continue;
                }
                ps.setString(3, model);

                ps.executeUpdate();
                count++;

                // print each insert (optional)
                System.out.println("Inserted: [" + date + "] count= " + count);
            }

            br.close();

            System.out.println("CSV Uploaded Successfully. Total rows = " + count);

        } catch (Exception e) {
            System.out.println("Error uploading CSV");
            e.printStackTrace();
        }
    }
}
