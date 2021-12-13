package SuperleagueCJG.DAO;


import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Stadium;
import SuperleagueCJG.Models.Team;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeamDAO {


    public void insert(Team team, int stadiumId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Team (stadium_id, name, manager, points) VALUES ( ?, ?, ?, ?)";




            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1,stadiumId);
            stmt.setString(2, team.getName());
            stmt.setString(3, team.getManager());
            stmt.setInt(4, team.getPoints());

            stmt.execute();


        conn.close();
    }

    public Team read(int teamId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "SELECT  * FROM Team WHERE id = " + teamId + ";";

        Statement  stmt = conn.createStatement();
        Team team = new Team();


        ResultSet result = stmt.executeQuery(query);

        while (result.next()){
            Stadium stadium = new Stadium();
            team.setStadium(stadium);
            team.setName(result.getString("name"));
            team.setManager(result.getString("manager"));
        }




        stmt.close();
        conn.close();

        return team;

    }

    public List<Team> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Team> teams = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Team ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {
            Stadium stadium = new Stadium();
            teams.add(new Team(
                    result.getInt("id"),
                    result.getString("name"),
                    stadium,
                    result.getString("manager"),
                    result.getInt("points")
            ));


        }

        stmt.close();
        conn.close();

        return teams;

    }

    public List<Team> filterByName(String search) throws SQLException {
            if (search.length() == 0) {
                return readAll();
            } else {
                Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                List<Team> teams = new ArrayList();

                String query = "SELECT * FROM Team WHERE Team.name LIKE " + "'" + search + "%'";

                ResultSet result = stmt.executeQuery(query);

                while (result.next()) {
                    Stadium stadium = new Stadium();
                    teams.add(new Team(
                            result.getInt("id"),
                            result.getString("name"),
                            stadium,
                            result.getString("manager"),
                            result.getInt("points")
                    ));


                }

                stmt.close();
                conn.close();

                return teams;
            }


        }


    public void update(Team team, int stadiumId) throws SQLException {
            Connection conn = ConnectionFactory.getConnection();

            String query = "UPDATE  Team SET (stadium_id=?, name=?, manager=?, points=?) VALUES( ?, ?, ?, ?)  WHERE id=?;";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, stadiumId);
            stmt.setString(2, team.getName());
            stmt.setString(3, team.getManager());
            stmt.setInt(4, team.getPoints());
            stmt.setInt(6,team.getId());

            stmt.execute();

            conn.close();

        }



}
