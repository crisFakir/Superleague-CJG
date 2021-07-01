package SuperleagueCJG.DAO;

//import SuperleagueCJG.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class    TeamDAO {
//
//    public void insert(Team team) throws SQLException {
//
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        String query = "INSERT INTO Team VALUES ( ?, ?, ?, ?, ?, ?)";
//
//
//
//        ArrayList<Team> addresses = client.getAddresses();
//
//        for (Team team: teams) {
//            PreparedStatement stmt = conn.prepareStatement(query);
//
//            stmt.setInt(1, team.getId() );
//            stmt.setInt(2, team.getName());
//            stmt.setString(3, team.getSquad());
//            stmt.setString(4, team.getStadium());
//            stmt.setString(5, team.getManager());
//            stmt.setString(6, team.getLeaguePosition());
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
//    public List<Team> read(String nif) throws SQLException {
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        Statement stmt = conn.createStatement();
//        List<Team> teams = new ArrayList();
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
//            teams.add(new Team(
//                    result.getInt("id"),
//                    result.getString("name"),
//                    result.getString("squad"),
//                    result.getString("stadium") ,
//                    result.getString("manager")
//                    result.getString("league_position.")
//            ));
//
//
//        }
//
//        stmt.close();
//        conn.close();
//
//        return teams;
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
