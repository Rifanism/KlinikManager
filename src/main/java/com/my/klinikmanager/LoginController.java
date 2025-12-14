package com.my.klinikmanager;

import com.my.klinikmanager.manager.UserManager;
import com.my.klinikmanager.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.Parent;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private UserManager userManager = new UserManager();

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Isi username & password.");
            return;
        }

        User u = userManager.login(username, password);
        if (u == null) {
            statusLabel.setText("Username/password salah.");
            return;
        }

        statusLabel.setText("Login berhasil: " + u.getName());
        Session.setCurrentUser(u);

        try {
            Parent root;
            Scene scene = ((Node) event.getSource()).getScene();

            if ("Dokter".equalsIgnoreCase(u.getRole())) {
                root = FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/dokter_home.fxml"));
            } else if ("Admin".equalsIgnoreCase(u.getRole())) {
                root = FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/admin_home.fxml"));
            } else {
                root = FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/pasien_home.fxml"));
            }

            scene.setRoot(root);

        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Gagal membuka halaman berikutnya.");
        }


    }

    @FXML
    private void goToRegister(ActionEvent event) {
        try {
            Stage st = (Stage) ((Node) event.getSource()).getScene().getWindow();
            st.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/register.fxml"))));
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Gagal buka register.");
        }
    }
}
