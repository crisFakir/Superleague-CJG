package SuperleagueCJG.Controllers.Teams;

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

public class TeamsController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton editTeamBtn;

    @FXML
    private JFXButton createTeamBtn;

    @FXML
    private JFXButton deleteTeamBtn;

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
    private JFXButton viewPlayersBtn;

    @FXML
    private JFXButton viewStadiumsBtn;

    private Team selectedTeam;

    @FXML
    void deleteTeam(ActionEvent event) {

    }

    @FXML
    void goToCreateTeam(javafx.event.ActionEvent event) throws IOException {

        Parent createTeam_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/CreateTeam.fxml"));
        Scene createTeam_controller_scene = new Scene(createTeam_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(createTeam_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToEditTeam(javafx.event.ActionEvent event) throws IOException {

        if (selectedTeam != null) {
            Parent editTeam_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/EditTeam.fxml"));
            Scene editTeam_controller_scene = new Scene(editTeam_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(editTeam_controller_scene);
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

    @FXML
    void goToViewPlayers(javafx.event.ActionEvent event) throws IOException {

        //if (selectedTeam != null) {
            Parent players_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/Players.fxml"));
            Scene players_controller_scene = new Scene(players_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(players_controller_scene);
            app_stage.show();
        //}

    }

    @FXML
    void goToViewStadiums(javafx.event.ActionEvent event) throws IOException {

        //if (selectedTeam != null) {
            Parent stadiums_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Stadiums/Stadiums.fxml"));
            Scene stadiums_controller_scene = new Scene(stadiums_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(stadiums_controller_scene);
            app_stage.show();

        //}

    }

}
