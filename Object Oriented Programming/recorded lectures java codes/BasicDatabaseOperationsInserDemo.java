
import java.sql.*;

public class BasicDatabaseOperationsInsertDemo {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb",
                "root",
                "password"
            );

            String query = "INSERT INTO student VALUES (101, 'Rahul')";

            Statement stmt = con.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Record Inserted");

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
