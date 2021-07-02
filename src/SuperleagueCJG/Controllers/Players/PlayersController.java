package SuperleagueCJG.Controllers.Players;

import SuperleagueCJG.DAO.PlayerDAO;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Team;
import com.jfoenix.controls.JFXButton;
import com.sun.media.jfxmedia.events.PlayerEvent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class PlayersController implements Initializable {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton editPlayerBtn;

    @FXML
    private JFXButton createPlayerBtn;

    @FXML
    private JFXButton returnToTeamsBtn;


    @FXML
    private TableView<Player> playersTable;


    @FXML
    private TableColumn<Player, String> playerName;

    @FXML
    private TableColumn<Player, String> playerBirthDate;

    @FXML
    private TableColumn<Player, String> playerCountry;

    @FXML
    private TableColumn<Player, Integer> playerNumber;

    @FXML
    private TableColumn<Player, String> playerPosition;


    private PlayerDAO playerDAO = new PlayerDAO();

    private Player selectedPlayer;

    private List<Player> players = playerDAO.readAll();
    private ObservableList<Player> playersObservableListList = FXCollections.observableArrayList();


    public PlayersController() throws SQLException {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        try {
            updateTable();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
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
    void goToCreatePlayer(javafx.event.ActionEvent event) throws IOException {

        Parent createPlayer_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/Players/CreatePlayer.fxml"));
        Scene createPlayer_controller_scene = new Scene(createPlayer_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(createPlayer_controller_scene);
        app_stage.show();

    }

    @FXML
    void goToEditPlayer(ActionEvent event) throws IOException {

        if (selectedPlayer != null) {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/SuperleagueCJG/Views/Players/EditPlayer.fxml"));
            Parent parent = loader.load();

            EditPlayerController controller = loader.getController();

            controller.initData(selectedPlayer);
            Stage stage = new Stage();
            stage.setTitle(" Editar Perfil");
            stage.setScene(new Scene(parent));
            stage.show();

            stage.setScene(new Scene(parent));
            stage.show();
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


    public void updateTable() throws SQLException {

        if(!playersObservableListList.isEmpty()){
            playersObservableListList.clear();
            System.out.println("Cleaned");
        }




        for(Player player: players) {
            Player p = new Player(player.getId(),player.getName(),player.getDateOfBirth(), player.getNationality(),player.getShirtNumber(), player.getPosition(),0,0,0);
            playersObservableListList.add(p);
        }

        playerName.setCellValueFactory(new PropertyValueFactory<Player, String>("name"));
        playerBirthDate.setCellValueFactory(new PropertyValueFactory<Player, String>("dateOfBirth"));
        playerCountry.setCellValueFactory(new PropertyValueFactory<Player, String>("nationality"));
        playerNumber.setCellValueFactory(new PropertyValueFactory<Player, Integer>("shirtNumber"));
        playerPosition.setCellValueFactory(new PropertyValueFactory<Player, String>("position"));

        playersTable.setItems(playersObservableListList);

    }

    @FXML
    void setSelectedPlayer(MouseEvent event) {

        Player player = playersTable.getSelectionModel().getSelectedItem();

        if(player==null){
            System.out.println("Nothing Selected");
        } else {

            selectedPlayer = new Player(player.getId(),player.getName(), player.getDateOfBirth(), player.getNationality(), player.getShirtNumber(), player.getPosition(),0,0,0);
            System.out.println(player.getName());
        }
    }


}
