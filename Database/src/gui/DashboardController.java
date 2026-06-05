package gui;

import dao.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;
import service.FraudDetectionService;
import java.util.List;

public class DashboardController {

    @FXML private Label alertBadge;
    @FXML private Label loggedInUser;
    @FXML private Label activeStaffCount;
    @FXML private Label openIncidentsCount;
    @FXML private Label todayAccessCount;
    @FXML private Label subscriberCount;

    @FXML private VBox overviewPanel;
    @FXML private VBox accessLogsPanel;
    @FXML private VBox incidentsPanel;
    @FXML private VBox staffPanel;
    @FXML private VBox subscribersPanel;
    @FXML private VBox actionDialog;

    @FXML private Label selectedSubscriberLabel;
    @FXML private ComboBox<String> actionComboBox;

    @FXML private TableView<Incident> recentIncidentsTable;
    @FXML private TableColumn<Incident, String> incidentTypeCol;
    @FXML private TableColumn<Incident, String> incidentSeverityCol;
    @FXML private TableColumn<Incident, String> incidentStatusCol;
    @FXML private TableColumn<Incident, String> incidentTimeCol;

    @FXML private TableView<AccessLog> accessLogsTable;
    @FXML private TableColumn<AccessLog, Integer> logStaffCol;
    @FXML private TableColumn<AccessLog, Integer> logSubscriberCol;
    @FXML private TableColumn<AccessLog, String> logActionCol;
    @FXML private TableColumn<AccessLog, String> logTimeCol;

    @FXML private TableView<Incident> incidentsTable;
    @FXML private TableColumn<Incident, String> iTypeCol;
    @FXML private TableColumn<Incident, String> iSeverityCol;
    @FXML private TableColumn<Incident, String> iDescCol;
    @FXML private TableColumn<Incident, String> iStatusCol;
    @FXML private TableColumn<Incident, String> iTimeCol;

    @FXML private TableView<Staff> staffTable;
    @FXML private TableColumn<Staff, String> staffNameCol;
    @FXML private TableColumn<Staff, String> staffEmpIdCol;
    @FXML private TableColumn<Staff, String> staffRoleCol;
    @FXML private TableColumn<Staff, String> staffStatusCol;

    @FXML private TableView<Subscriber> subscribersTable;
    @FXML private TableColumn<Subscriber, String> subNameCol;
    @FXML private TableColumn<Subscriber, String> subPhoneCol;
    @FXML private TableColumn<Subscriber, String> subTypeCol;
    @FXML private TableColumn<Subscriber, Boolean> subHighValueCol;

    private final StaffDAO staffDAO = new StaffDAOImpl();
    private final SubscriberDAO subscriberDAO = new SubscriberDAOImpl();
    private final AccessLogDAO accessLogDAO = new AccessLogDAOImpl();
    private final IncidentDAO incidentDAO = new IncidentDAOImpl();
    private final FraudDetectionService fraudService = new FraudDetectionService();

    private Staff currentStaff;
    private Subscriber selectedSubscriber;

    public void initData(Staff staff) {
        this.currentStaff = staff;
        loggedInUser.setText(staff.getFullName() + " — " + staff.getRole());
        loadDashboardData();
        showOverview();
    }

    private void loadDashboardData() {
        try {
            List<Staff> staffList = staffDAO.getAllStaff();
            activeStaffCount.setText(String.valueOf(staffList.size()));

            int openIncidents = incidentDAO.countOpenIncidents();
            openIncidentsCount.setText(String.valueOf(openIncidents));
            alertBadge.setText("● " + openIncidents + " Alerts");

            List<Subscriber> subscribers = subscriberDAO.getAllSubscribers();
            subscriberCount.setText(String.valueOf(subscribers.size()));

            List<AccessLog> logs = accessLogDAO.getAllLogs();
            todayAccessCount.setText(String.valueOf(logs.size()));

            setupTables(staffList, subscribers, logs);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupTables(List<Staff> staffList,
                              List<Subscriber> subscribers,
                              List<AccessLog> logs) throws Exception {

        staffNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        staffEmpIdCol.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        staffRoleCol.setCellValueFactory(new PropertyValueFactory<>("role"));
        staffStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        staffTable.setItems(FXCollections.observableArrayList(staffList));

        subNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        subPhoneCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        subTypeCol.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        subHighValueCol.setCellValueFactory(new PropertyValueFactory<>("highValue"));
        subscribersTable.setItems(FXCollections.observableArrayList(subscribers));

        logStaffCol.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        logSubscriberCol.setCellValueFactory(new PropertyValueFactory<>("subscriberId"));
        logActionCol.setCellValueFactory(new PropertyValueFactory<>("action"));
        logTimeCol.setCellValueFactory(new PropertyValueFactory<>("accessedAt"));
        accessLogsTable.setItems(FXCollections.observableArrayList(logs));

        List<Incident> incidents = incidentDAO.getAllIncidents();
        ObservableList<Incident> incidentData =
            FXCollections.observableArrayList(incidents);

        incidentTypeCol.setCellValueFactory(new PropertyValueFactory<>("incidentType"));
        incidentSeverityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        incidentStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        incidentTimeCol.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        recentIncidentsTable.setItems(incidentData);

        iTypeCol.setCellValueFactory(new PropertyValueFactory<>("incidentType"));
        iSeverityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        iDescCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        iStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        iTimeCol.setCellValueFactory(new PropertyValueFactory<>("createdAt"));
        incidentsTable.setItems(incidentData);
    }

    @FXML
    public void openActionDialog() {
        selectedSubscriber = subscribersTable.getSelectionModel().getSelectedItem();
        if (selectedSubscriber == null) {
            showAlert("Please select a subscriber first.");
            return;
        }
        selectedSubscriberLabel.setText("Subscriber: " + selectedSubscriber.getFullName()
            + " — " + selectedSubscriber.getPhoneNumber());
        actionComboBox.getSelectionModel().selectFirst();
        actionDialog.setVisible(true);
    }

    @FXML
    public void closeActionDialog() {
        actionDialog.setVisible(false);
    }

    @FXML
    public void handleSubscriberAction() {
        String action = actionComboBox.getSelectionModel().getSelectedItem();
        if (action == null || selectedSubscriber == null) return;

        try {
            AccessLog log = new AccessLog();
            log.setStaffId(currentStaff.getId());
            log.setSubscriberId(selectedSubscriber.getId());
            log.setSessionId(1);
            log.setAction(action);
            accessLogDAO.logAccess(log);
            fraudService.analyseAccessLog(log);
            closeActionDialog();
            loadDashboardData();
            showAlert("Action '" + action + "' logged for " +
                selectedSubscriber.getFullName() + ". Fraud analysis complete.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error processing action.");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("TelcoGuard");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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