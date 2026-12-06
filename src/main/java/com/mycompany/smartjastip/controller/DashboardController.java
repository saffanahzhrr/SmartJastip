package com.mycompany.smartjastip.controller;

import com.mycompany.smartjastip.model.*;
import com.mycompany.smartjastip.view.DialogHelper;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * Controller utama untuk halaman dashboard ({@code DashboardView.fxml}).
 * Berfungsi sebagai mediator (koordinator) antara tampilan View dan lapisan Model {@link TokoJastip}:
 * menangkap event pengguna, memvalidasi format input antarmuka, mendelegasikan logika bisnis
 * ke Model, serta menyinkronkan ulang komponen visual JavaFX.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class DashboardController {
    // Penerapan Refactoring Introduce Constant: mengganti magic string & magic number dengan konstanta
    private static final String STYLE_ERROR_BORDER = "-fx-border-color: #dc2626;";
    private static final double DISKON_SIMULASI_PERSEN = 10.0;
    private static final String LAYANAN_INSPEKSI = "Inspeksi Kondisi Barang";
    private static final String LAYANAN_ASURANSI = "Klaim Asuransi & Garansi";
    private static final String LAYANAN_SIMULASI = "Simulasi Harga + Diskon Member 10%";
    private static final List<String> DAFTAR_ASAL_RILIS = List.of(
            "Korea Selatan (Weverse/Ktown4u)",
            "Jepang (Tower Records/Universal)",
            "Event Pop-Up Store Seoul",
            "Fansign / Lucky Draw",
            "Pre-Order Umum"
    );
    private static final List<String> DAFTAR_LAYANAN = List.of(
            LAYANAN_INSPEKSI,
            LAYANAN_ASURANSI,
            LAYANAN_SIMULASI
    );

    // Referensi Model yang disuntikkan melalui initData() (Dependency Injection) dan callback logout
    private TokoJastip jastipan;
    private Runnable onLogoutCallback;

    // Menyimpan indeks asli barang di Model agar aksi klik/hapus tetap akurat saat Live Search aktif
    private final List<Integer> indeksTampil = new ArrayList<>();

    // --- KOMPONEN NAVBAR TOP & STATUS BAR BOTTOM ---
    @FXML private Label lblJudulToko;
    @FXML private Label lblAdminAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    // --- TAB 1: KOMPONEN MANAJEMEN KATALOG BARANG ---
    @FXML private ToggleGroup tgKategoriBarang;
    @FXML private RadioButton rbAlbum;
    @FXML private RadioButton rbLightstick;
    @FXML private RadioButton rbPhotocard;

    @FXML private TextField tfKode;
    @FXML private Label lblErrorKode;
    @FXML private TextField tfNama;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfGrup;
    @FXML private Label lblErrorGrup;
    @FXML private ComboBox<String> cbAsalRilis;
    @FXML private Label lblErrorAsalRilis;
    @FXML private TextField tfHarga;
    @FXML private Label lblErrorHarga;
    @FXML private TextField tfBerat;
    @FXML private Label lblErrorBerat;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus1;
    @FXML private TextField tfKhusus1;
    @FXML private Label lblErrorKhusus1;
    @FXML private Label lblKhusus2;
    @FXML private CheckBox chkOpsiKhusus;
    @FXML private TextField tfKhusus2;
    @FXML private Label lblErrorKhusus2;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkTersedia;

    @FXML private TextField tfCariBarang;
    @FXML private ListView<String> lvBarang;

    // --- TAB 2: KOMPONEN MANAJEMEN MEMBER ---
    @FXML private TextField tfIdMember;
    @FXML private Label lblErrorIdMember;
    @FXML private TextField tfNamaMember;
    @FXML private Label lblErrorNamaMember;
    @FXML private TextField tfEmailMember;
    @FXML private Label lblErrorEmailMember;
    @FXML private CheckBox chkSetujuSyarat;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvMember;

    // --- TAB 3: KOMPONEN TRANSAKSI & LOG ---
    @FXML private TextField tfIdMemberPinjam;
    @FXML private ComboBox<String> cbPilihBarang;
    @FXML private DatePicker dpTanggalTransaksi;
    @FXML private TextArea taLogTransaksi;

    /**
     * Dipanggil otomatis oleh FXMLLoader setelah komponen {@code @FXML} selesai disuntikkan.
     * Mengisi opsi ComboBox asal rilis serta tanggal default pada DatePicker.
     */
    @FXML
    public void initialize() {
        cbAsalRilis.getItems().addAll(DAFTAR_ASAL_RILIS);
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalTransaksi.setValue(LocalDate.now());
    }

    /**
     * Menerima injeksi objek Model ({@link TokoJastip}), nama admin aktif, dan callback logout
     * dari {@code SmartJastip}, kemudian menyegarkan seluruh tampilan Dashboard.
     *
     * @param toko      objek Model tunggal yang dibagikan di aplikasi
     * @param namaAdmin username admin yang sedang masuk
     * @param onLogout  callback untuk kembali ke halaman Login
     */
    public void initData(TokoJastip toko, String namaAdmin, Runnable onLogout) {
        this.jastipan = toko;
        this.onLogoutCallback = onLogout;
        lblJudulToko.setText(jastipan.getNamaJastipan().toUpperCase());
        lblAdminAktif.setText("Admin: " + namaAdmin);
        refreshSemuaTampilan();
    }

    // Menyesuaikan label, prompt text, dan komponen input khusus saat RadioButton kategori berubah
    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbAlbum.isSelected()) {
            konfigurasiFieldJenis("Contoh: ALB-04", "Contoh: DRIP",
                    "Versi Album:", "Contoh: Photobook Ver.",
                    "Benefit POB:", "Termasuk Benefit Pre-Order (POB)", true);
        } else if (rbLightstick.isSelected()) {
            konfigurasiFieldJenis("Contoh: LS-04", "Contoh: Teulight",
                    "Versi Generasi:", "Contoh: Ver 2",
                    "Bluetooth Sync:", "Support Bluetooth Sync Konser", true);
        } else {
            konfigurasiFieldJenis("Contoh: PC-02", "Contoh: DRIP Era",
                    "Nama Member:", "Contoh: Ahyeon",
                    "Jenis Event:", "", false);
        }
        // Bersihkan pesan error sisa pada field atribut khusus
        lblErrorKhusus1.setText("");
        tfKhusus1.setStyle("");
        lblErrorKhusus2.setText("");
        tfKhusus2.setStyle("");
    }

    // Extract Method: Menghindari duplikasi pengaturan prompt dan visibilitas CheckBox/TextField khusus
    private void konfigurasiFieldJenis(String promptKode, String promptNama,
            String label1, String prompt1, String label2, String teksCheckbox, boolean pakaiCheckbox) {
        tfKode.setPromptText(promptKode);
        tfNama.setPromptText(promptNama);
        lblKhusus1.setText(label1);
        tfKhusus1.setPromptText(prompt1);
        lblKhusus2.setText(label2);
        if (pakaiCheckbox) {
            chkOpsiKhusus.setText(teksCheckbox);
        }
        // Tampilkan CheckBox untuk Album/Lightstick, atau TextField untuk jenis event Photocard
        chkOpsiKhusus.setVisible(pakaiCheckbox);
        chkOpsiKhusus.setManaged(pakaiCheckbox);
        tfKhusus2.setVisible(!pakaiCheckbox);
        tfKhusus2.setManaged(!pakaiCheckbox);
    }

    // Satu handler ActionEvent untuk 2 tombol berbeda (dibedakan lewat getSource().getId())
    @FXML
    private void handleAksiBarang(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahBarang".equals(sumber.getId())) {
            prosesTambahBarang();
        } else if ("btnResetBarang".equals(sumber.getId())) {
            resetFormBarang();
            lblStatusBar.setText("Form barang jastip dibersihkan.");
        }
    }

    // KeyEvent: Memungkinkan admin menekan tombol Enter di form untuk langsung menyimpan barang
    @FXML
    private void handleKeyFormBarang(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahBarang();
        }
    }

    // Alur MVC lengkap: Validasi View -> Buat objek Domain -> Delegasi ke Model -> Perbarui View
    private void prosesTambahBarang() {
        // 1. Validasi kelengkapan kolom input di sisi antarmuka
        if (!validasiInputBarang()) {
            return;
        }
        try {
            // 2. Konversi input form menjadi objek turunan BarangJastip (Polymorphism)
            BarangJastip barangBaru = buatBarangDariForm();
            String namaTersimpan = barangBaru.getNamaBarang();
            String grupTersimpan = barangBaru.getNamaGrup();

            // 3. Delegasikan validasi duplikasi kode dan penyimpanan ke lapisan Model
            jastipan.tambahKoleksi(barangBaru);

            // 4. Segarkan tampilan dan tampilkan umpan balik sukses
            resetFormBarang();
            refreshSemuaTampilan();
            lblStatusBar.setText("Barang \"" + namaTersimpan + " (" + grupTersimpan + ")\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Barang jastip berhasil ditambahkan ke " + jastipan.getNamaJastipan() + ".");
        } catch (NumberFormatException e) {
            // Tangkap kesalahan jika kolom harga atau berat diisi huruf/bukan angka
            setErrorField(tfHarga, lblErrorHarga, "Pastikan harga & berat berupa angka valid.");
            setErrorField(tfBerat, lblErrorBerat, "Pastikan berat berupa angka bulat (gram).");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Harga harus berupa angka dan Berat harus berupa angka bulat (gram).");
        } catch (IllegalArgumentException e) {
            // Tangkap pelanggaran aturan bisnis dari Model (misal: harga <= 0, berat < 10g, kode duplikat)
            setErrorField(tfKode, lblErrorKode, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Data Tidak Memenuhi Ketentuan", e.getMessage());
        }
    }

    // Extract Method 1: Khusus memvalidasi presence, panjang karakter, dan rentang tanggal input barang
    private boolean validasiInputBarang() {
        bersihkanErrorBarang();
        boolean isValid = true;
        String kode = tfKode.getText().trim().toUpperCase();
        String nama = tfNama.getText().trim();
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();

        if (kode.isEmpty()) {
            setErrorField(tfKode, lblErrorKode, "Kode barang wajib diisi.");
            isValid = false;
        } else if (kode.length() < BarangJastip.PANJANG_MINIMAL_KODE) {
            setErrorField(tfKode, lblErrorKode,
                    "Kode minimal " + BarangJastip.PANJANG_MINIMAL_KODE + " karakter (cth: ALB-04).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama barang / era wajib diisi.");
            isValid = false;
        } else if (nama.length() < BarangJastip.PANJANG_MINIMAL_NAMA) {
            setErrorField(tfNama, lblErrorNama,
                    "Nama barang minimal " + BarangJastip.PANJANG_MINIMAL_NAMA + " karakter.");
            isValid = false;
        }

        if (tfGrup.getText().trim().isEmpty()) {
            setErrorField(tfGrup, lblErrorGrup, "Nama grup K-Pop wajib diisi.");
            isValid = false;
        }

        if (cbAsalRilis.getValue() == null) {
            cbAsalRilis.setStyle(STYLE_ERROR_BORDER);
            lblErrorAsalRilis.setText("Silakan pilih asal batch / store.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle(STYLE_ERROR_BORDER);
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (tfHarga.getText().trim().isEmpty()) {
            setErrorField(tfHarga, lblErrorHarga, "Harga barang wajib diisi.");
            isValid = false;
        }
        if (tfBerat.getText().trim().isEmpty()) {
            setErrorField(tfBerat, lblErrorBerat, "Berat (gram) wajib diisi.");
            isValid = false;
        }
        if (tfKhusus1.getText().trim().isEmpty()) {
            setErrorField(tfKhusus1, lblErrorKhusus1, "Kolom ini wajib diisi.");
            isValid = false;
        }
        if (rbPhotocard.isSelected() && tfKhusus2.getText().trim().isEmpty()) {
            setErrorField(tfKhusus2, lblErrorKhusus2, "Jenis event photocard wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Barang Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
        }
        return isValid;
    }

    // Extract Method 2: Membentuk instansiasi subclass BarangJastip sesuai pilihan RadioButton
    private BarangJastip buatBarangDariForm() {
        String kode = tfKode.getText().trim().toUpperCase();
        String nama = tfNama.getText().trim();
        String grup = tfGrup.getText().trim();
        double harga = Double.parseDouble(tfHarga.getText().trim());
        int berat = Integer.parseInt(tfBerat.getText().trim());
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();

        BarangJastip barangBaru;
        if (rbAlbum.isSelected()) {
            barangBaru = new Album(kode, nama, grup, harga, berat, khusus1, chkOpsiKhusus.isSelected());
        } else if (rbLightstick.isSelected()) {
            barangBaru = new Lightstick(kode, nama, grup, harga, berat, khusus1, chkOpsiKhusus.isSelected());
        } else {
            barangBaru = new Photocard(kode, nama, grup, harga, berat, khusus1, khusus2);
        }

        // Lengkapi metadata tambahan dari ComboBox, DatePicker, TextArea, dan CheckBox
        barangBaru.setAsalRilis(cbAsalRilis.getValue());
        barangBaru.setTanggalMasuk(dpTanggalMasuk.getValue());
        barangBaru.setCatatan(taCatatan.getText().trim());
        barangBaru.setTersedia(chkTersedia.isSelected());
        return barangBaru;
    }

    // KeyEvent Live Search: menyaring daftar barang setiap kali tombol keyboard dilepas
    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListBarang(tfCariBarang.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariBarang.getText() + "\"");
    }

    // MouseEvent: Klik ganda menampilkan detail barang; klik kanan mencatat koordinat kursor di status bar
    @FXML
    private void handleKlikDaftarBarang(MouseEvent event) {
        int idxList = lvBarang.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }
        BarangJastip terpilih = jastipan.getKoleksiInt(indeksTampil.get(idxList));
        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Barang Jastip",
                    terpilih.getKodeBarang() + " — " + terpilih.getNamaBarang(),
                    terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f) — Gunakan tombol di bawah untuk Layanan/Hapus.",
                    terpilih.getNamaBarang(), event.getX(), event.getY()));
        }
    }

    // TextInputDialog + Custom Business Exception (BarangTidakDitemukanException)
    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Barang (Exact)", "Pencarian Kode atau Nama Barang",
                "Masukkan kode (cth: ALB-01) atau nama barang:", "");
        hasil.ifPresent(kataCari -> {
            if (kataCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Kata kunci pencarian tidak boleh kosong.");
                return;
            }
            try {
                BarangJastip ditemukan = jastipan.cariBarangObjek(kataCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Barang Ditemukan",
                        ditemukan.getKodeBarang() + " — " + ditemukan.getNamaBarang(),
                        ditemukan.getDetailLengkap());
            } catch (BarangTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    // ChoiceDialog untuk menjalankan Inspeksi, Klaim Asuransi, atau Simulasi Harga Diskon
    @FXML
    private void handleLayananBarang(ActionEvent event) {
        // Guard clause aman tanpa anti-pattern melempar NullPointerException secara manual
        int idxList = lvBarang.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan",
                    "Pilih terlebih dahulu satu barang pada daftar katalog.");
            return;
        }
        int idxAsli = indeksTampil.get(idxList);
        BarangJastip terpilih = jastipan.getKoleksiInt(idxAsli);
        Optional<String> hasilLayanan = DialogHelper.tampilkanPilihan(
                "Layanan & Simulasi Barang",
                "Pilih tindakan untuk: " + terpilih.getNamaBarang() + " (" + terpilih.getNamaGrup() + ")",
                "Jenis layanan:", DAFTAR_LAYANAN.get(0), DAFTAR_LAYANAN);
        hasilLayanan.ifPresent(aksi -> eksekusiLayananTerpilih(idxAsli, terpilih, aksi));
    }

    // Extract Method: Mendelegasikan eksekusi layanan pilihan pengguna ke Model TokoJastip
    private void eksekusiLayananTerpilih(int idxAsli, BarangJastip terpilih, String aksi) {
        try {
            if (LAYANAN_INSPEKSI.equals(aksi)) {
                jastipan.inspeksiBarang(idxAsli);
                lblStatusBar.setText("Inspeksi kondisi selesai untuk \"" + terpilih.getNamaBarang() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Inspeksi Kondisi",
                        terpilih.getNamaBarang() + " Memenuhi Kontrak DapatDiinspeksi",
                        "Barang telah dijadwalkan untuk pengecekan fisik (segel/kelengkapan/kondisi tanpa damage).");
            } else if (LAYANAN_ASURANSI.equals(aksi)) {
                jastipan.klaimAsuransiBarang(idxAsli);
                lblStatusBar.setText("Klaim garansi tersedia untuk \"" + terpilih.getNamaBarang() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Proteksi Asuransi Aktif",
                        terpilih.getNamaBarang() + " Memenuhi Kontrak DapatDiasuransikan",
                        "Garansi unit elektronik aktif: Penggantian unit apabila lampu/fitur mati saat unboxing.");
            } else {
                String rincian = jastipan.hitungSimulasiDiskon(idxAsli, DISKON_SIMULASI_PERSEN);
                lblStatusBar.setText("Simulasi diskon 10% dihitung untuk \"" + terpilih.getNamaBarang() + "\".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Simulasi Harga + Diskon 10%",
                        terpilih.getNamaBarang() + " (" + terpilih.getNamaGrup() + ")", rincian);
            }
        } catch (IllegalStateException e) {
            // Tangkap pengecualian dari Model jika barang tidak menerapkan kontrak interface terkait
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Layanan Tidak Didukung", e.getMessage());
        }
    }

    // Menghapus barang terpilih setelah mendapat konfirmasi OK dari admin
    @FXML
    private void handleHapusBarang(ActionEvent event) {
        int idxList = lvBarang.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih barang yang ingin dihapus dari katalog terlebih dahulu.");
            return;
        }
        int idxAsli = indeksTampil.get(idxList);
        BarangJastip target = jastipan.getKoleksiInt(idxAsli);
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Barang: " + target.getKodeBarang() + " — " + target.getNamaBarang(),
                "Apakah Anda yakin ingin menghapus barang ini dari katalog secara permanen?");
        if (setuju) {
            jastipan.hapusBarang(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Barang \"" + target.getNamaBarang() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data barang berhasil dihapus.");
        }
    }

    // Menangani tombol Daftar Member dan Reset pada Tab 2
    @FXML
    private void handleAksiMember(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetMember".equals(sumber.getId())) {
            resetFormMember();
            return;
        }
        prosesDaftarMember();
    }

    // Extract Method: Validasi form member lalu delegasikan pembuatan & cek duplikasi ID ke Model
    private void prosesDaftarMember() {
        if (!validasiFormMember()) {
            return;
        }
        String id = tfIdMember.getText().trim().toUpperCase();
        String nama = tfNamaMember.getText().trim();
        String email = tfEmailMember.getText().trim();
        try {
            jastipan.tambahMember(new Member(id, nama, email));
            resetFormMember();
            refreshSemuaTampilan();
            lblStatusBar.setText("Member baru terdaftar: " + nama + " (" + id + ")");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                    "Member " + nama + " (" + id + ") berhasil didaftarkan ke HashMap toko.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfIdMember, lblErrorIdMember, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pendaftaran Ditolak", e.getMessage());
        }
    }

    // Memvalidasi pola regex ID Member (CUST-XXX), panjang nama, format email, dan CheckBox persetujuan
    private boolean validasiFormMember() {
        bersihkanErrorMember();
        boolean isValid = true;
        String id = tfIdMember.getText().trim().toUpperCase();
        String nama = tfNamaMember.getText().trim();
        String email = tfEmailMember.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdMember, lblErrorIdMember, "ID Member wajib diisi.");
            isValid = false;
        } else if (!id.matches(Pelanggan.POLA_ID_MEMBER)) {
            setErrorField(tfIdMember, lblErrorIdMember, "Format ID wajib CUST-XXX (cth: CUST-004).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaMember, lblErrorNamaMember, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < Pelanggan.PANJANG_MINIMAL_NAMA) {
            setErrorField(tfNamaMember, lblErrorNamaMember,
                    "Nama minimal " + Pelanggan.PANJANG_MINIMAL_NAMA + " karakter.");
            isValid = false;
        }

        if (!email.matches(Pelanggan.POLA_EMAIL)) {
            setErrorField(tfEmailMember, lblErrorEmailMember, "Format email tidak valid (cth: nama@email.com).");
            isValid = false;
        }

        if (!chkSetujuSyarat.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui syarat & ketentuan jastip.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Member Gagal",
                    "Periksa kembali kolom ID Member, Nama, Email, dan persetujuan syarat.");
        }
        return isValid;
    }

    // Memproses transaksi pemesanan di Tab 3 dengan mendelegasikan aturan & penulisan log ke Model
    @FXML
    private void handleProsesTransaksi(ActionEvent event) {
        String idMember = tfIdMemberPinjam.getText().trim();
        int idxBarang = cbPilihBarang.getSelectionModel().getSelectedIndex();
        LocalDate tglTransaksi = dpTanggalTransaksi.getValue();

        if (idMember.isEmpty() || idxBarang < 0 || tglTransaksi == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi ID Member, pilihan barang jastip, dan tanggal transaksi.");
            return;
        }
        try {
            String struk = jastipan.prosesPemesanan(idMember, idxBarang, tglTransaksi);
            taLogTransaksi.setText(jastipan.getLogTransaksiTeks());
            lblStatusBar.setText("Transaksi pemesanan dicatat untuk " + idMember.toUpperCase() + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Pemesanan Jastip",
                    "Transaksi Berhasil", struk);
        } catch (IllegalArgumentException | IllegalStateException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Pemesanan Ditolak", e.getMessage());
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Mencatat Log",
                    "Gagal menulis log transaksi: " + e.getMessage());
        }
    }

    // Membaca ulang riwayat transaksi dari log_transaksi.txt ke TextArea
    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(jastipan.getLogTransaksiTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }

    // Menampilkan TextInputDialog untuk memperbarui nama identitas toko di Model dan Navbar
    @FXML
    private void handleUbahNamaToko(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Toko", "Pembaruan Identitas Sistem",
                "Masukkan nama toko jastip baru:", jastipan.getNamaJastipan());
        hasil.ifPresent(namaBaru -> {
            try {
                jastipan.setNamaJastipan(namaBaru);
                lblJudulToko.setText(jastipan.getNamaJastipan().toUpperCase());
                lblStatusBar.setText("Nama toko diubah menjadi: " + jastipan.getNamaJastipan());
            } catch (IllegalArgumentException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Tidak Valid", e.getMessage());
            }
        });
    }

    /**
     * Memerintahkan Model untuk menyimpan seluruh objek barang & member ke {@code data_jastip.dat}.
     * Dipanggil melalui tombol Simpan di Navbar maupun shortcut global {@code Ctrl+S}.
     */
    @FXML
    public void handleSimpanData() {
        try {
            jastipan.simpanDataKeFile();
            lblStatusBar.setText("Data jastip & member berhasil disimpan ke data_jastip.dat.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                    "Seluruh data barang jastip dan member telah diserialisasi ke data_jastip.dat.");
        } catch (IOException e) {
            lblStatusBar.setText("Gagal menyimpan data: " + e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Menyimpan",
                    "Terjadi kesalahan saat menulis data_jastip.dat: " + e.getMessage());
        }
    }

    // Menyimpan data otomatis lalu kembali ke halaman Login saat tombol Logout dikonfirmasi
    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            try {
                jastipan.simpanDataKeFile();
            } catch (IOException e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Peringatan Simpan Data",
                        "Gagal menyimpan otomatis saat logout: " + e.getMessage());
            }
            onLogoutCallback.run();
        }
    }

    // Menyinkronkan ulang seluruh daftar visual (ListView, ComboBox, Log, dan Label Statistik) dari Model
    private void refreshSemuaTampilan() {
        muatListBarang(tfCariBarang.getText());

        lvMember.getItems().clear();
        for (Pelanggan m : jastipan.getDaftarMember()) {
            lvMember.getItems().add(m.getId() + " — " + m.getNama() + " (" + m.getEmail() + ")");
        }

        cbPilihBarang.getItems().clear();
        for (BarangJastip b : jastipan.getDaftarKoleksi()) {
            cbPilihBarang.getItems().add("[" + b.getKodeBarang() + "] " + b.getNamaBarang()
                    + " — " + b.getNamaGrup() + String.format(" (Rp%,.0f)", b.getHargaRupiah()));
        }

        taLogTransaksi.setText(jastipan.getLogTransaksiTeks());
        lblStatistik.setText("Barang: " + jastipan.getJumlahKoleksi()
                + " | Member: " + jastipan.getJumlahMember());
    }

    // Memfilter dan menampilkan daftar barang ke ListView sambil mencatat pemetaan indeks asli
    private void muatListBarang(String filter) {
        lvBarang.getItems().clear();
        indeksTampil.clear();
        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        List<BarangJastip> semua = jastipan.getDaftarKoleksi();
        for (int i = 0; i < semua.size(); i++) {
            BarangJastip b = semua.get(i);
            if (kunci.isEmpty()
                    || b.getNamaBarang().toLowerCase().contains(kunci)
                    || b.getNamaGrup().toLowerCase().contains(kunci)
                    || b.getKodeBarang().toLowerCase().contains(kunci)) {
                lvBarang.getItems().add((indeksTampil.size() + 1) + ". " + b.getInfoTeks()
                        + " [" + b.getAsalRilis() + "]");
                indeksTampil.add(i);
            }
        }
    }

    // Memberi tanda border merah dan pesan kesalahan di bawah TextField
    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle(STYLE_ERROR_BORDER);
        labelError.setText(pesan);
    }

    private void bersihkanErrorBarang() {
        tfKode.setStyle("");         lblErrorKode.setText("");
        tfNama.setStyle("");         lblErrorNama.setText("");
        tfGrup.setStyle("");         lblErrorGrup.setText("");
        cbAsalRilis.setStyle("");    lblErrorAsalRilis.setText("");
        tfHarga.setStyle("");        lblErrorHarga.setText("");
        tfBerat.setStyle("");        lblErrorBerat.setText("");
        dpTanggalMasuk.setStyle(""); lblErrorTanggal.setText("");
        tfKhusus1.setStyle("");      lblErrorKhusus1.setText("");
        tfKhusus2.setStyle("");      lblErrorKhusus2.setText("");
    }

    private void resetFormBarang() {
        rbAlbum.setSelected(true);
        handlePilihJenis(null);
        tfKode.clear();
        tfNama.clear();
        tfGrup.clear();
        cbAsalRilis.getSelectionModel().clearSelection();
        tfHarga.clear();
        tfBerat.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus1.clear();
        chkOpsiKhusus.setSelected(true);
        tfKhusus2.clear();
        taCatatan.clear();
        chkTersedia.setSelected(true);
        bersihkanErrorBarang();
    }

    private void bersihkanErrorMember() {
        tfIdMember.setStyle("");    lblErrorIdMember.setText("");
        tfNamaMember.setStyle("");  lblErrorNamaMember.setText("");
        tfEmailMember.setStyle(""); lblErrorEmailMember.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormMember() {
        tfIdMember.clear();
        tfNamaMember.clear();
        tfEmailMember.clear();
        chkSetujuSyarat.setSelected(false);
        bersihkanErrorMember();
    }
}
