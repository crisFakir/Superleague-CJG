package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {

    public void insert(Player player) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Player VALUES ( ?, ?, ?, ? , ?)";


            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, player.getName());
            stmt.setString(2, player.getDateOfBirth());
            stmt.setString(3, player.getNationality());
            stmt.setInt(4, player.getShirtNumber());
            stmt.setString(5, player.getPosition() );


            stmt.execute();



        conn.close();
    }



    public List<Player> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Player> players = new ArrayList();



        String query = "SELECT  * FROM Player  ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {
            List goals = new ArrayList();
            players.add(new Player(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("date_of_birth"),
                    result.getString("nationality") ,
                    result.getInt("shirt_number"),
                    result.getString("position"),
                    0,
                    0,
                    0
            ));


        }

        stmt.close();
        conn.close();

        return players;

    }

    public void filter()  {

    }

    public void update()  {
    }
}
