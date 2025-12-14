package com.my.klinikmanager;

import com.my.klinikmanager.manager.UserManager;
import com.my.klinikmanager.manager.PasienManager;
import com.my.klinikmanager.model.User;
import com.my.klinikmanager.model.Pasien;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class RegisterController {

    @FXML private TextField namaField;
    @FXML private TextField emailField;
    @FXML private TextField telpField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private UserManager userManager = new UserManager();
    private PasienManager pasienManager = new PasienManager();

    @FXML
    public void handleRegister(ActionEvent event) {
        String nama = namaField.getText().trim();
        String email = emailField.getText().trim();
        String telp = telpField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Nama, username, password wajib diisi.");
            return;
        }

        User user = new User(
            0,
            username,
            password,
            nama,
            email,
            telp,
            "Pasien"
        );

        boolean ok = userManager.insert(user);
        if (ok) {
            Pasien p = new Pasien();
            p.setId(user.getId());
            p.setTanggalLahir(null);
            p.setAlamat("");
            p.setGender(null);
            pasienManager.insert(p);

            statusLabel.setText("Register berhasil. Silakan login.");
            try {
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/login.fxml"))));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            statusLabel.setText("Register gagal. Cek username/DB.");
        }
    }

    @FXML
    public void goToLogin(ActionEvent event) {
        try {
            Stage st = (Stage) ((Node) event.getSource()).getScene().getWindow();
            st.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/login.fxml"))));
        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Gagal kembali ke login.");
        }
    }
}
