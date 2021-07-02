package SuperleagueCJG.Controllers.Teams;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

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

    }

}
