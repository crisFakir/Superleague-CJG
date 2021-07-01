package SuperleagueCJG.Database.Test;

import SuperleagueCJG.DAO.FixtureDAO;
import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.DAO.StadiumDAO;
import SuperleagueCJG.Models.Fixture;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Stadium;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class teste {
    public static void main(String[] args) throws SQLException {
        FixtureDAO dao = new FixtureDAO();

        Fixture fixture = new Fixture(16);




//        System.out.println(s.getName());

        List<Fixture> fixtures = new ArrayList();
//        f = dao.filter("E");
        fixtures = dao.readAll();

        for (Fixture f : fixtures){
            System.out.println(f.getNumber());
        }





    }
}
