package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.ConnectionFactory;

import SuperleagueCJG.Models.Match;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {
//    public List<Match> insert(Match match) throws SQLException {
//
//
//        Connection conn = ConnectionFactory.getConnection();
//
//        String query = "INSERT INTO Match VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";



//            PreparedStatement stmt = conn.prepareStatement(query);

////            stmt.setInt(1, match.getId());
//            stmt.setInt(2, match.getDate());
//            stmt.setString(3, match.getTime());
//            stmt.setString(4, match.getStadium());
//            stmt.setString(5, match.getHostTeam());
//            stmt.setString(6, match.getAwayTeam());
//            stmt.setInt(7, match.getCard());
//            stmt.setInt(8, match.getSubstitutions());
//            stmt.setInt(9, match.getDisallowedGoals());
//            stmt.setString(10, match.getHalfTimeResult());
//            stmt.setString(11, match.getFullTimeResult());
//            stmt.setString(12, match.getState());
//            stmt.setInt(13, match.getEvents();

//
//            stmt.execute();
//
//
//
//        conn.close();

//        public List<Match> read (String nif) throws SQLException {
//
//            Connection conn = ConnectionFactory.getConnection();
//
//            Statement stmt = conn.createStatement();
//            List<Match> matches = new ArrayList();
//
//
//            String query = "SELECT  \n" +
//                    "\t*\n" +
//                    "FROM Client \n" +
//                    " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';";
//
//
//            ResultSet result = stmt.executeQuery(query);
//
//            while (result.next()) {
//
//                matches.add(new Match(
//                        result.getInt("id"),
//                        result.getString("date"),
//                        result.getString("time"),
//                        result.getString("stadium"),
//                        result.getString("host_team"),
//                        result.getString("away_team"),
//                        result.getInt("card"),
//                        result.getInt("substitutions"),
//                        result.getInt("disallowed_goals"),
//                        result.getString("half_time_result"),
//                        result.getString("full_time_result"),
//                        result.getString("state"),
//                        result.getInt("events")
//                ));
//
//
//            }
//
//            stmt.close();
//            conn.close();
//
//            return matches;
//
//        }

        public void filter() {

        }

        public void update() {
        }

}
