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
        String query = "SELECT * FROM SuperLeague.dbo.Address;";

        ResultSet result = stmt.executeQuery(query);

        while(result.next()){

            System.out.println(result.getString("address"));
        }


        connection.close();
    }

}
