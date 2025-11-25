package HotelManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConstantClass {
    static Connection getConnection() {
        final String URL = "jdbc:mysql://localhost:3306/hotelmanagement";
        final String USER = "root";
        final String PASSWORD = "root";
        try {
            return DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}

