package gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardController {

    // Top bar
    @FXML private Label alertBadge;
    @FXML private Label loggedInUser;

    // Stat cards
    @FXML private Label activeStaffCount;
    @FXML private Label openIncidentsCount;
    @FXML private Label todayAccessCount;
    @FXML private Label subscriberCount;

    // Panels
    @FXML private VBox overviewPanel;
    @FXML private VBox accessLogsPanel;
    @FXML private VBox incidentsPanel;
    @FXML private VBox staffPanel;
    @FXML private VBox subscribersPanel;

    // Overview table
    @FXML private TableView recentIncidentsTable;
    @FXML private TableColumn incidentTypeCol;
    @FXML private TableColumn incidentSeverityCol;
    @FXML private TableColumn incidentStatusCol;
    @FXML private TableColumn incidentTimeCol;

    // Access logs table
    @FXML private TableView accessLogsTable;
    @FXML private TableColumn logStaffCol;
    @FXML private TableColumn logSubscriberCol;
    @FXML private TableColumn logActionCol;
    @FXML private TableColumn logTimeCol;

    // Incidents table
    @FXML private TableView incidentsTable;
    @FXML private TableColumn iTypeCol;
    @FXML private TableColumn iSeverityCol;
    @FXML private TableColumn iDescCol;
    @FXML private TableColumn iStatusCol;
    @FXML private TableColumn iTimeCol;

    // Staff table
    @FXML private TableView staffTable;
    @FXML private TableColumn staffNameCol;
    @FXML private TableColumn staffEmpIdCol;
    @FXML private TableColumn staffRoleCol;
    @FXML private TableColumn staffStatusCol;

    // Subscribers table
    @FXML private TableView subscribersTable;
    @FXML private TableColumn subNameCol;
    @FXML private TableColumn subPhoneCol;
    @FXML private TableColumn subTypeCol;
    @FXML private TableColumn subHighValueCol;

    @FXML
    public void initialize() {
        // Placeholder stats — will connect to DAOs later
        activeStaffCount.setText("12");
        openIncidentsCount.setText("3");
        todayAccessCount.setText("47");
        subscriberCount.setText("1,284");
        alertBadge.setText("● 3 Alerts");
        loggedInUser.setText("Admin — TelcoGuard");
        showOverview();
    }

    private void hideAllPanels() {
        overviewPanel.setVisible(false);
        accessLogsPanel.setVisible(false);
        incidentsPanel.setVisible(false);
        staffPanel.setVisible(false);
        subscribersPanel.setVisible(false);
    }

    @FXML public void showOverview() {
        hideAllPanels();
        overviewPanel.setVisible(true);
    }

    @FXML public void showAccessLogs() {
        hideAllPanels();
        accessLogsPanel.setVisible(true);
    }

    @FXML public void showIncidents() {
        hideAllPanels();
        incidentsPanel.setVisible(true);
    }

    @FXML public void showStaff() {
        hideAllPanels();
        staffPanel.setVisible(true);
    }

    @FXML public void showSubscribers() {
        hideAllPanels();
        subscribersPanel.setVisible(true);
    }

    @FXML
    public void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) alertBadge.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("TelcoGuard — Login");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}