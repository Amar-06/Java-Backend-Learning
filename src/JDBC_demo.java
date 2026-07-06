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
        System.out.println("Connection Stablished");

       /* String sql="select * from student";
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(sql);
        while(rs.next()) {
            System.out.print("Sid: "+rs.getInt("id"));
            String name = rs.getString("name");
            System.out.println("   Name 0f student: " + name);
        }
        //to add
       // sql="insert into student values(5,'Rohan')";
       // boolean status =st.execute(sql);

        // to update
       // sql="update student set name='rahan' where id=5";
       // st.execute(sql);

        // simarly for delete only update the delete operation these are curd operation :create update read delete
        */
        //Prepared statment
        int id=7;
        String name ="Rohan";
        String sql="insert into student values(?,?)";
        PreparedStatement st = con.prepareStatement(sql);

        st.setInt(1, id);
        st.setString(2, name);

        int rows = st.executeUpdate();

        System.out.println(rows + " row inserted.");
        con.close();
        System.out.println("Connetion closed");
    }
}
