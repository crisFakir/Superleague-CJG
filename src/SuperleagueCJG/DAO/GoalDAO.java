package SuperleagueCJG.DAO;
import SuperleagueCJG.Database.Test.ConnectionFactory;
import SuperleagueCJG.Models.Goal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GoalDAO {
    public List<Goal> insert(Goal goal) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT INTO Goal VALUES ( ?, ?, ?)";


        ArrayList<Goal> goals = client.getAddresses();

        for (Goal goal : goals) {
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, goal.getId());
            stmt.setInt(2, goal.getMinute());
            stmt.setString(3, goal.getPlayer());

            stmt.execute();
        }


        conn.close();

        public List<Goal> read (String nif) throws SQLException {

            Connection conn = ConnectionFactory.getConnection();

            Statement stmt = conn.createStatement();
            List<Goal> goals = new ArrayList();


            String query = "SELECT  \n" +
                    "\t*\n" +
                    "FROM Client \n" +
                    " INNER JOIN Address ON Client.nif = Address.client_id WHERE Client.nif= " + "'" + nif + "';";


            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {

                goals.add(new Goal(
                        result.getInt("id"),
                        result.getInt("minute"),
                        result.getString("player")
                ));


            }

            stmt.close();
            conn.close();

            return goals;

        }

        public void filter() {

        }

        public void update() {
        }
    }
}
