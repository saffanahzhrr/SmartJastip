package com.mycompany.smartjastip;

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

public class DashboardController {

    private TokoJastip jastipan;
    private Runnable onLogoutCallback;

    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulToko;
    @FXML private Label lblAdminAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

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

    @FXML private TextField tfIdMember;
    @FXML private Label lblErrorIdMember;
    @FXML private TextField tfNamaMember;
    @FXML private Label lblErrorNamaMember;
    @FXML private TextField tfEmailMember;
    @FXML private Label lblErrorEmailMember;
    @FXML private CheckBox chkSetujuSyarat;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvMember;

    @FXML private TextField tfIdMemberPinjam;
    @FXML private ComboBox<String> cbPilihBarang;
    @FXML private DatePicker dpTanggalTransaksi;
    @FXML private TextArea taLogTransaksi;

    @FXML
    public void initialize() {
        cbAsalRilis.getItems().addAll(
                "Korea Selatan (Weverse/Ktown4u)",
                "Jepang (Tower Records/Universal)",
                "Event Pop-Up Store Seoul",
                "Fansign / Lucky Draw",
                "Pre-Order Umum"
        );
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalTransaksi.setValue(LocalDate.now());
    }

    public void initData(TokoJastip toko, String namaAdmin, Runnable onLogout) {
        this.jastipan = toko;
        this.onLogoutCallback = onLogout;

        lblJudulToko.setText(jastipan.getNamaJastipan().toUpperCase());
        lblAdminAktif.setText("Admin: " + namaAdmin);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbAlbum.isSelected()) {
            tfKode.setPromptText("Contoh: ALB-04");
            tfNama.setPromptText("Contoh: DRIP");
            lblKhusus1.setText("Versi Album:");
            tfKhusus1.setPromptText("Contoh: Photobook Ver.");
            lblKhusus2.setText("Benefit POB:");
            chkOpsiKhusus.setText("Termasuk Benefit Pre-Order (POB)");
            chkOpsiKhusus.setVisible(true);
            chkOpsiKhusus.setManaged(true);
            tfKhusus2.setVisible(false);
            tfKhusus2.setManaged(false);
        } else if (rbLightstick.isSelected()) {
            tfKode.setPromptText("Contoh: LS-04");
            tfNama.setPromptText("Contoh: Teulight");
            lblKhusus1.setText("Versi Generasi:");
            tfKhusus1.setPromptText("Contoh: Ver 2");
            lblKhusus2.setText("Bluetooth Sync:");
            chkOpsiKhusus.setText("Support Bluetooth Sync Konser");
            chkOpsiKhusus.setVisible(true);
            chkOpsiKhusus.setManaged(true);
            tfKhusus2.setVisible(false);
            tfKhusus2.setManaged(false);
        } else {
            tfKode.setPromptText("Contoh: PC-02");
            tfNama.setPromptText("Contoh: DRIP Era");
            lblKhusus1.setText("Nama Member:");
            tfKhusus1.setPromptText("Contoh: Ahyeon");
            lblKhusus2.setText("Jenis Event:");
            chkOpsiKhusus.setVisible(false);
            chkOpsiKhusus.setManaged(false);
            tfKhusus2.setVisible(true);
            tfKhusus2.setManaged(true);
        }
        lblErrorKhusus1.setText("");
        tfKhusus1.setStyle("");
        lblErrorKhusus2.setText("");
        tfKhusus2.setStyle("");
    }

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

    @FXML
    private void handleKeyFormBarang(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahBarang();
        }
    }

    private void prosesTambahBarang() {
        bersihkanErrorBarang();
        boolean isValid = true;

        String kode = tfKode.getText().trim().toUpperCase();
        String nama = tfNama.getText().trim();
        String grup = tfGrup.getText().trim();
        String asalRilis = cbAsalRilis.getValue();
        String teksHarga = tfHarga.getText().trim();
        String teksBerat = tfBerat.getText().trim();
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();

        if (kode.isEmpty()) {
            setErrorField(tfKode, lblErrorKode, "Kode barang wajib diisi.");
            isValid = false;
        } else if (kode.length() < 3) {
            setErrorField(tfKode, lblErrorKode, "Kode minimal 3 karakter (cth: ALB-04).");
            isValid = false;
        } else if (jastipan.isKodeBarangTerdaftar(kode)) {
            setErrorField(tfKode, lblErrorKode, "Kode " + kode + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama barang / era wajib diisi.");
            isValid = false;
        } else if (nama.length() < 2) {
            setErrorField(tfNama, lblErrorNama, "Nama barang minimal 2 karakter.");
            isValid = false;
        }

        if (grup.isEmpty()) {
            setErrorField(tfGrup, lblErrorGrup, "Nama grup K-Pop wajib diisi.");
            isValid = false;
        }

        if (asalRilis == null) {
            cbAsalRilis.setStyle("-fx-border-color: #dc2626;");
            lblErrorAsalRilis.setText("Silakan pilih asal batch / store.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (teksHarga.isEmpty()) {
            setErrorField(tfHarga, lblErrorHarga, "Harga barang wajib diisi.");
            isValid = false;
        }

        if (teksBerat.isEmpty()) {
            setErrorField(tfBerat, lblErrorBerat, "Berat (gram) wajib diisi.");
            isValid = false;
        }

        if (khusus1.isEmpty()) {
            setErrorField(tfKhusus1, lblErrorKhusus1, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (rbPhotocard.isSelected() && khusus2.isEmpty()) {
            setErrorField(tfKhusus2, lblErrorKhusus2, "Jenis event photocard wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Barang Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah sebelum menyimpan.");
            return;
        }

        try {
            double harga = Double.parseDouble(teksHarga);
            int berat = Integer.parseInt(teksBerat);
            BarangJastip barangBaru;

            if (rbAlbum.isSelected()) {
                barangBaru = new Album(kode, nama, grup, harga, berat, khusus1, chkOpsiKhusus.isSelected());
            } else if (rbLightstick.isSelected()) {
                barangBaru = new Lightstick(kode, nama, grup, harga, berat, khusus1, chkOpsiKhusus.isSelected());
            } else {
                barangBaru = new Photocard(kode, nama, grup, harga, berat, khusus1, khusus2);
            }

            barangBaru.setAsalRilis(asalRilis);
            barangBaru.setTanggalMasuk(tanggalMasuk);
            barangBaru.setCatatan(taCatatan.getText().trim());
            barangBaru.setTersedia(chkTersedia.isSelected());

            jastipan.tambahKoleksi(barangBaru);
            resetFormBarang();
            refreshSemuaTampilan();

            lblStatusBar.setText("Barang \"" + nama + " (" + grup + ")\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Barang jastip berhasil ditambahkan ke " + jastipan.getNamaJastipan() + ".");

        } catch (NumberFormatException e) {
            setErrorField(tfHarga, lblErrorHarga, "Pastikan harga & berat berupa angka valid.");
            setErrorField(tfBerat, lblErrorBerat, "Pastikan berat berupa angka bulat (gram).");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Kolom Harga harus berupa angka dan Berat harus berupa angka bulat (gram).");
        } catch (IllegalArgumentException e) {
            setErrorField(tfHarga, lblErrorHarga, e.getMessage());
            setErrorField(tfBerat, lblErrorBerat, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Di Luar Rentang", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Barang", e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListBarang(tfCariBarang.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariBarang.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarBarang(MouseEvent event) {
        int idxList = lvBarang.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) return;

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

    @FXML
    private void handleLayananBarang(ActionEvent event) {
        try {
            int idxList = lvBarang.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih terlebih dahulu satu barang pada daftar katalog.");
            }
            BarangJastip terpilih = jastipan.getKoleksiInt(indeksTampil.get(idxList));

            List<String> pilihanLayanan = List.of(
                    "Inspeksi Kondisi Barang",
                    "Klaim Asuransi & Garansi",
                    "Simulasi Harga + Diskon Member 10%"
            );
            Optional<String> hasilLayanan = DialogHelper.tampilkanPilihan(
                    "Layanan & Simulasi Barang",
                    "Pilih tindakan untuk: " + terpilih.getNamaBarang() + " (" + terpilih.getNamaGrup() + ")",
                    "Jenis layanan:", pilihanLayanan.get(0), pilihanLayanan);

            hasilLayanan.ifPresent(aksi -> {
                if ("Inspeksi Kondisi Barang".equals(aksi)) {
                    if (terpilih instanceof DapatDiinspeksi) {
                        ((DapatDiinspeksi) terpilih).inspeksiKondisi();
                        lblStatusBar.setText("Inspeksi kondisi selesai untuk \"" + terpilih.getNamaBarang() + "\".");
                        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Inspeksi Kondisi",
                                terpilih.getNamaBarang() + " Memenuhi Kontrak DapatDiinspeksi",
                                "Barang telah dijadwalkan untuk pengecekan fisik (segel/kelengkapan/kondisi tanpa damage).");
                    } else {
                        DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                                "Barang ini tidak menerapkan interface DapatDiinspeksi.");
                    }
                } else if ("Klaim Asuransi & Garansi".equals(aksi)) {
                    if (terpilih instanceof DapatDiasuransikan) {
                        ((DapatDiasuransikan) terpilih).klaimGaransi();
                        lblStatusBar.setText("Klaim garansi tersedia untuk \"" + terpilih.getNamaBarang() + "\".");
                        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Proteksi Asuransi Aktif",
                                terpilih.getNamaBarang() + " Memenuhi Kontrak DapatDiasuransikan",
                                "Garansi unit elektronik aktif: Penggantian unit apabila lampu/fitur mati saat unboxing.");
                    } else {
                        DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung Asuransi",
                                "Kategori \"" + terpilih.getNamaBarang() + "\" tidak menerapkan kontrak DapatDiasuransikan (hanya berlaku untuk Lightstick).");
                    }
                } else {
                    double totalNormal = terpilih.hitungTotalBiaya();
                    double totalDiskon = terpilih.hitungTotalBiaya(10.0);
                    lblStatusBar.setText("Simulasi diskon 10% dihitung untuk \"" + terpilih.getNamaBarang() + "\".");
                    DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Simulasi Harga + Diskon 10%",
                            terpilih.getNamaBarang() + " (" + terpilih.getNamaGrup() + ")",
                            String.format("Harga Barang      : Rp%,.0f\nTotal Normal (+Fee): Rp%,.0f\nTotal Diskon 10%%   : Rp%,.0f",
                                    terpilih.getHargaRupiah(), totalNormal, totalDiskon));
                }
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusBarang(ActionEvent event) {
        int idxList = lvBarang.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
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

    @FXML
    private void handleAksiMember(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetMember".equals(sumber.getId())) {
            resetFormMember();
            return;
        }

        bersihkanErrorMember();
        boolean isValid = true;

        String id = tfIdMember.getText().trim().toUpperCase();
        String nama = tfNamaMember.getText().trim();
        String email = tfEmailMember.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdMember, lblErrorIdMember, "ID Member wajib diisi.");
            isValid = false;
        } else if (!id.matches("^CUST-\\d{3,}$")) {
            setErrorField(tfIdMember, lblErrorIdMember, "Format ID wajib CUST-XXX (cth: CUST-004).");
            isValid = false;
        } else if (jastipan.isIdMemberTerdaftar(id)) {
            setErrorField(tfIdMember, lblErrorIdMember, "ID " + id + " sudah terdaftar (duplikasi ditolak).");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaMember, lblErrorNamaMember, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaMember, lblErrorNamaMember, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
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
            return;
        }

        jastipan.tambahMember(new Member(id, nama, email));
        resetFormMember();
        refreshSemuaTampilan();
        lblStatusBar.setText("Member baru terdaftar: " + nama + " (" + id + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Member " + nama + " (" + id + ") berhasil didaftarkan ke HashMap toko.");
    }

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

        if (tglTransaksi.isAfter(LocalDate.now())) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Tanggal Tidak Valid",
                    "Tanggal transaksi tidak boleh melebihi hari ini.");
            return;
        }

        Pelanggan pemesan = jastipan.getMember(idMember);
        if (pemesan == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Member Tidak Ditemukan",
                    "ID Member \"" + idMember + "\" belum terdaftar. Daftarkan di tab Manajemen Member terlebih dahulu.");
            return;
        }

        BarangJastip item = jastipan.getKoleksiInt(idxBarang);
        if (!item.isTersedia()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Slot Jastip Tutup",
                    "Barang \"" + item.getNamaBarang() + "\" berstatus Sold Out / Tutup PO.");
            return;
        }

        String struk = TransaksiJastip.prosesTransaksiGUI(pemesan, item, tglTransaksi);
        taLogTransaksi.setText(jastipan.getLogTransaksiTeks());
        lblStatusBar.setText("Transaksi pemesanan dicatat untuk " + pemesan.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Pemesanan Jastip",
                "Transaksi Berhasil", struk);
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogTransaksi.setText(jastipan.getLogTransaksiTeks());
        lblStatusBar.setText("File log_transaksi.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaToko(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Toko", "Pembaruan Identitas Sistem",
                "Masukkan nama toko jastip baru:", jastipan.getNamaJastipan());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama toko minimal 3 karakter.");
            } else {
                jastipan.setNamaJastipan(namaBaru.trim());
                lblJudulToko.setText(jastipan.getNamaJastipan().toUpperCase());
                lblStatusBar.setText("Nama toko diubah menjadi: " + namaBaru.trim());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        jastipan.simpanDataKeFile();
        lblStatusBar.setText("Data jastip & member berhasil disimpan ke data_jastip.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data barang jastip dan member telah diserialisasi ke data_jastip.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            jastipan.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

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

    private void muatListBarang(String filter) {
        lvBarang.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<BarangJastip> semua = jastipan.getDaftarKoleksi();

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

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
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