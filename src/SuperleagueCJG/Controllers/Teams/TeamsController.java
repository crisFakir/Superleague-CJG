package SuperleagueCJG.Controllers.Teams;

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
        void deleteTeam(ActionEvent event) {

        }

        @FXML
        void goToCreateTeam(ActionEvent event) {

        }

        @FXML
        void goToEditTeam(ActionEvent event) {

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

            Parent players_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/Players.fxml"));
            Scene players_controller_scene = new Scene(players_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(players_controller_scene);
            app_stage.show();
        }

    }
