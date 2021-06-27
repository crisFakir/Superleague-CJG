package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Stadium;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressDAO {

    public void insert(Stadium stadium) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Address VALUES ( ?, ?, ?, ?, ?)";



        ArrayList<Address> addresses = client.getAddresses();

        for (Address address: addresses) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, address.getStreetName() );
            stmt.setInt(2, address.getNumber());
            stmt.setString(3, address.getPostalCode());
            stmt.setString(4, address.getCity());
            stmt.setString(5, address.getCountry());

            stmt.execute();
        }


        conn.close();
    }



    public List<Address> read(String nif) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Address> addresses = new ArrayList();



        String query = "SELECT  \n" +
                "\t*\n" +
                "FROM Client \n" +
                " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';" ;


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {

            addresses.add(new Address(
                    result.getString("street_name"),
                    result.getInt("number"),
                    result.getString("postal_code"),
                    result.getString("city") ,
                    result.getString("country")
            ));


        }

        stmt.close();
        conn.close();

        return addresses;

    }

    public void filter()  {

    }

    public void update()  {
    }
}


