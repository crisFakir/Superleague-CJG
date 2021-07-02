package SuperleagueCJG.Controllers.Stadiums;

import SuperleagueCJG.Models.Stadium;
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

public class StadiumsController {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton editStadiumBtn;

    @FXML
    private JFXButton createStadiumBtn;

    @FXML
    private JFXButton returnToTeamsBtn;

    @FXML
    private TableView<?> teamsTable;

    @FXML
    private TableColumn<?, ?> stadiumId;

    @FXML
    private TableColumn<?, ?> stadiumName;

    @FXML
    private TableColumn<?, ?> stadiumStreet;

    @FXML
    private TableColumn<?, ?> stadiumDoorNumber;

    @FXML
    private TableColumn<?, ?> stadiumPostalCode;

    @FXML
    private TableColumn<?, ?> stadiumCity;

    @FXML
    private TableColumn<?, ?> stadiumCountry;

    @FXML
    private Stadium selectedStadium;

    @FXML
    void goToCreateStadium(javafx.event.ActionEvent event) throws IOException {

        Parent createStadium_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Stadiums/CreateStadium.fxml"));
        Scene createStadium_controller_scene = new Scene(createStadium_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(createStadium_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToEditStadium(javafx.event.ActionEvent event) throws IOException {

        if (selectedStadium != null) {
            Parent editStadium_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Stadiums/EditStadium.fxml"));
            Scene editStadium_controller_scene = new Scene(editStadium_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(editStadium_controller_scene);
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
    void returnToTeams(javafx.event.ActionEvent event) throws IOException {

        Parent teams_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Teams/Teams.fxml"));
        Scene teams_controller_scene = new Scene(teams_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(teams_controller_scene);
        app_stage.show();

    }

}
