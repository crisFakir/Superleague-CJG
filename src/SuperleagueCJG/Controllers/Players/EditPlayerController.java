package SuperleagueCJG.Controllers.Players;


import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EditPlayerController implements Initializable {

        @FXML
        private JFXButton homeBtn;

        @FXML
        private JFXButton cancelBtn;

        @FXML
        private JFXButton savePlayerBtn;

        @FXML
        private TextField nameTextField;

        @FXML
        private TextField nationalityField;

        @FXML
        private TextField shirtNumberField;

        @FXML
        private DatePicker dateOfBirthPicker;

        @FXML
        private Label nameLabel;

        @FXML
        private Label dataOfBirthLabel;

        @FXML
        private Label NationalityLabel;

        @FXML
        private ComboBox<String> choosePositionBox;

        private String selectedPosition;

        @FXML
        void goToHome(javafx.event.ActionEvent event) throws IOException {

            Parent home_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
            Scene home_controller_scene = new Scene(home_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(home_controller_scene);
            app_stage.show();

        }

        @FXML
        void returnToPlayers(javafx.event.ActionEvent event) throws IOException {

            Parent players_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/Players.fxml"));
            Scene players_controller_scene = new Scene(players_controller_parent);
            Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            app_stage.setScene(players_controller_scene);
            app_stage.show();

        }

        @FXML
        void savePlayerToDB(ActionEvent event) {

        }

    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> optionsList = FXCollections.observableArrayList("Goalkeeper", "Defender", "Midfielder", "Striker");
        choosePositionBox.setItems(optionsList);
    }

        @FXML
        void setSelectedPosition(ActionEvent event) {

            selectedPosition = choosePositionBox.getSelectionModel().getSelectedItem();
            System.out.println(selectedPosition);

        }

    }
