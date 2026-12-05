package project;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = CreateConnection.createc();

        if (con != null) {
            System.out.println("JDBC connection established!");
        } else {
            System.out.println("Database connection failed!");
        }
    }
}