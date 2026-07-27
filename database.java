import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database{
    private static final String URL = "jdbc:mysql://localhost:3306/nusantara_cyber";
    private static final String USER = "root"; // Sesuaikan dengan user MySQL Anda
    private static final String PASS = "";     // Sesuaikan dengan password MySQL Anda

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}