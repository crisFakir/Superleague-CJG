package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.CallUp;
import SuperleagueCJG.Models.Fixture;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CallUp_PlayerDAO {

    public void insert(int callUpNumber ) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT  INTO CallUp (number) VALUES (?);";


        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setInt(1, callUpNumber );

        stmt.execute();


        stmt.close();
        conn.close();
    }


}
