# SmartJastip — Aplikasi Manajemen Jasa Titip K-Pop (JavaFX MVC)

Aplikasi desktop berbasis JavaFX untuk mengelola katalog barang jasa titip K-Pop (`Album`, `Lightstick`, `Photocard`), data member (`Pelanggan`/`Member`), layanan inspeksi & asuransi, serta transaksi pemesanan dengan penerapan prinsip **Separation of Concerns (SoC)**, arsitektur **Model-View-Controller (MVC)**, dan persistensi data berbasis **File I/O** (`.dat` dan `.txt`).

## Arsitektur Paket (MVC)
- `com.mycompany.smartjastip` — Bootstrapper aplikasi (`Launcher`, `SmartJastip`) untuk inisialisasi Model dan *Dependency Injection* ke Controller.
- `com.mycompany.smartjastip.model` — Entitas domain (`BarangJastip`, `Album`, `Lightstick`, `Photocard`, `Pelanggan`, `Member`, `GudangPenyimpanan`, `RuangTransaksi`), interface (`DapatDiinspeksi`, `DapatDiasuransikan`), exception bisnis (`BarangTidakDitemukanException`), layanan transaksi (`TransaksiJastip`), serta pengelola data/File I/O (`TokoJastip`, `Jastipan`).
- `com.mycompany.smartjastip.view` — Utilitas dialog UI (`DialogHelper`) serta tampilan deklaratif FXML pada `src/main/resources/fxml/` (`LoginView.fxml`, `DashboardView.fxml`).
- `com.mycompany.smartjastip.controller` — Pengendali interaksi pengguna, validasi form, dan sinkronisasi View (`LoginController`, `DashboardController`).
- `com.mycompany.smartjastip.test` — Pengujian unit dan integrasi lapisan Model (`ModelTest`).

## Prasyarat Sistem
- Java Development Kit (JDK) 26 atau sesuai konfigurasi `pom.xml`
- JavaFX 21 (dikelola melalui Maven)
- Apache Maven / IDE (NetBeans, IntelliJ IDEA, atau VS Code)

## Cara Menjalankan Aplikasi & Pengujian
1. Jalankan aplikasi JavaFX menggunakan Maven:
   ```bash
   mvn clean javafx:run
   ```
2. Jalankan pengujian lapisan Model (`ModelTest.java`) dengan opsi VM `-ea` (*Enable Assertions*) untuk memverifikasi seluruh skenario unit & integrasi tanpa GUI.