package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Card;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CardDAO {

    public void insert(Card card) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Card VALUES ( ?, ?, ?, ?)";



        ArrayList<Card> cards = Client.getAddresses();

        for (Card card : cards) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, card.getId() );
            stmt.setInt(2, card.getMinute());
            stmt.setString(3, card.getPlayer());
            stmt.setString(4, card.getType());

            stmt.execute();
        }


        conn.close();
    }



    public List<Card> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Card> cards = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            cards.add(new Card(
                    result.getInt("id"),
                    result.getInt("minute"),
                    result.getString("player"),
                    result.getString("type")
            ));


        }

        stmt.close();
        conn.close();

        return cards;

    }

    public void filter()  {

    }

    public void update()  {
    }
}

