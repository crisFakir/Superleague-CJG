package SuperleagueCJG.Controllers.Standings;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class StandingsController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton fixturesBtn;

    @FXML
    private JFXButton standingsBtn;

    @FXML
    private JFXButton TeamsBtn;

    @FXML
    private TableView<?> teamsTable;

    @FXML
    private TableColumn<?, ?> teamId;

    @FXML
    private TableColumn<?, ?> teamName;

    @FXML
    private TableColumn<?, ?> managerName;

    @FXML
    private TableColumn<?, ?> stadiumName;

    @FXML
    void goToFixtures(ActionEvent event) {

    }

    @FXML
    void goToHome(javafx.event.ActionEvent event) throws IOException {

        Parent home_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
        Scene home_controller_scene = new Scene(home_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(home_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToStandings(javafx.event.ActionEvent event) throws IOException {

        Parent standings_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Standings/Standings.fxml"));
        Scene standings_controller_scene = new Scene(standings_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(standings_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToTeams(javafx.event.ActionEvent event) throws IOException {

        Parent teams_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/Teams.fxml"));
        Scene teams_controller_scene = new Scene(teams_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(teams_controller_scene);
        app_stage.show();

    }

}

