package SuperleagueCJG.DAO;

import SuperleagueCJG.Database.ConnectionFactory;
import SuperleagueCJG.Models.Contract;
import SuperleagueCJG.Models.Fixture;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContractDAO {

    public void insert(Contract contract) throws SQLException {


        Connection conn = ConnectionFactory.getConnection();

        String query = "INSERT  INTO Contract (team_id, player_id, start_date, end_date ) VALUES (?, ? ,? ,?);";


        PreparedStatement stmt = conn.prepareStatement(query);

        stmt.setInt(1, contract.getTeamId());
        stmt.setInt(2, contract.getPlayerId());
        stmt.setString(3, contract.getStartDate());
        stmt.setString(4, contract.getEndDate());

        stmt.execute();


        stmt.close();
        conn.close();
    }

    public Contract read(int contractId) throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        String query = "SELECT  * FROM Contract WHERE id = " + contractId + ";";

        Statement stmt = conn.createStatement();
        Contract contract = new Contract();


        ResultSet result = stmt.executeQuery(query);

        while (result.next()){
            contract.setTeamId(result.getInt("team_id"));
            contract.setPlayerId(result.getInt("player_id"));
            contract.setStartDate(result.getString("start_date"));
            contract.setEndDate(result.getString("end_date"));
        }

        stmt.close();
        conn.close();

        return contract;

    }

    public List<Contract> readAll() throws SQLException {

        Connection conn = ConnectionFactory.getConnection();

        Statement stmt = conn.createStatement();
        List<Contract> contracts = new ArrayList();



        String query = "SELECT  * FROM Contract  ";


        ResultSet result = stmt.executeQuery(query);

        while (result.next()) {
            contracts.add(new Contract(
                    result.getInt("id"),
                    result.getInt("team_id"),
                    result.getInt("player_id"),
                    result.getString("start_date"),
                    result.getString("end_date")
            ));

        }

        stmt.close();
        conn.close();

        return contracts;

    }
}
