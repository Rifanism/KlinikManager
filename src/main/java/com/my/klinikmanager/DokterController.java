package com.my.klinikmanager;

import com.my.klinikmanager.manager.JadwalManager;
import com.my.klinikmanager.manager.KunjunganManager;
import com.my.klinikmanager.manager.PasienManager;
import com.my.klinikmanager.manager.UserManager;
import com.my.klinikmanager.model.JadwalDokter;
import com.my.klinikmanager.model.Kunjungan;
import com.my.klinikmanager.model.Pasien;
import com.my.klinikmanager.model.User;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DokterController {

    @FXML private StackPane contentStack;
    @FXML private VBox homePane;
    @FXML private VBox jadwalPane;
    @FXML private VBox kunjunganPane;
    @FXML private VBox buatPane;
    @FXML private VBox pasienPane;
    @FXML private VBox passwordPane;
    @FXML private Label greetLabel;

    @FXML private TableView<JadwalDokter> jadwalTable;
    @FXML private TableColumn<JadwalDokter, String> colHari;
    @FXML private TableColumn<JadwalDokter, Object> colMulai;
    @FXML private TableColumn<JadwalDokter, Object> colSelesai;

    @FXML private TableView<Kunjungan> kunjunganTable;
    @FXML private TableColumn<Kunjungan, Integer> colKunjunganId;
    @FXML private TableColumn<Kunjungan, String> colKunjunganPasien;
    @FXML private TableColumn<Kunjungan, Object> colKunjunganTanggal;
    @FXML private TableColumn<Kunjungan, Object> colKunjunganJam;
    @FXML private TableColumn<Kunjungan, String> colKunjunganStatus;
    @FXML private TableColumn<Kunjungan, String> colKunjunganKeluhan;

    @FXML private TableView<Pasien> pasienTable;
    @FXML private TableColumn<Pasien, Integer> colPasienId;
    @FXML private TableColumn<Pasien, String> colPasienNama;
    @FXML private TableColumn<Pasien, String> colPasienEmail;
    @FXML private TableColumn<Pasien, String> colPasienPhone;
    @FXML private TableColumn<Pasien, String> colPasienGender;
    @FXML private TableColumn<Pasien, String> colPasienAlamat;

    @FXML private TextField cariPasienField;
    @FXML private Label pasienStatus;

    @FXML private TextField buatPasienIdField;
    @FXML private DatePicker buatTanggalPicker;
    @FXML private TextField buatJamField;
    @FXML private TextArea buatKeluhanArea;
    @FXML private Label buatStatus;

    @FXML private PasswordField oldPassField;
    @FXML private PasswordField newPassField;
    @FXML private Label passStatus;

    private final JadwalManager jadwalManager = new JadwalManager();
    private final KunjunganManager kunjunganManager = new KunjunganManager();
    private final PasienManager pasienManager = new PasienManager();
    private final UserManager userManager = new UserManager();
    private final Map<Integer, String> pasienNameCache = new HashMap<>();
    private User currentUser;

    @FXML
    public void initialize() {
        currentUser = Session.getCurrentUser();
        if (currentUser == null || !"Dokter".equalsIgnoreCase(currentUser.getRole())) {
            redirectToLogin(null);
            return;
        }
        greetLabel.setText("Halo " + currentUser.getName());
        setupTables();
        showHome(null);
    }

    private void setupTables() {
        jadwalTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        kunjunganTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);
        pasienTable.setColumnResizePolicy(TableView.UNCONSTRAINED_RESIZE_POLICY);

        setSameWidth(140, colHari, colMulai, colSelesai);

        colHari.setCellValueFactory(new PropertyValueFactory<>("hari"));
        colMulai.setCellValueFactory(new PropertyValueFactory<>("jamMulai"));
        colSelesai.setCellValueFactory(new PropertyValueFactory<>("jamSelesai"));
        colHari.setStyle("-fx-alignment: CENTER;");
        colMulai.setStyle("-fx-alignment: CENTER;");
        colSelesai.setStyle("-fx-alignment: CENTER;");

        setSameWidth(140, colKunjunganId, colKunjunganPasien, colKunjunganTanggal, colKunjunganJam, colKunjunganStatus, colKunjunganKeluhan);

        colKunjunganId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colKunjunganPasien.setCellValueFactory(new PropertyValueFactory<>("pasienNama"));
        colKunjunganTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colKunjunganJam.setCellValueFactory(new PropertyValueFactory<>("jam"));
        colKunjunganStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colKunjunganKeluhan.setCellValueFactory(new PropertyValueFactory<>("keluhan"));
        colKunjunganId.setStyle("-fx-alignment: CENTER;");
        colKunjunganPasien.setStyle("-fx-alignment: CENTER;");
        colKunjunganTanggal.setStyle("-fx-alignment: CENTER;");
        colKunjunganJam.setStyle("-fx-alignment: CENTER;");
        colKunjunganStatus.setStyle("-fx-alignment: CENTER;");
        colKunjunganKeluhan.setStyle("-fx-alignment: CENTER;");

        setSameWidth(140, colPasienId, colPasienNama, colPasienEmail, colPasienPhone, colPasienGender, colPasienAlamat);

        colPasienId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPasienNama.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPasienEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPasienPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colPasienGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colPasienAlamat.setCellValueFactory(new PropertyValueFactory<>("alamat"));
        colPasienId.setStyle("-fx-alignment: CENTER;");
        colPasienNama.setStyle("-fx-alignment: CENTER;");
        colPasienEmail.setStyle("-fx-alignment: CENTER;");
        colPasienPhone.setStyle("-fx-alignment: CENTER;");
        colPasienGender.setStyle("-fx-alignment: CENTER;");
        colPasienAlamat.setStyle("-fx-alignment: CENTER;");

        refreshJadwal();
        refreshKunjungan();
        refreshPasien(null);
    }

    private void switchPane(VBox target) {
        for (Node n : contentStack.getChildren()) {
            n.setVisible(n == target);
            n.setManaged(n == target);
        }
    }

    @FXML
    private void showHome(ActionEvent e) {
        switchPane(homePane);
    }

    @FXML
    private void showJadwal(ActionEvent e) {
        switchPane(jadwalPane);
        refreshJadwal();
    }

    @FXML
    private void showKunjungan(ActionEvent e) {
        switchPane(kunjunganPane);
        refreshKunjungan();
    }

    @FXML
    private void showBuatKunjungan(ActionEvent e) {
        switchPane(buatPane);
        buatStatus.setText("");
    }

    @FXML
    private void showCariPasien(ActionEvent e) {
        switchPane(pasienPane);
        refreshPasien(cariPasienField.getText());
    }

    @FXML
    private void showDaftarPasien(ActionEvent e) {
        switchPane(pasienPane);
        cariPasienField.clear();
        refreshPasien(null);
    }

    @FXML
    private void showPassword(ActionEvent e) {
        switchPane(passwordPane);
        passStatus.setText("");
    }

    private void refreshJadwal() {
        List<JadwalDokter> list = jadwalManager.getByDokterId(currentUser.getId());
        jadwalTable.setItems(FXCollections.observableArrayList(list));
    }

    private void refreshKunjungan() {
        List<Kunjungan> list = kunjunganManager.getByDokterId(currentUser.getId());
        injectPasienNama(list);
        kunjunganTable.setItems(FXCollections.observableArrayList(list));
    }

    private void refreshPasien(String keyword) {
        List<Pasien> list = pasienManager.getAll();
        if (keyword != null && !keyword.trim().isEmpty()) {
            String key = keyword.toLowerCase();
            list = list.stream()
                    .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(key))
                    .collect(java.util.stream.Collectors.toList());
        }
        pasienTable.setItems(FXCollections.observableArrayList(list));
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

    private void injectPasienNama(List<Kunjungan> list) {
        for (Kunjungan k : list) {
            String nama = pasienNameCache.computeIfAbsent(k.getPasienId(), this::ambilNamaPasien);
            k.setPasienNama(nama);
        }
    }

    private String ambilNamaPasien(int pasienId) {
        User pasien = userManager.getById(pasienId);
        return pasien != null ? pasien.getName() : "Pasien #" + pasienId;
    }

    @FXML
    private void handleCariPasien() {
        refreshPasien(cariPasienField.getText());
    }

    @FXML
    private void handleBuatKunjungan() {
        buatStatus.setText("");
        try {
            int pasienId = Integer.parseInt(buatPasienIdField.getText().trim());
            LocalDate tgl = buatTanggalPicker.getValue();
            String jamText = buatJamField.getText().trim();
            String keluhan = buatKeluhanArea.getText();

            if (tgl == null || jamText.isEmpty()) {
                buatStatus.setText("Tanggal dan jam wajib diisi.");
                return;
            }

            LocalTime jam = LocalTime.parse(jamText, DateTimeFormatter.ofPattern("HH:mm"));

            Kunjungan k = new Kunjungan(
                    0,
                    pasienId,
                    currentUser.getId(),
                    tgl,
                    jam,
                    keluhan,
                    "",
                    "",
                    "Jadwal"
            );

            boolean ok = kunjunganManager.insert(k);
            if (ok) {
                buatStatus.setText("Kunjungan tersimpan.");
                refreshKunjungan();
                buatPasienIdField.clear();
                buatTanggalPicker.setValue(null);
                buatJamField.clear();
                buatKeluhanArea.clear();
            } else {
                buatStatus.setText("Gagal menyimpan kunjungan.");
            }
        } catch (NumberFormatException ex) {
            buatStatus.setText("ID Pasien harus angka.");
        } catch (DateTimeParseException ex) {
            buatStatus.setText("Format jam HH:mm.");
        }
    }

    @FXML
    private void handleChangePassword() {
        String oldPass = oldPassField.getText();
        String newPass = newPassField.getText();
        if (newPass == null || newPass.isEmpty()) {
            passStatus.setText("Password baru wajib diisi.");
            return;
        }
        if (!currentUser.getPassword().equals(oldPass)) {
            passStatus.setText("Password lama salah.");
            return;
        }
        boolean ok = userManager.updatePassword(currentUser.getId(), newPass);
        if (ok) {
            currentUser.setPassword(newPass);
            Session.setCurrentUser(currentUser);
            passStatus.setText("Password diubah.");
            oldPassField.clear();
            newPassField.clear();
        } else {
            passStatus.setText("Gagal mengubah password.");
        }
    }

    @FXML
    private void logout(ActionEvent e) {
        Session.clear();
        redirectToLogin(e);
    }

    private void redirectToLogin(ActionEvent e) {
        try {
            Stage st;
            if (e != null) {
                st = (Stage)((Node)e.getSource()).getScene().getWindow();
            } else {
                st = (Stage) contentStack.getScene().getWindow();
            }
            st.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/my/klinikmanager/login.fxml"))));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
