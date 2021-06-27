package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Standings;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StandingsDAO {

    public void insert(Standings standings) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Standings VALUES ( ?,)";



        ArrayList<Standings> standings = client.getAddresses();

        for (Standings standings: standings) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, standings.getStandings() );


            stmt.execute();
        }


        conn.close();
    }



    public List<Standings> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Standings> standings = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            standings.add(new Standings(
                    result.getString("standings"),
            ));


        }

        stmt.close();
        conn.close();

        return standings;

    }

    public void filter()  {

    }

    public void update()  {
    }
}
