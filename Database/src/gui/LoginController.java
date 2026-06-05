package gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Staff;
import service.AuthService;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        String employeeId = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (employeeId.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter both employee ID and password.");
            return;
        }

        try {
            Staff staff = authService.login(employeeId, password);
            if (staff != null) {
                loadDashboard(staff);
            }
        } catch (Exception e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private void loadDashboard(Staff staff) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
            Parent root = loader.load();
            DashboardController controller = loader.getController();
            controller.initData(staff);
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("TelcoGuard — Dashboard");
            stage.show();
        } catch (Exception e) {
            errorLabel.setText("Error loading dashboard.");
            e.printStackTrace();
        }
    }
}