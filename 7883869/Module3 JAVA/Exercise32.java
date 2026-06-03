import java.sql.*;

public class Exercise32{

    public static void main(String[] args)
            throws Exception {

        Connection con =
                DriverManager.getConnection(
                        "jdbc:sqlite:students.db");

        PreparedStatement ps =
                con.prepareStatement(
                        "insert into students(name) values(?)");

        ps.setString(1,"John");
        ps.executeUpdate();

        con.close();
    }
}