package com.mycompany.smartjastip;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SmartJastip extends Application {

    private TokoJastip jastipan;
    private Stage primaryStage;
    private Scene sceneLogin;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        jastipan = new TokoJastip("Smart Jastip K-Pop (Seoul to Indo)");
        jastipan.bukaJastipan();
        jastipan.muatDataDariFile();

        if (jastipan.getJumlahKoleksi() == 0) {
            jastipan.tambahKoleksi(new Album("ALB-01", "New Wave", "TREASURE", 285000, 650, "Ice Ver.", true));
            jastipan.tambahKoleksi(new Album("ALB-02", "Choom", "BABYMONSTER", 240000, 420, "Metallic Ver.", true));
            jastipan.tambahKoleksi(new Lightstick("LS-01", "Teulight", "TREASURE", 850000, 480, "Ver 2", true));
            jastipan.tambahKoleksi(new Lightstick("LS-02", "Bbyongbong", "BLACKPINK", 990000, 390, "Special Edition", true));
            jastipan.tambahKoleksi(new Photocard("PC-01", "Choom", "BABYMONSTER", 175000, 25, "Ahyeon", "Plushie Keyring Ver."));
        }

        if (jastipan.getDataMember().isEmpty()) {
            jastipan.tambahMember(new Member("CUST-001", "Saffanah Azzahra", "saffanah@unila.ac.id"));
            jastipan.tambahMember(new Member("CUST-002", "Jung Ahyeon", "ahyeon@yg.kr"));
            jastipan.tambahMember(new Member("CUST-003", "Enami Asa", "asa@yg.kr"));
        }

        sceneLogin = buatSceneLogin();

        primaryStage.setTitle("Smart Jastip K-Pop - Login Admin");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(440);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            boolean setujuKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Konfirmasi Keluar",
                    "Tutup Aplikasi Smart Jastip",
                    "Apakah Anda yakin ingin keluar?\nSeluruh data akan disimpan otomatis ke data_jastip.dat.");
            if (setujuKeluar) {
                jastipan.simpanDataKeFile();
                System.out.println("Aplikasi Smart Jastip ditutup. Data otomatis tersimpan.");
            } else {
                event.consume();
            }
        });

        primaryStage.show();
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("SMART JASTIP K-POP");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");
        Label lblSubjudul = new Label("Silakan login menggunakan akun admin (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 440, 320);

        Runnable aksiLogin = () -> {
            tfUsername.setStyle("");
            pfPassword.setStyle("");
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                if (user.isEmpty()) tfUsername.setStyle("-fx-border-color: #dc2626;");
                if (pass.isEmpty()) pfPassword.setStyle("-fx-border-color: #dc2626;");
                lblInfoLogin.setText("Username dan password wajib diisi!");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Login",
                        "Kolom Username dan Password tidak boleh kosong.");
                return;
            }

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
                bukaDashboard(user);
            } else {
                tfUsername.setStyle("-fx-border-color: #dc2626;");
                pfPassword.setStyle("-fx-border-color: #dc2626;");
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                        "Username atau password salah. Gunakan 'admin' dan '1234'.");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        tfUsername.setOnAction(event -> pfPassword.requestFocus());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            tfUsername.setStyle("");
            pfPassword.setStyle("");
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        btnLogin.setOnMouseEntered(event ->
                btnLogin.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
                btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                tfUsername.setStyle("");
                pfPassword.setStyle("");
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    private void bukaDashboard(String namaAdmin) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/mycompany/smartjastip/DashboardView.fxml"));
            Parent rootDashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(jastipan, namaAdmin, this::kembaliKeLogin);

            Scene sceneDashboard = new Scene(rootDashboard, 980, 680);

            sceneDashboard.setOnKeyPressed(event -> {
                if (event.isControlDown() && event.getCode() == KeyCode.S) {
                    controller.handleSimpanData();
                }
            });

            primaryStage.setTitle("Smart Jastip K-Pop - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(920);
            primaryStage.setMinHeight(620);
            primaryStage.setWidth(980);
            primaryStage.setHeight(700);
            primaryStage.centerOnScreen();

        } catch (IOException | NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat Tampilan",
                    "DashboardView.fxml gagal dimuat",
                    "Pastikan file berada di resources/com/mycompany/smartjastip/DashboardView.fxml.\nDetail: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Membuka Dashboard", e.getMessage());
            e.printStackTrace();
        }
    }

    private void kembaliKeLogin() {
        primaryStage.setTitle("Smart Jastip K-Pop - Login Admin");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(440);
        primaryStage.setMinHeight(320);
        primaryStage.setWidth(440);
        primaryStage.setHeight(330);
        primaryStage.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}