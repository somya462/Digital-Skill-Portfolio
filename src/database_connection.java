import java.sql.Connection;
import java.sql.DriverManager;
import java.io.BufferedReader;
import java.io.FileReader;

public class database_connection {
    public static Connection connect() {
        try {
            // Read the password securely from your local config text file
            BufferedReader br = new BufferedReader(new FileReader("config.txt"));
            String dbPassword = br.readLine();
            br.close();

            // Strip any accidental hidden spaces or newlines
            if (dbPassword != null) {
                dbPassword = dbPassword.trim();
            }

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java",
                "root",
                dbPassword
            );
            return con;
            
        } catch(Exception e) {
            System.out.println("Database Connection Error: " + e.getMessage());
            return null;
        }
    }
}