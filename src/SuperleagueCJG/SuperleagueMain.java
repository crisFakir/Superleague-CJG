package SuperleagueCJG;

/**
 * @author CJG
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class SuperleagueMain extends Application {

    @Override
    public void start(Stage app_stage) throws SQLException, IOException {

        Parent root;
        root = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
        Scene scene = new Scene(root, 600,400);

        app_stage.setTitle("SuperLeagueCJG");
        app_stage.setScene(scene);
        app_stage.setResizable(true);
        app_stage.show();
    }

    public static void main (String[]args){
        launch(args);
    }
}
