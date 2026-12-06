package com.mycompany.smartjastip.controller;

import com.mycompany.smartjastip.view.DialogHelper;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Controller untuk halaman login admin ({@code LoginView.fxml}).
 * Menangani validasi input login, verifikasi kredensial admin, efek interaksi mouse,
 * serta reset form melalui tombol maupun shortcut keyboard {@code ESC}.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class LoginController {
    // Konstanta kredensial & gaya CSS (penerapan Introduce Constant untuk menghindari magic string)
    private static final String USERNAME_ADMIN = "admin";
    private static final String PASSWORD_ADMIN = "1234";
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final String STYLE_BTN_NORMAL =
            "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_BTN_HOVER =
            "-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String STYLE_INFO_DEFAULT = "-fx-font-size: 11px; -fx-text-fill: #666666;";
    private static final String STYLE_INFO_ERROR = "-fx-font-size: 11px; -fx-text-fill: #dc2626;";
    private static final String STYLE_INFO_SHORTCUT = "-fx-font-size: 11px; -fx-text-fill: #0284c7;";
    private static final String TIPS_DEFAULT = "Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.";

    // Komponen UI dari LoginView.fxml yang disuntikkan otomatis oleh FXMLLoader (@FXML)
    @FXML private TextField tfUsername;
    @FXML private PasswordField pfPassword;
    @FXML private Button btnLogin;
    @FXML private Label lblInfoLogin;

    // Callback menuju SmartJastip.tampilkanDashboard() agar Controller tetap terpisah dari manajemen Stage
    private Consumer<String> onLoginSuccess;

    /**
     * Dipanggil otomatis oleh FXMLLoader setelah seluruh field {@code @FXML} selesai diinjeksi.
     */
    @FXML
    public void initialize() {
        // Memberikan efek visual hover saat kursor diarahkan ke tombol Masuk
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle(STYLE_BTN_HOVER));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle(STYLE_BTN_NORMAL));
    }

    /**
     * Menerima callback dari Bootstrapper ({@code SmartJastip}) untuk berpindah ke Dashboard saat login sukses.
     *
     * @param onLoginSuccess fungsi penerima nama admin yang berhasil login
     */
    public void setOnLoginSuccess(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }

    // Memindahkan fokus ke kolom password saat pengguna menekan Enter di kolom username
    @FXML
    private void handleFocusPassword() {
        pfPassword.requestFocus();
    }

    // Menangani event tombol Masuk atau Enter pada kolom password
    @FXML
    private void handleLogin() {
        // Reset border merah dari percobaan login sebelumnya
        tfUsername.setStyle("");
        pfPassword.setStyle("");
        String user = tfUsername.getText().trim();
        String pass = pfPassword.getText();

        // Validasi Presence: pastikan kedua kolom tidak kosong sebelum cek kredensial
        if (user.isEmpty() || pass.isEmpty()) {
            if (user.isEmpty()) {
                tfUsername.setStyle(STYLE_ERROR_BORDER);
            }
            if (pass.isEmpty()) {
                pfPassword.setStyle(STYLE_ERROR_BORDER);
            }
            lblInfoLogin.setText("Username dan password wajib diisi!");
            lblInfoLogin.setStyle(STYLE_INFO_ERROR);
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Login",
                    "Kolom Username dan Password tidak boleh kosong.");
            return;
        }

        // Cocokkan kredensial admin dan jalankan callback jika berhasil
        if (user.equalsIgnoreCase(USERNAME_ADMIN) && pass.equals(PASSWORD_ADMIN)) {
            bersihkanField(TIPS_DEFAULT, STYLE_INFO_DEFAULT);
            if (onLoginSuccess != null) {
                onLoginSuccess.accept(user);
            }
        } else {
            tfUsername.setStyle(STYLE_ERROR_BORDER);
            pfPassword.setStyle(STYLE_ERROR_BORDER);
            lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
            lblInfoLogin.setStyle(STYLE_INFO_ERROR);
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                    "Username atau password salah. Gunakan 'admin' dan '1234'.");
        }
    }

    // Menangani klik tombol Reset pada form login
    @FXML
    private void handleReset() {
        bersihkanField("Form login telah dibersihkan.", STYLE_INFO_DEFAULT);
    }

    /**
     * Dipanggil oleh {@code SmartJastip} ketika pengguna menekan tombol shortcut {@code ESC}.
     */
    public void handleShortcutReset() {
        bersihkanField("Shortcut [ESC] ditekan: Form direset.", STYLE_INFO_SHORTCUT);
    }

    // Helper privat (Extract Method) untuk menghindari duplikasi kode pembersihan form
    private void bersihkanField(String pesanInfo, String styleInfo) {
        tfUsername.clear();
        pfPassword.clear();
        tfUsername.setStyle("");
        pfPassword.setStyle("");
        lblInfoLogin.setText(pesanInfo);
        lblInfoLogin.setStyle(styleInfo);
    }
}
