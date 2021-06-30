package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.Team;
import SuperleagueCJG.Team;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeamDAO {

    public void insert(Team team, int stadiumId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Team VALUES ( ?, ?, ?, ?)";




            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1,stadiumId);
            stmt.setString(2, team.getName());
            stmt.setString(3, team.getManager();
            stmt.setString(4, team.getPoints();

            stmt.execute();


        conn.close();
    }



    public List<Team> read() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Team> teams = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Team ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            teams.add(new Team(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("squad"),
                    result.getString("stadium") ,
                    result.getString("manager")
                    result.getString("league_position.")
            ));


        }

        stmt.close();
        conn.close();

        return teams;

    }

    public void filter()  {

    }

    public void update()  {
    }
}
