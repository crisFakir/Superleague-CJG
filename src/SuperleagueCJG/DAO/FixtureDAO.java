package SuperleagueCJG.DAO;
import SuperleagueCJG.Models.Fixture;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class FixtureDAO {
//    public void insert(Fixture fixture) throws SQLException {
//
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        String query = "INSERT INTO Fixture VALUES ( ?, ?)";
//
//
//
//        ArrayList<FixtureDAO> fixtures = client.getAddresses();
//
//        for (Fixture fixture: fixtures) {
//            PreparedStatement stmt = conn.prepareStatement(query);
//
//            stmt.setString(1, fixture.getTeams() );
//            stmt.setString(2, fixture.getMatches());
//
//            stmt.execute();
//        }
//
//
//        conn.close();
//    }
//
//    public List<Fixture> read(String nif) throws SQLException {
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        Statement stmt = conn.createStatement();
//        List<Fixture> fixtures = new ArrayList();
//
//
//
//        String query = "SELECT  \n" +
//                "\t*\n" +
//                "FROM Client \n" +
//                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;
//
//
//        ResultSet result = stmt.executeQuery(query);
//
//        while (result.next()) {
//
//            fixtures.add(new Fixture(
//                    result.getString("teams"),
//                    result.getString("matches")
//            ));
//
//
//        }
//
//        stmt.close();
//        conn.close();
//
//        return fixtures;
//
//    }
//
//    public void filter()  {
//
//    }
//
//    public void update()  {
//    }
}

