import java.sql.*;

public class Exercise31 {

    public static void main(String[] args)
            throws Exception {

        Connection con =
                DriverManager.getConnection(
                        "jdbc:sqlite:students.db");

        Statement st =
                con.createStatement();

        ResultSet rs =
                st.executeQuery(
                        "select * from students");

        while(rs.next()) {
            System.out.println(
                    rs.getInt(1)+" "
                    +rs.getString(2));
        }

        con.close();
    }
}