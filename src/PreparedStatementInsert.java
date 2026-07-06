import java.sql.*;

public class PreparedStatementInsert {

    public static void main(String[] args) {

        try {

            String url = "jdbc:postgresql://localhost:5432/demo";
            String username = "postgres";
            String password = "amar7739";

            Connection con = DriverManager.getConnection(url, username, password);

            int id = 8;
            String name = "PIYUSH";

            String sql = "INSERT INTO student VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.setString(2, name);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Row Inserted Successfully.");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}