package project;

import java.sql.Connection;
import java.sql.DriverManager;

public class CreateConnection {

    final private static String url =
        "jdbc:mysql://localhost:3306/employee";

    final private static String username = "root";

    final private static String password = System.getenv("DB_PASSWORD");


    private static Connection con;

    public static Connection createc() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database connected successfully!");

            return con;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}