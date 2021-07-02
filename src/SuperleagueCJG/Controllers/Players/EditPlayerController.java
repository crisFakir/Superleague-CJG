package SuperleagueCJG.Controllers.Players;


import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.Models.Player;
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
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
        private TextField txtDate;

        @FXML
        private Label nameLabel;

        @FXML
        private Label dataOfBirthLabel;

        @FXML
        private Label NationalityLabel;

        @FXML
        private ComboBox<String> choosePositionBox;

        private String selectedPosition;

        private int playerId = 0;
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
            if(nameTextField.getText() != "" && nationalityField.getText() != "" && shirtNumberField.getText() != "") {


                PlayerDAO playerDAO = new PlayerDAO();


                String name = nameTextField.getText();
                String dateOfBirth = txtDate.getText();


                String nationality = nationalityField.getText();
                String shirtNumber = shirtNumberField.getText();
                String position = choosePositionBox.getSelectionModel().getSelectedItem();


                Player player = new Player(playerId,name, dateOfBirth, nationality, Integer.parseInt(shirtNumber), position,0,0,0);

                try {
                    playerDAO.update(player);

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);

                    alert.setTitle("Success");
                    alert.setHeaderText("Player updated!");


                    alert.showAndWait();



                }  catch (SQLException e) {

                    Alert alert = new Alert(Alert.AlertType.ERROR);

                    alert.setTitle("ERROR");
                    alert.setHeaderText("Error :(");
                    alert.setContentText(e.getMessage());

                    alert.showAndWait();
                }
            }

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


        public void initData(Player player){
            if(player != null){
                playerId =  player.getId();
                nameTextField.setText(player.getName());
                txtDate.setText(player.getDateOfBirth());
                nationalityField.setText(player.getNationality());
                shirtNumberField.setText(String.valueOf(player.getShirtNumber()));
                choosePositionBox.setValue(player.getPosition());

                System.out.println(player.getId());
            }
        }
    }
