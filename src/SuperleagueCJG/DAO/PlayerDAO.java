package SuperleagueCJG.DAO;


import SuperleagueCJG.Database.ConnectionFactory;

import SuperleagueCJG.Models.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {




    public void insert(Player player) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Player " +
                        "(name, date_of_birth,nationality, shirt_number, position) " +
                        "VALUES ( ?, ?, ?, ? , ?)";


        PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, player.getName());
            stmt.setString(2, player.getDateOfBirth());
            stmt.setString(3, player.getNationality());
            stmt.setInt(4, player.getShirtNumber());
            stmt.setString(5, player.getPosition() );


            stmt.execute();


        stmt.close();
        conn.close();
    }

    public Player read(int playerId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "SELECT  * FROM Player WHERE id = " + playerId + ";";

        Statement  stmt = conn.createStatement();
        Player player = new Player();


        ResultSet result = stmt.executeQuery(query);

        while (result.next()){
            player.setName(result.getString("name"));
            player.setDateOfBirth(result.getString("date_of_birth"));
            player.setNationality(result.getString("nationality"));
            player.setShirtNumber(result.getInt("shirt_number"));
            player.setPosition(result.getString("position"));

        }




        stmt.close();
        conn.close();

        return player;

    }

    public List<Player> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Player> players = new ArrayList();



        String query = "SELECT  * FROM Player  ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {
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

    public List<Player> filterByName(String search) throws SQLException {
        if (search.length() == 0) {
            return readAll();
        } else {
            Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            List<Player> players = new ArrayList();

            String query = "SELECT * FROM Player WHERE Player.name LIKE " + "'" + search + "%'";

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {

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


    }

    public void update(Player player) throws SQLException {
        Connection conn = ConnectionFactory.getConnection();

        String query = "UPDATE  PLayer SET name=?, date_of_birth=?, nationality=?, shirt_number=?, position=?  WHERE id=?;";

        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setString(1, player.getName());
        stmt.setString(2, player.getDateOfBirth());
        stmt.setString(3, player.getNationality());
        stmt.setInt(4, player.getShirtNumber());
        stmt.setString(5, player.getPosition() );
        stmt.setInt(6, player.getId() );

        stmt.execute();

        conn.close();

    }

}
