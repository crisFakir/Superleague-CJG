package SuperleagueCJG.Database.Test;

import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.DAO.StadiumDAO;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Stadium;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class teste {
    public static void main(String[] args) throws SQLException {
        StadiumDAO dao = new StadiumDAO();
//
//        Stadium stadium = new Stadium(
//                "EStadio do Gustavox",
//                "Os babopes",
//                1,
//                "4500",
//                "POrto",
//                "Porto"
//        );
//
//
//       Stadium s = dao.read(22);
//
//        System.out.println(s.getName());

        List<Stadium> stadiums = new ArrayList();
        stadiums = dao.filter("E");

        for (Stadium st : stadiums){
            System.out.println(st.getName());
        }





    }
}
