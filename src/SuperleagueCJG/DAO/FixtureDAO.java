package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.Fixture;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class FixtureDAO {
    public void insert(Fixture fixture) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT  INTO Fixture (number) VALUES (?);";


        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setInt(1, fixture.getNumber());

        stmt.execute();


        stmt.close();
        conn.close();
    }

    public Fixture read(int fixtureId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "SELECT  * FROM Fixture WHERE id = " + fixtureId + ";";

        Statement  stmt = conn.createStatement();
        Fixture fixture = new Fixture();


        ResultSet result = stmt.executeQuery(query);

        while (result.next()){
            fixture.setNumber(result.getInt("number"));
        }

        stmt.close();
        conn.close();

        return fixture;

    }

    public List<Fixture> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Fixture> fixtures = new ArrayList();



        String query = "SELECT  * FROM Fixture  ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {
            fixtures.add(new Fixture(result.getInt("id"),result.getInt("number")));

        }

        stmt.close();
        conn.close();

        return fixtures;

    }

}

