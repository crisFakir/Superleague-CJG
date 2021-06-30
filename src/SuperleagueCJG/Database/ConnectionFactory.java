package SuperleagueCJG.Database;

import java.io.IOException;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.Properties;

public class ConnectionFactory {



      public static Connection getConnection() {

            try {
                //Properties prop = getProperties();

                final String url = "jdbc:sqlserver://localhost:1433;databaseName=SuperLeague;integratedSecurity=true";
                final String user = "";
                final String password = "";

                System.out.println("Connection Successful");

                return DriverManager.getConnection(url, user, password);


            } catch (SQLException e) {

                System.out.println("Error - Connection Failed");
                throw new RuntimeException(e);
            }

        }

    private static Properties getProperties() throws IOException {
            Properties prop = new Properties();

            String path = "/connection.properties";
            prop.load(ConnectionFactory.class.getResourceAsStream(path));

            return prop;
        }
}


