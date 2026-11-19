import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {

    public static void main(String[] args) {

        try {
            // Step 1: Database details
            String url = "jdbc:postgresql://localhost:5432/demo";
            String username = "postgres_userid";
            String password = "Your_Password";

            // Step 2: Load Driver (Optional in modern JDBC)
            Class.forName("org.postgresql.Driver");

            // Step 3: Create Connection
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            // Step 4: Close Connection
            con.close();

            System.out.println("Connection Closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
