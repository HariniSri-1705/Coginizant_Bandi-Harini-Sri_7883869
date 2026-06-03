import java.sql.*;

public class Exercise33 {

    public static void main(String[] args)
            throws Exception {

        Connection con =
                DriverManager.getConnection(
                        "jdbc:sqlite:bank.db");

        try {

            con.setAutoCommit(false);

            Statement st =
                    con.createStatement();

            st.executeUpdate(
                    "update accounts set balance=balance-100 where id=1");

            st.executeUpdate(
                    "update accounts set balance=balance+100 where id=2");

            con.commit();

        } catch(Exception e) {

            con.rollback();
        }

        con.close();
    }
}