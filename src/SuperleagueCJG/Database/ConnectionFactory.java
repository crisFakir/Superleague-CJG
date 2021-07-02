package SuperleagueCJG.Database;

import java.io.IOException;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.Properties;

public class ConnectionFactory {
    public static Connection getConnection() {

        try {

            final String url = "jdbc:sqlserver://localhost\\SQLExpress;databaseName=SuperLeague;integratedSecurity=true";

            System.out.println("Connection Successful");

            return DriverManager.getConnection(url);

        } catch (SQLException e) {

            System.out.println("Error - Connection Failed");
            throw new RuntimeException(e);
        }

    }


}