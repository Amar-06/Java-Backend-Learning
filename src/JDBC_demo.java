import java.sql.*;
public class JDBC_demo {
    public static void main (String args[])throws Exception{
        /* steps for jdbc
        1. import packages
        2. load and register
        3. create connection
        4. create statement
        5. execute statement
        6. proccess the result
        7, close
         */
        String url= "jdbc:postgresql://localhost:5432/demo";
        String uname="postgres";
        String pass="amar7739";

        Class.forName("org.postgresql.Driver");  ///load and resgister :this part is optional
        Connection con=DriverManager.getConnection(url,uname,pass);
        System.out.println("Hello");
    }
}
