import java.sql.*;

public class StatementSelect {

    public static void main(String[] args) {

        try {

            String url = "jdbc:postgresql://localhost:5432/demo";
            String username = "postgres";
            String password = "amar7739";

            Connection con = DriverManager.getConnection(url, username, password);

            // SQL Query
            String sql = "SELECT * FROM student";

            // Create Statement
            Statement st = con.createStatement();

            // Execute Query
            ResultSet rs = st.executeQuery(sql);

            System.out.println("Student Details");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " "
                                + rs.getString("name"));

            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}