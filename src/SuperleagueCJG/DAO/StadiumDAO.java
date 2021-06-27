package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Stadium;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StadiumDAO {

    public void insert(Stadium stadium) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Stadium VALUES ( ?, ?, ?, ?, ?, ?, ?)";



        ArrayList<Stadium> stadiums = client.getAddresses();

        for (Stadium stadium: stadiums) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, stadium.getId() );
            stmt.setString(2, stadium.getName());
            stmt.setString(3, stadium.getStreetName());
            stmt.setInt(4, stadium.getNumber());
            stmt.setString(5, stadium.getPostalCode());
            stmt.setString(6, stadium.getCity() );
            stmt.setString(7, stadium.getCountry());

            stmt.execute();
        }


        conn.close();
    }



    public List<Stadium> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Stadium> stadiums = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            stadiums.add(new Stadium(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("street_name"),
                    result.getInt("number"),
                    result.getString("postal_code"),
                    result.getString("city"),
                    result.getString("country")

            ));


        }

        stmt.close();
        conn.close();

        return stadiums;

    }

    public void filter()  {

    }

    public void update()  {
    }
}
