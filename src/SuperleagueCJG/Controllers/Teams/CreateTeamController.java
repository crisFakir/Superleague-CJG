package SuperleagueCJG.Controllers.Teams;

import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.DAO.StadiumDAO;
import SuperleagueCJG.DAO.TeamDAO;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Stadium;
import SuperleagueCJG.Models.Team;
import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CreateTeamController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton cancelBtn2;

    @FXML
    private JFXButton saveTeamBtn;

    @FXML
    private TextField teamNameTextField;

    @FXML
    private TextField stadiumNameField;

    @FXML
    private TextField streetNameField;

    @FXML
    private Label teamNameLabel;

    @FXML
    private Label managerLabel;

    @FXML
    private Label stadiumNameLabel;

    @FXML
    private Label streetNameLabel;

    @FXML
    private Label doorNumberLabel;

    @FXML
    private Label postCodeLabel;

    @FXML
    private Label cityLabel;

    @FXML
    private Label countryLabel;

    @FXML
    private TextField doorNumberField;

    @FXML
    private TextField postCodeField;

    @FXML
    private TextField cityField;

    @FXML
    private TextField countryField;

    @FXML
    private TextField managerTextField;

    @FXML
    void goToHome(javafx.event.ActionEvent event) throws IOException {

        Parent home_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
        Scene home_controller_scene = new Scene(home_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(home_controller_scene);
        app_stage.show();

    }

    @FXML
    void returnToTeams(javafx.event.ActionEvent event) throws IOException {

        Parent teams_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/Teams.fxml"));
        Scene teams_controller_scene = new Scene(teams_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(teams_controller_scene);
        app_stage.show();

    }

    @FXML
    void saveTeamToDB(ActionEvent event) {
//        if(teamNameTextField.getText() != "" && stadiumNameField.getText() != "") {
//
//
//            TeamDAO teamDAO = new TeamDAO();
//            StadiumDAO stadiumDao = new StadiumDAO();
//
//            String teamName = teamNameTextField.getText();
//            String teamManager = managerTextField.getText();
//
//
//            Team team = new Team(0, );
//
//            try {
//                playerDAO.insert(player);
//
//                Alert alert = new Alert(Alert.AlertType.INFORMATION);
//
//                alert.setTitle("Success");
//                alert.setHeaderText("Player created!");
//
//
//                alert.showAndWait();
//
//
//
//            }  catch (SQLException e) {
//
//                Alert alert = new Alert(Alert.AlertType.ERROR);
//
//                alert.setTitle("ERROR");
//                alert.setHeaderText("Error :(");
//                alert.setContentText(e.getMessage());
//
//                alert.showAndWait();
//            }
//        }
//    }
    }
}
