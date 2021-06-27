package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Stadium;
import SuperleagueCJG.Models.Substitution;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubstitutionDAO {

    public void insert(Substitution substitution) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Substitution VALUES ( ?, ?, ?)";



        ArrayList<Substitution> substitutions = client.getAddresses();

        for (Substitution substitutions: substitutions) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, substitution.getMinute() );
            stmt.setString(2, substitution.getPlayerOut());
            stmt.setString(3, substitution.getPlayerIn());

            stmt.execute();
        }


        conn.close();
    }



    public List<Substitution> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Substitution> substitutions = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            substitutions.add(new Substitution(
                    result.getInt("minute"),
                    result.getString("player_out"),
                    result.getString("player_in")

            ));


        }

        stmt.close();
        conn.close();

        return substitutions;

    }

    public void filter()  {

    }

    public void update()  {
    }
}
