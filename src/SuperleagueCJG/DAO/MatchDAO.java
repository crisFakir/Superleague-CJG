package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.ConnectionFactory;

import SuperleagueCJG.Models.*;


import javax.naming.StringRefAddr;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO {


        public void insert(int stadium_id,int fixture_id,int host_team_id,int away_team_id, Match match) throws SQLException {


                Connection conn = ConnectionFactory.getConnection();

                String query = "INSERT INTO Match " +
                                "(stadium_id, fixture_id, host_team_id,away_team_id, date , time, disallowed_goals, half_time_result, full_time_result, state) " +
                        "VALUES ( ?, ?, ?, ? , ?,? ,? ,? ,? ,?)";


                PreparedStatement stmt = conn.prepareStatement(query);

                stmt.setInt(1,  stadium_id);
                stmt.setInt(2, fixture_id);
                stmt.setInt(3, host_team_id);
                stmt.setInt(3, away_team_id);
                stmt.setString(4, match.getDate());
                stmt.setString(5, match.getTime() );
                stmt.setInt(6, match.getDisallowedGoals() );
                stmt.setString(7, match.getHalfTimeResult() );
                stmt.setString(8, match.getFullTimeResult() );
                stmt.setString(9, match.getState() );




                stmt.execute();


                stmt.close();
                conn.close();
        }

        public Match read(int matchId) throws SQLException {

                StadiumDAO dao = new StadiumDAO();
                TeamDAO teamDao = new TeamDAO();
                Connection conn = ConnectionFactory.getConnection();

                String query = "SELECT  * FROM Match WHERE id = " + matchId + ";";

                Statement  stmt = conn.createStatement();
                Match match = new Match();

                ResultSet result = stmt.executeQuery(query);

                while (result.next()){
                        match.setDate(result.getString("date"));
                        match.setTime(result.getString("time"));
                        match.setHostTeam(teamDao.read(result.getInt("host_team_id")));
                        match.setAwayTeam(teamDao.read(result.getInt("away_team_id")));
                        match.setHalfTimeResult(result.getString("half_time_result"));
                        match.setFullTimeResult(result.getString("full_time_result"));
                        match.setState(result.getString("state"));
                }




                stmt.close();
                conn.close();

                return match;

        }

        public List<Match> readAll() throws SQLException {

                Connection conn = ConnectionFactory.getConnection();

                Statement stmt = conn.createStatement();
                List<Match> matchs = new ArrayList();



                String query = "SELECT  * FROM Match;";


                ResultSet result = stmt.executeQuery(query);

                while (result.next()) {
                        Stadium stadium = new Stadium();
                        TeamDAO teamDAO = new TeamDAO();
                        Team awayTeam = new Team();
                        List<MatchEvent> events = new ArrayList();

                        matchs.add(new Match(
                                result.getInt("id"),
                                result.getString("date"),
                                result.getString("time"),
                                stadium,
                                teamDAO.read(result.getInt("host_team_id")),
                                teamDAO.read(result.getInt("away_team_id")),
                                0,
                                result.getString("half_time_result"),
                                result.getString("full_time_result"),
                                result.getString("state"),
                                events
                        ));

                }

                stmt.close();
                conn.close();

                return matchs;

        }


        public void update(int matchId, Match match) throws SQLException {
                Connection conn = ConnectionFactory.getConnection();

                String query = "UPDATE Match SET " +
                        "disallowed_goals=?, half_time_result=?, full_time_result=?, state=? " +
                        "  WHERE id=?;";

                PreparedStatement stmt = conn.prepareStatement(query);


                stmt.setInt(1, match.getDisallowedGoals() );
                stmt.setString(2, match.getHalfTimeResult() );
                stmt.setString(3, match.getFullTimeResult() );
                stmt.setString(4, match.getState());
                stmt.setInt(5, matchId);

                stmt.execute();

                conn.close();

        }


}
