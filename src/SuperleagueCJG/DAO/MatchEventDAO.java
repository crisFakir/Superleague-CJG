package SuperleagueCJG.DAO;


import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.MatchEvent;
import SuperleagueCJG.Models.Stadium;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatchEventDAO {

    public void insert(MatchEvent matchEvent, int player_id, int match_id) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO MatchEvent (event_type, player_id, match_id, minutes, part)   VALUES ( ?, ?, ?, ?, ?);";


        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setString(1, matchEvent.getType());
        stmt.setInt(2, player_id);
        stmt.setInt(3, match_id);
        stmt.setString(4, matchEvent.getMinutes());
        stmt.setInt(5, matchEvent.getPart());

        stmt.execute();

        conn.close();
    }

    public List<MatchEvent> readAll(int matchId) throws SQLException {
        MatchDAO matchDAO = new MatchDAO();
        PlayerDAO playerDAO = new PlayerDAO();
        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<MatchEvent> matchEvents = new ArrayList();



        String query = "SELECT  * FROM MatchEvent WHERE match_id= " +  matchId;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            matchEvents.add(new MatchEvent(
                    result.getInt("id"),
                    playerDAO.read(result.getInt("player_id")),
                    matchDAO.read(result.getInt("match_id")),
                    result.getString("minutes"),
                    result.getString("event_type"),
                    result.getInt("part")
            ));


        }

        stmt.close();
        conn.close();

        return matchEvents;

    }



}
