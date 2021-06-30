package SuperleagueCJG.Controllers.MainPage;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class MainPageController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton fixturesBtn;

    @FXML
    private JFXButton standingsBtn;

    @FXML
    private JFXButton teamsBtn;

    @FXML
    private ImageView superLeagueImg;

    @FXML
    private JFXButton exitbtn;

    @FXML
    void exit(javafx.event.ActionEvent event) {

        Stage stage = (Stage) exitbtn.getScene().getWindow();
        stage.close();

    }

    @FXML
    void goToFixtures(ActionEvent event) {

    }

    @FXML
    void goToHome(ActionEvent event) {

    }

    @FXML
    void goToStandings(ActionEvent event) {

    }

    @FXML
    void goToTeams(ActionEvent event) {

    }

}
