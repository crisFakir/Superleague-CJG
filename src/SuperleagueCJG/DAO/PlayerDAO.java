package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Stadium;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {
    public void insert(Player player) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Player VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?)";



        ArrayList<Player> addresses = client.getAddresses();

        for (Player player: players) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, player.getId() );
            stmt.setString(2, player.getName());
            stmt.setString(3, player.getDateOfBirth());
            stmt.setString(4, player.getNationality());
            stmt.setInt(5, player.getShirtNumber());
            stmt.setString(6, player.getPosition() );
            stmt.setInt(7, player.getGames());
            stmt.setInt(8, player.getCards());
            stmt.setInt(9, player.getGoals());

            stmt.execute();
        }


        conn.close();
    }



    public List<Player> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Player> addresses = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            addresses.add(new Player(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("date_of_birth"),
                    result.getString("nationality") ,
                    result.getInt("shirt_number"),
                    result.getString("position"),
                    result.getInt("games"),
                    result.getInt("cards"),
                    result.getInt("goals")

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
