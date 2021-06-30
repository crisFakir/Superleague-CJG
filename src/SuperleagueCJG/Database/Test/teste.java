package SuperleagueCJG.Database.Test;

import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.Models.Player;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class teste {
    public static void main(String[] args) throws SQLException {
        PlayerDAO dao = new PlayerDAO();

        Player player = new Player(
                "Joao Teste",
                "12-21-2002",
                "Chinesa",
                5,
                "Avançado",
                0,
                0,
                0
        );


       dao.update(43, player );





    }
}
