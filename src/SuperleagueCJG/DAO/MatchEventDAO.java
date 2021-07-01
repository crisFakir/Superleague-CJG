package SuperleagueCJG.DAO;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchEventDAO {
//
//    public void insert(MatchEvent matchEvent) throws SQLException {
//
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        String query = "INSERT INTO MatchEvent VALUES ( ?, ?, ?)";
//
//
//
//        ArrayList<MatchEvent> matchEvents = client.getAddresses();
//
//        for (MatchEvent matchEvent: matchEvents) {
//            PreparedStatement stmt = conn.prepareStatement(query);
//
//            stmt.setInt(1, matchEvent.getId() );
//            stmt.setString(2, matchEvent.getPlayer());
//            stmt.setString(3, matchEvent.getType());
//
//            stmt.execute();
//        }
//
//
//        conn.close();
//    }
//
//
//
//    public List<MatchEvent> read(String nif) throws SQLException {
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        Statement stmt = conn.createStatement();
//        List<MatchEvent> matchEvents = new ArrayList();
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
//            matchEvents.add(new MatchEvent(
//                    result.getInt("id"),
//                    result.getString("player"),
//                    result.getString("type")
//            ));
//
//        }
//
//        stmt.close();
//        conn.close();
//
//        return matchEvents;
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
