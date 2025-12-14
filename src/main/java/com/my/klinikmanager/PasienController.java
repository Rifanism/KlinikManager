package com.my.klinikmanager;

import com.my.klinikmanager.manager.KunjunganManager;
import com.my.klinikmanager.manager.PasienManager;
import com.my.klinikmanager.manager.UserManager;
import com.my.klinikmanager.model.Kunjungan;
import com.my.klinikmanager.model.Pasien;
import com.my.klinikmanager.model.User;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PasienController {

    @FXML private StackPane contentStack;
    @FXML private VBox homePane;
    @FXML private VBox jadwalPane;
    @FXML private VBox batalPane;
    @FXML private VBox passwordPane;
    @FXML private VBox biodataPane;
    @FXML private Label greetLabel;

    @FXML private TableView<Kunjungan> jadwalTable;
    @FXML private TableColumn<Kunjungan, Object> colTanggal;
    @FXML private TableColumn<Kunjungan, Object> colJam;
    @FXML private TableColumn<Kunjungan, String> colDokter;
    @FXML private TableColumn<Kunjungan, String> colStatus;
    @FXML private TableColumn<Kunjungan, String> colKeluhan;

    @FXML private TableView<Kunjungan> batalTable;
    @FXML private TableColumn<Kunjungan, Integer> colBatalId;
    @FXML private TableColumn<Kunjungan, Object> colBatalTanggal;
    @FXML private TableColumn<Kunjungan, Object> colBatalJam;
    @FXML private TableColumn<Kunjungan, String> colBatalStatus;

    @FXML private PasswordField oldPassField;
    @FXML private PasswordField newPassField;
    @FXML private Label passStatus;

    @FXML private ComboBox<String> statusUpdateBox;
    @FXML private Label statusUpdateLabel;

    @FXML private TextField namaField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField alamatField;
    @FXML private DatePicker lahirPicker;
    @FXML private ComboBox<String> genderBox;
    @FXML private Label biodataStatus;

    private final KunjunganManager kunjunganManager = new KunjunganManager();
    private final UserManager userManager = new UserManager();
    private final PasienManager pasienManager = new PasienManager();
    private final Map<Integer, String> dokterNameCache = new HashMap<>();
    private User currentUser;

    @FXML
    public void initialize() {
        currentUser = Session.getCurrentUser();
        if (currentUser == null || !"Pasien".equalsIgnoreCase(currentUser.getRole())) {
            redirectToLogin(null);
            return;
        }

        greetLabel.setText("Halo " + currentUser.getName());
        setupTables();
        setupGender();
        setupStatusChoices();
        showHome(null);
        loadBiodata();
    }

    private void setupGender() {
        genderBox.setItems(FXCollections.observableArrayList("L", "P"));
    }

    private void setupTables() {
        jadwalTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        batalTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        setSameWidth(140, colTanggal, colJam, colDokter, colStatus, colKeluhan);
        setSameWidth(140, colBatalId, colBatalTanggal, colBatalJam, colBatalStatus);

        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colJam.setCellValueFactory(new PropertyValueFactory<>("jam"));
        colDokter.setCellValueFactory(new PropertyValueFactory<>("dokterNama"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colKeluhan.setCellValueFactory(new PropertyValueFactory<>("keluhan"));
        colTanggal.setStyle("-fx-alignment: CENTER;");
        colJam.setStyle("-fx-alignment: CENTER;");
        colDokter.setStyle("-fx-alignment: CENTER;");
        colStatus.setStyle("-fx-alignment: CENTER;");
        colKeluhan.setStyle("-fx-alignment: CENTER;");

        colBatalId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colBatalTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colBatalJam.setCellValueFactory(new PropertyValueFactory<>("jam"));
        colBatalStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colBatalId.setStyle("-fx-alignment: CENTER;");
        colBatalTanggal.setStyle("-fx-alignment: CENTER;");
        colBatalJam.setStyle("-fx-alignment: CENTER;");
        colBatalStatus.setStyle("-fx-alignment: CENTER;");

        refreshJadwal();
        refreshBatal();
    }

    private void setupStatusChoices() {
        statusUpdateBox.setItems(FXCollections.observableArrayList("Jadwal", "Selesai", "Batal"));
    }

    private void setColumnWidth(int width, TableColumn<?, ?>... cols) {
        for (TableColumn<?, ?> c : cols) {
            c.setPrefWidth(width);
            c.setMinWidth(width);
            c.setMaxWidth(width);
            c.setResizable(false);
        }
    }

    private void setSameWidth(int width, TableColumn<?, ?>... cols) {
        for (TableColumn<?, ?> c : cols) {
            c.setPrefWidth(width);
            c.setMinWidth(width);
            c.setMaxWidth(width);
            c.setResizable(false);
        }
    }

    private void refreshJadwal() {
        List<Kunjungan> list = kunjunganManager.getByPasienId(currentUser.getId());
        injectDokterNama(list);
        ObservableList<Kunjungan> data = FXCollections.observableArrayList(list);
        jadwalTable.setItems(data);
    }

    private void refreshBatal() {
        List<Kunjungan> list = kunjunganManager.getByPasienId(currentUser.getId());
        injectDokterNama(list);
        ObservableList<Kunjungan> data = FXCollections.observableArrayList(list);
        batalTable.setItems(data);
    }

    @FXML
    private void showJadwal(ActionEvent e) {
        switchPane(jadwalPane);
        refreshJadwal();
    }

    @FXML
    private void showBatalkan(ActionEvent e) {
        switchPane(batalPane);
        refreshBatal();
    }

    @FXML
    private void showPassword(ActionEvent e) {
        switchPane(passwordPane);
    }

    @FXML
    private void showBiodata(ActionEvent e) {
        switchPane(biodataPane);
        loadBiodata();
    }

    @FXML
    private void showHome(ActionEvent e) {
        switchPane(homePane);
    }

    private void switchPane(VBox target) {
        for (Node n : contentStack.getChildren()) {
            n.setVisible(n == target);
            n.setManaged(n == target);
        }
    }

    private void injectDokterNama(List<Kunjungan> list) {
        for (Kunjungan k : list) {
            String nama = dokterNameCache.computeIfAbsent(k.getDokterId(), this::ambilNamaDokter);
            k.setDokterNama(nama);
        }
    }

    private String ambilNamaDokter(int dokterId) {
        User dokter = userManager.getById(dokterId);
        return dokter != null ? dokter.getName() : "Dokter #" + dokterId;
    }

    @FXML
    private void handleCancelVisit() {
        Kunjungan selected = batalTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            passStatus.setText("");
            biodataStatus.setText("");
            return;
        }
        boolean ok = kunjunganManager.updateStatus(selected.getId(), "Batal");
        if (ok) {
            refreshBatal();
            refreshJadwal();
        }
    }

    @FXML
    private void handleUpdateStatus() {
        statusUpdateLabel.setText("");
        Kunjungan selected = batalTable.getSelectionModel().getSelectedItem();
        String newStatus = statusUpdateBox.getValue();

        if (selected == null) {
            statusUpdateLabel.setText("Pilih kunjungan dulu.");
            return;
        }
        if (newStatus == null || newStatus.isEmpty()) {
            statusUpdateLabel.setText("Pilih status baru.");
            return;
        }

        boolean ok = kunjunganManager.updateStatus(selected.getId(), newStatus);
        if (ok) {
            selected.setStatus(newStatus);
            batalTable.refresh();
            refreshJadwal();
            statusUpdateLabel.setText("Status diperbarui.");
        } else {
            statusUpdateLabel.setText("Gagal memperbarui status.");
        }
    }

    @FXML
    private void handleChangePassword() {
        String oldPass = oldPassField.getText();
        String newPass = newPassField.getText();
        passStatus.setText("");

        if (oldPass == null || newPass == null || newPass.isEmpty()) {
            passStatus.setText("Password baru wajib diisi.");
            return;
        }

        if (!oldPass.equals(currentUser.getPassword())) {
            passStatus.setText("Password lama salah.");
            return;
        }

        boolean ok = userManager.updatePassword(currentUser.getId(), newPass);
        if (ok) {
            currentUser.setPassword(newPass);
            Session.setCurrentUser(currentUser);
            passStatus.setText("Password berhasil diubah.");
            oldPassField.clear();
            newPassField.clear();
        } else {
            passStatus.setText("Gagal mengubah password.");
        }
    }

    @FXML
    private void handleSaveBiodata() {
        biodataStatus.setText("");

        String nama = namaField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String alamat = alamatField.getText();
        String gender = genderBox.getValue();
        java.time.LocalDate lahir = lahirPicker.getValue();

        if (nama == null || nama.trim().isEmpty()) {
            biodataStatus.setText("Nama wajib diisi.");
            return;
        }

        User u = userManager.getById(currentUser.getId());
        if (u == null) {
            biodataStatus.setText("Data user tidak ditemukan.");
            return;
        }
        u.setName(nama);
        u.setEmail(email);
        u.setPhone(phone);
        userManager.update(u);

        Pasien p = new Pasien();
        p.setId(u.getId());
        p.setAlamat(alamat);
        p.setGender(gender);
        if (lahir != null) {
            p.setTanggalLahir(Date.valueOf(lahir));
        }

        pasienManager.update(p);

        currentUser = u;
        Session.setCurrentUser(u);
        biodataStatus.setText("Biodata tersimpan.");
    }

    private void loadBiodata() {
        User u = userManager.getById(currentUser.getId());
        if (u != null) {
            namaField.setText(u.getName());
            emailField.setText(u.getEmail());
            phoneField.setText(u.getPhone());
        }
        Pasien p = pasienManager.getById(currentUser.getId());
        if (p != null) {
            alamatField.setText(p.getAlamat());
            if (p.getTanggalLahir() != null) {
                lahirPicker.setValue(p.getTanggalLahir().toLocalDate());
            }
            genderBox.setValue(p.getGender());
        }
    }

    @FXML
    private void logout(ActionEvent e) {
        Session.clear();
        redirectToLogin(e);
    }

    private void redirectToLogin(ActionEvent e) {
        try {
            Stage s;
            if (e != null) {
                s = (Stage)((Node)e.getSource()).getScene().getWindow();
            } else {
                s = (Stage) contentStack.getScene().getWindow();
            }
            s.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/login.fxml"))));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
