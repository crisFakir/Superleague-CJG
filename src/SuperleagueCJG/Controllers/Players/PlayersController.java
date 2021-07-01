package SuperleagueCJG.Controllers.Players;

import SuperleagueCJG.Models.Team;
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

public class PlayersController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton editPlayerBtn;

    @FXML
    private JFXButton createPlayerBtn;

    @FXML
    private JFXButton returnToTeamsBtn;

    @FXML
    private TableView<?> teamsTable;

    @FXML
    private TableColumn<?, ?> PlayerId;

    @FXML
    private TableColumn<?, ?> playerName;

    @FXML
    private TableColumn<?, ?> playerBirthDate;

    @FXML
    private TableColumn<?, ?> playerCountry;

    @FXML
    private TableColumn<?, ?> playerNumber;

    @FXML
    private TableColumn<?, ?> playerPosition;

    private Team selectedPlayer;

    @FXML
    void returnToTeams(javafx.event.ActionEvent event) throws IOException {

        Parent teams_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/Teams.fxml"));
        Scene teams_controller_scene = new Scene(teams_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(teams_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToCreatePlayer(javafx.event.ActionEvent event) throws IOException {

        Parent createPlayer_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/CreatePlayer.fxml"));
        Scene createPlayer_controller_scene = new Scene(createPlayer_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(createPlayer_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToEditPlayer(javafx.event.ActionEvent event) throws IOException {

        if (selectedPlayer != null) {
            Parent createPlayer_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/EditPlayer.fxml"));
            Scene createPlayer_controller_scene = new Scene(createPlayer_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(createPlayer_controller_scene);
            app_stage.show();
        }
    }

    @FXML
    void goToHome(javafx.event.ActionEvent event) throws IOException {

        Parent home_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
        Scene home_controller_scene = new Scene(home_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(home_controller_scene);
        app_stage.show();

    }

}
