package com.mycompany.smartjastip;

import com.mycompany.smartjastip.controller.DashboardController;
import com.mycompany.smartjastip.controller.LoginController;
import com.mycompany.smartjastip.model.*;
import com.mycompany.smartjastip.view.DialogHelper;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 * Titik masuk utama (Bootstrapper) aplikasi desktop Smart Jastip K-Pop berbasis JavaFX MVC.
 * Kelas ini berperan sebagai koordinator awal untuk memuat Model dari penyimpanan permanen,
 * memuat tampilan View (.fxml) dengan {@link FXMLLoader} non-statis, dan menyuntikkan
 * dependensi (Dependency Injection) ke masing-masing Controller.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class SmartJastip extends Application {
    // Konstanta lokasi berkas FXML di folder resources (mencegah magic string berulang)
    private static final String PATH_LOGIN_FXML = "/fxml/LoginView.fxml";
    private static final String PATH_DASHBOARD_FXML = "/fxml/DashboardView.fxml";

    // Satu instance Model tunggal (Single Source of Truth) yang dibagikan ke seluruh halaman
    private TokoJastip jastipan;
    private Stage primaryStage;

    /**
     * Method utama siklus hidup JavaFX yang dijalankan setelah aplikasi diluncurkan.
     *
     * @param stage jendela utama (Stage) aplikasi JavaFX
     */
    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // TAHAP 1 (Inisialisasi Model): Buat objek TokoJastip dan buka gudang transit
        this.jastipan = new TokoJastip("Smart Jastip K-Pop (Seoul to Indo)");
        this.jastipan.bukaJastipan();

        // TAHAP 2 (Deserialisasi File I/O): Muat data barang & member tersimpan dari data_jastip.dat
        try {
            jastipan.muatDataDariFile();
        } catch (IOException | ClassNotFoundException e) {
            // Jika file rusak atau kelas tidak cocok, tampilkan peringatan tanpa membuat aplikasi crash
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Peringatan Muat Data",
                    "Gagal memuat data awal dari berkas: " + e.getMessage());
        }

        // TAHAP 3 (Seeding Data Awal): Isi data contoh hanya jika katalog/member masih kosong
        inisialisasiDataAwalJikaKosong();

        // TAHAP 4 (WindowEvent): Tangani aksi tombol [X] jendela untuk simpan otomatis sebelum keluar
        primaryStage.setOnCloseRequest(event -> {
            boolean setujuKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Konfirmasi Keluar",
                    "Tutup Aplikasi Smart Jastip",
                    "Apakah Anda yakin ingin keluar?\nSeluruh data akan disimpan otomatis ke data_jastip.dat.");
            if (setujuKeluar) {
                try {
                    jastipan.simpanDataKeFile();
                } catch (IOException e) {
                    DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan",
                            "Data gagal disimpan saat menutup aplikasi: " + e.getMessage());
                }
            } else {
                // Batalkan penutupan jendela apabila pengguna memilih Cancel
                event.consume();
            }
        });

        // TAHAP 5: Tampilkan halaman pertama yaitu Login Admin
        tampilkanLogin();
        primaryStage.show();
    }

    // Mengisi data dummy awal agar aplikasi langsung siap didemokan saat pertama kali dibuka
    private void inisialisasiDataAwalJikaKosong() {
        if (jastipan.getJumlahKoleksi() == 0) {
            jastipan.tambahKoleksi(new Album("ALB-01", "New Wave", "TREASURE", 285000, 650, "Ice Ver.", true));
            jastipan.tambahKoleksi(new Album("ALB-02", "Choom", "BABYMONSTER", 240000, 420, "Metallic Ver.", true));
            jastipan.tambahKoleksi(new Lightstick("LS-01", "Teulight", "TREASURE", 850000, 480, "Ver 2", true));
            jastipan.tambahKoleksi(new Lightstick("LS-02", "Bbyongbong", "BLACKPINK", 990000, 390, "Special Edition", true));
            jastipan.tambahKoleksi(new Photocard("PC-01", "Choom", "BABYMONSTER", 175000, 25, "Ahyeon", "Plushie Keyring Ver."));
        }
        if (jastipan.getJumlahMember() == 0) {
            jastipan.tambahMember(new Member("CUST-001", "Saffanah Azzahra", "saffanah@unila.ac.id"));
            jastipan.tambahMember(new Member("CUST-002", "Jung Ahyeon", "ahyeon@yg.kr"));
            jastipan.tambahMember(new Member("CUST-003", "Enami Asa", "asa@yg.kr"));
        }
    }

    // Memuat LoginView.fxml via FXMLLoader non-statis dan menyuntikkan callback perpindahan ke Dashboard
    private void tampilkanLogin() {
        try {
            // Gunakan instance new FXMLLoader(...) agar kita bisa mengambil referensi Controllernya
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_LOGIN_FXML));
            Parent root = loader.load();

            // Ambil LoginController lalu pasang callback saat login sukses -> panggil tampilkanDashboard
            LoginController controller = loader.getController();
            controller.setOnLoginSuccess(this::tampilkanDashboard);

            Scene sceneLogin = new Scene(root, 440, 320);

            // KeyEvent: Tekan tombol ESC pada scene login untuk mereset form melalui Controller
            sceneLogin.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ESCAPE) {
                    controller.handleShortcutReset();
                }
            });

            primaryStage.setTitle("Smart Jastip K-Pop - Login Admin");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(440);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(440);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Memuat View",
                    "Gagal memuat LoginView.fxml: " + e.getMessage());
        }
    }

    // Memuat DashboardView.fxml dan menyuntikkan Model (jastipan) ke DashboardController (Dependency Injection)
    private void tampilkanDashboard(String namaAdmin) {
        try {
            // Memuat berkas FXML View secara deklaratif dan menginstansiasi DashboardController otomatis
            FXMLLoader loader = new FXMLLoader(getClass().getResource(PATH_DASHBOARD_FXML));
            Parent root = loader.load();

            // Dependency Injection: Suntikkan objek Model tunggal (jastipan) & callback logout ke Controller
            DashboardController controller = loader.getController();
            controller.initData(jastipan, namaAdmin, this::tampilkanLogin);

            Scene sceneDashboard = new Scene(root, 980, 680);

            // Accelerator Global: Shortcut Ctrl+S kapan saja untuk memicu simpanDataKeFile() via Controller
            sceneDashboard.getAccelerators().put(
                    new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN),
                    controller::handleSimpanData
            );

            primaryStage.setTitle("Smart Jastip K-Pop - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(920);
            primaryStage.setMinHeight(620);
            primaryStage.setWidth(980);
            primaryStage.setHeight(700);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Memuat View",
                    "Gagal memuat DashboardView.fxml: " + e.getMessage());
        }
    }

    /**
     * Titik masuk eksekusi JVM untuk menjalankan JavaFX Application Thread.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        launch(args);
    }
}
