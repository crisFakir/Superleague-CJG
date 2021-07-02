package SuperleagueCJG.DAO;


import SuperleagueCJG.Database.ConnectionFactory;

import SuperleagueCJG.Models.Stadium;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StadiumDAO {

    public void insert(Stadium stadium) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Stadium (name, street_name, number, postal_code, city, country)   VALUES ( ?, ?, ?, ?, ?, ?);";


        PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, stadium.getName());
            stmt.setString(2, stadium.getStreetName());
            stmt.setInt(3, stadium.getNumber());
            stmt.setString(4, stadium.getPostalCode());
            stmt.setString(5, stadium.getCity() );
            stmt.setString(6, stadium.getCountry());

            stmt.execute();

        conn.close();
    }

    public Stadium read(int stadiumId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "SELECT  * FROM Stadium WHERE id = " + stadiumId + ";";

        Statement  stmt = conn.createStatement();
        Stadium stadium = new Stadium();

        ResultSet result = stmt.executeQuery(query);

        if(result.next()) {
            stadium.setName(result.getString("name"));
            stadium.setStreetName(result.getString("street_name"));
            stadium.setNumber(result.getInt("number"));
            stadium.setPostalCode(result.getString("postal_code"));
            stadium.setCity(result.getString("city"));
            stadium.setCountry(result.getString("country"));
        }


        stmt.close();
        conn.close();

        return stadium;

    }

    public List<Stadium> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Stadium> stadiums = new ArrayList();



        String query = "SELECT  * FROM Stadium;";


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

    public List<Stadium> filter(String search) throws SQLException {
        if (search.length() == 0) {
            return readAll();
        } else {
            Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            List<Stadium> stadiums = new ArrayList();

            String query = "SELECT * FROM Stadium WHERE Stadium.name LIKE " + "'" + search + "%'";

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


    }

    public void update(int stadiumId, Stadium stadium) throws SQLException {
        Connection conn = ConnectionFactory.getConnection();

        String query = "UPDATE  Stadium SET name=?, street_name=?, number=?, postal_code=?, city=?, country=?  WHERE id=?;";

        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setString(1, stadium.getName());
        stmt.setString(2, stadium.getStreetName());
        stmt.setInt(3, stadium.getNumber());
        stmt.setString(4, stadium.getPostalCode());
        stmt.setString(5, stadium.getCity() );
        stmt.setString(6, stadium.getCountry());
        stmt.setInt(7, stadiumId);

        stmt.execute();

        conn.close();

    }

}
