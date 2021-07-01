<<<<<<< HEAD
package SuperleagueCJG.Database.Test;

import SuperleagueCJG.Database.ConnectionFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionTest {
    public static void main(String[] args) throws SQLException {

        Connection connection = ConnectionFactory.getConnection();

        Statement stmt = connection.createStatement();
        String query = "SELECT * FROM Player";

        ResultSet result = stmt.executeQuery(query);

        while(result.next()){

            System.out.println(result.getString("name"));
        }


        connection.close();
    }

}
=======
package SuperleagueCJG.Database.Test;

import SuperleagueCJG.Database.ConnectionFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionTest {
    public static void main(String[] args) throws SQLException {

        Connection connection = ConnectionFactory.getConnection();

        Statement stmt = connection.createStatement();
        String query = "SELECT * FROM Team";

        ResultSet result = stmt.executeQuery(query);

        while(result.next()){

           System.out.println(result.getString("name"));
        }


        connection.close();
    }

}
>>>>>>> feat-003-Cristiano-Views3
