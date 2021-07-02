package SuperleagueCJG.Controllers.Teams;

import SuperleagueCJG.DAO.TeamDAO;
import SuperleagueCJG.Models.Player;
import SuperleagueCJG.Models.Team;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class TeamsController implements Initializable {

    @FXML
    private JFXButton homeBtn;

    @FXML
    private JFXButton editTeamBtn;

    @FXML
    private JFXButton createTeamBtn;

    @FXML
    private JFXButton deleteTeamBtn;

    @FXML
    private JFXButton btnGoBack;

    @FXML
    private TableView<Team> teamsTable;

    @FXML
    private TableColumn<Team, String> teamName;

    @FXML
    private TableColumn<Team, String> managerName;

    @FXML
    private JFXButton viewPlayersBtn;

    @FXML
    private JFXButton viewStadiumsBtn;



    private TeamDAO teamDAO = new TeamDAO();

    private Team selectedTeam;

    private List<Team> teams = teamDAO.readAll();
    private ObservableList<Team> teamsObservableListList = FXCollections.observableArrayList();

    public TeamsController() throws SQLException {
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

    public void updateTable() throws SQLException {

        if(!teamsObservableListList.isEmpty()){
            teamsObservableListList.clear();
            System.out.println("Cleaned");
        }




        for(Team team: teams) {
            Team t = new Team(team.getId(),team.getName(),team.getStadium(),team.getManager(),0);
            teamsObservableListList.add(t);
        }

        teamName.setCellValueFactory(new PropertyValueFactory<Team, String>("name"));
        managerName.setCellValueFactory(new PropertyValueFactory<Team, String>("manager"));


        teamsTable.setItems(teamsObservableListList);

    }

    @FXML
    void goBack(ActionEvent event) throws IOException {
        Parent home_controller_parent = FXMLLoader.load(getClass().getResource("/SuperleagueCJG/Views/MainPage/MainPage.fxml"));
        Scene home_controller_scene = new Scene(home_controller_parent);
        Stage app_stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        app_stage.setScene(home_controller_scene);
        app_stage.show();
    }


}
