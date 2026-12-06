package com.mycompany.smartjastip.model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Lapisan Repository / Manager Model pada aplikasi Smart Jastip K-Pop.
 * Mengelola koleksi {@link BarangJastip}, data keanggotaan {@link Pelanggan},
 * aturan validasi bisnis, layanan inspeksi/asuransi/simulasi harga, transaksi pemesanan,
 * serta persistensi data permanen berbasis File I/O ({@code .dat} dan {@code .txt}).
 * Kelas ini 100% bebas dari pustaka GUI JavaFX (mematuhi Aturan Emas Model).
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class TokoJastip {
    // Konstanta jalur berkas default dan batas aturan bisnis (Introduce Constant)
    private static final String DEFAULT_FILE_DATABASE = "data_jastip.dat";
    private static final String DEFAULT_FILE_LOG = TransaksiJastip.DEFAULT_FILE_LOG;
    private static final int PANJANG_MINIMAL_NAMA_TOKO = 3;
    private static final int KAPASITAS_GUDANG_DEFAULT = 500;

    // Identitas toko & jalur penyimpanan (diparameterkan agar mudah diuji terisolasi di ModelTest)
    private String namaJastipan;
    private final String fileDatabase;
    private final String fileLog;

    // Komposisi & koleksi utama penyimpanan data di memori
    private GudangPenyimpanan ruangTransaksiUtama;
    private ArrayList<BarangJastip> daftarKoleksi;
    private HashMap<String, Pelanggan> dataMember;

    /**
     * Membuat instance {@code TokoJastip} dengan berkas database dan log default aplikasi.
     *
     * @param namaToko nama identitas toko jastip
     */
    public TokoJastip(String namaToko) {
        this(namaToko, DEFAULT_FILE_DATABASE, DEFAULT_FILE_LOG);
    }

    /**
     * Membuat instance {@code TokoJastip} dengan jalur berkas kustom.
     * Konstruktor ini memudahkan {@code ModelTest} memakai berkas sementara agar data asli aman.
     *
     * @param namaToko     nama identitas toko jastip
     * @param fileDatabase jalur berkas biner (.dat) untuk serialisasi objek
     * @param fileLog      jalur berkas teks (.txt) untuk pencatatan log transaksi
     */
    public TokoJastip(String namaToko, String fileDatabase, String fileLog) {
        this.namaJastipan = namaToko;
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
        this.ruangTransaksiUtama = new GudangPenyimpanan("Gudang Transit Seoul - Incheon", KAPASITAS_GUDANG_DEFAULT);
        this.daftarKoleksi = new ArrayList<>();
        this.dataMember = new HashMap<>();
    }

    /** Membuka gudang transit operasional saat sistem jastip diinisialisasi. */
    public void bukaJastipan() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaJastipan + " ***");
        ruangTransaksiUtama.bukaRuangan();
    }

    /** @return nama identitas toko jastip saat ini */
    public String getNamaJastipan() {
        return this.namaJastipan;
    }

    /**
     * Memperbarui nama toko jastip dengan validasi panjang minimal {@value #PANJANG_MINIMAL_NAMA_TOKO} karakter.
     *
     * @param namaJastipan nama baru toko jastip
     * @throws IllegalArgumentException jika nama toko null atau terlalu pendek
     */
    public void setNamaJastipan(String namaJastipan) {
        if (namaJastipan == null || namaJastipan.trim().length() < PANJANG_MINIMAL_NAMA_TOKO) {
            throw new IllegalArgumentException(
                    "Nama toko minimal " + PANJANG_MINIMAL_NAMA_TOKO + " karakter.");
        }
        this.namaJastipan = namaJastipan.trim();
    }

    /** @return objek {@link GudangPenyimpanan} transit utama */
    public GudangPenyimpanan getRuangTransaksiUtama() {
        return this.ruangTransaksiUtama;
    }

    /** @return jumlah total barang jastip di katalog */
    public int getJumlahKoleksi() {
        return this.daftarKoleksi.size();
    }

    /** @return jumlah total member terdaftar pada HashMap */
    public int getJumlahMember() {
        return this.dataMember.size();
    }

    /**
     * Memeriksa apakah kode barang sudah ada di katalog (pencarian tidak peka huruf besar/kecil).
     *
     * @param kode kode barang yang diperiksa
     * @return {@code true} jika kode sudah terdaftar, selain itu {@code false}
     */
    public boolean isKodeBarangTerdaftar(String kode) {
        if (kode == null) {
            return false;
        }
        String target = kode.trim();
        for (BarangJastip b : daftarKoleksi) {
            if (b.getKodeBarang().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Memeriksa apakah ID member sudah terdaftar di sistem.
     *
     * @param id ID member yang diperiksa
     * @return {@code true} jika ID sudah terdaftar, selain itu {@code false}
     */
    public boolean isIdMemberTerdaftar(String id) {
        return getMember(id) != null;
    }

    /**
     * Mengambil data {@link Pelanggan} dari HashMap berdasarkan ID (case-insensitive).
     *
     * @param id ID member yang dicari
     * @return objek {@link Pelanggan} jika ditemukan, atau {@code null} jika belum terdaftar
     */
    public Pelanggan getMember(String id) {
        if (id == null) {
            return null;
        }
        // Cek cepat O(1) apabila penulisan huruf sudah persis sama
        if (dataMember.containsKey(id)) {
            return dataMember.get(id);
        }
        // Fallback pencarian case-insensitive agar input huruf kecil/besar tetap cocok
        String target = id.trim();
        for (Map.Entry<String, Pelanggan> entry : dataMember.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(target)) {
                return entry.getValue();
            }
        }
        return null;
    }

    /**
     * Mengambil objek {@link BarangJastip} pada posisi indeks tertentu dengan validasi batas indeks.
     *
     * @param index posisi indeks barang pada katalog
     * @return objek {@link BarangJastip} pada indeks tersebut
     * @throws IndexOutOfBoundsException jika {@code index} di luar jangkauan daftar
     */
    public BarangJastip getKoleksiInt(int index) {
        if (index < 0 || index >= daftarKoleksi.size()) {
            throw new IndexOutOfBoundsException("Indeks barang tidak valid.");
        }
        return daftarKoleksi.get(index);
    }

    /**
     * Mengembalikan daftar katalog barang dalam bentuk read-only untuk menjaga prinsip Encapsulation.
     * Controller atau View dapat membaca isi list, tetapi dilarang memodifikasi langsung tanpa lewat Model.
     *
     * @return {@link List} tak dapat dimodifikasi ({@code unmodifiableList}) berisi daftar barang
     */
    public List<BarangJastip> getDaftarKoleksi() {
        // Membungkus ArrayList asli dengan unmodifiableList agar aman dari modifikasi liar luar kelas
        return Collections.unmodifiableList(this.daftarKoleksi);
    }

    /**
     * Mengembalikan daftar member terdaftar dalam bentuk read-only untuk menjaga Encapsulation.
     *
     * @return {@link List} tak dapat dimodifikasi ({@code unmodifiableList}) berisi seluruh member
     */
    public List<Pelanggan> getDaftarMember() {
        return Collections.unmodifiableList(new ArrayList<>(this.dataMember.values()));
    }

    /**
     * Menambahkan barang jastip baru ke katalog setelah menegakkan aturan keunikan kode barang.
     *
     * @param barangBaru objek {@link BarangJastip} yang akan ditambahkan
     * @throws IllegalArgumentException jika objek null atau kode barang duplikat
     */
    public void tambahKoleksi(BarangJastip barangBaru) {
        if (barangBaru == null) {
            throw new IllegalArgumentException("Objek barang jastip tidak boleh null.");
        }
        // Aturan bisnis: Cegah duplikasi kode barang langsung di lapisan Model (Single Source of Truth)
        if (isKodeBarangTerdaftar(barangBaru.getKodeBarang())) {
            throw new IllegalArgumentException(
                    "Kode " + barangBaru.getKodeBarang() + " sudah terdaftar (duplikasi ditolak).");
        }
        daftarKoleksi.add(barangBaru);
        BarangJastip.setTotalBarangTerdaftar(daftarKoleksi.size());
    }

    /**
     * Mendaftarkan member baru setelah menegakkan aturan keunikan ID Member.
     *
     * @param memberBaru objek {@link Pelanggan} yang akan didaftarkan
     * @throws IllegalArgumentException jika objek null atau ID Member duplikat
     */
    public void tambahMember(Pelanggan memberBaru) {
        if (memberBaru == null) {
            throw new IllegalArgumentException("Objek member tidak boleh null.");
        }
        // Aturan bisnis: Satu ID Member hanya boleh dimiliki oleh satu pelanggan
        if (isIdMemberTerdaftar(memberBaru.getId())) {
            throw new IllegalArgumentException(
                    "ID " + memberBaru.getId() + " sudah terdaftar (duplikasi ditolak).");
        }
        dataMember.put(memberBaru.getId(), memberBaru);
    }

    /**
     * Menghapus barang jastip pada indeks tertentu dan memperbarui penghitung statis.
     *
     * @param index indeks barang yang ingin dihapus
     * @throws IndexOutOfBoundsException jika {@code index} di luar batas katalog
     */
    public void hapusBarang(int index) {
        if (index < 0 || index >= daftarKoleksi.size()) {
            throw new IndexOutOfBoundsException("Indeks barang tidak valid.");
        }
        daftarKoleksi.remove(index);
        BarangJastip.setTotalBarangTerdaftar(daftarKoleksi.size());
    }

    /**
     * Mencari barang secara tepat (exact match, case-insensitive) berdasarkan kode atau nama barang.
     *
     * @param kataKunci kode barang atau nama lengkap barang
     * @return objek {@link BarangJastip} yang cocok
     * @throws BarangTidakDitemukanException jika kata kunci kosong atau tidak ada barang yang cocok
     */
    public BarangJastip cariBarangObjek(String kataKunci) throws BarangTidakDitemukanException {
        if (kataKunci == null || kataKunci.isBlank()) {
            throw new BarangTidakDitemukanException("Kata kunci pencarian tidak boleh kosong.");
        }
        String target = kataKunci.trim();
        for (BarangJastip b : daftarKoleksi) {
            if (b.getNamaBarang().equalsIgnoreCase(target)
                    || b.getKodeBarang().equalsIgnoreCase(target)) {
                return b;
            }
        }
        throw new BarangTidakDitemukanException(
                "Barang dengan kode/nama '" + kataKunci + "' tidak terdaftar di sistem.");
    }

    /**
     * Menjalankan inspeksi fisik pada barang yang mengimplementasikan kontrak {@link DapatDiinspeksi}.
     *
     * @param index indeks barang target di katalog
     * @throws IllegalStateException jika barang tidak menerapkan interface {@link DapatDiinspeksi}
     */
    public void inspeksiBarang(int index) {
        BarangJastip target = getKoleksiInt(index);
        if (!(target instanceof DapatDiinspeksi)) {
            throw new IllegalStateException(
                    "Barang \"" + target.getNamaBarang() + "\" tidak menerapkan interface DapatDiinspeksi.");
        }
        ((DapatDiinspeksi) target).inspeksiKondisi();
    }

    /**
     * Menjalankan klaim proteksi garansi pada barang yang menerapkan kontrak {@link DapatDiasuransikan}.
     *
     * @param index indeks barang target di katalog
     * @throws IllegalStateException jika barang tidak menerapkan interface {@link DapatDiasuransikan}
     */
    public void klaimAsuransiBarang(int index) {
        BarangJastip target = getKoleksiInt(index);
        if (!(target instanceof DapatDiasuransikan)) {
            throw new IllegalStateException(
                    "Kategori \"" + target.getNamaBarang()
                            + "\" tidak menerapkan kontrak DapatDiasuransikan (hanya berlaku untuk Lightstick).");
        }
        ((DapatDiasuransikan) target).klaimGaransi();
    }

    /**
     * Menghitung ringkasan simulasi harga normal dan harga setelah diskon persentase tertentu.
     *
     * @param index        indeks barang target
     * @param diskonPersen persentase potongan harga barang
     * @return teks ringkasan simulasi biaya jastip
     */
    public String hitungSimulasiDiskon(int index, double diskonPersen) {
        BarangJastip target = getKoleksiInt(index);
        double totalNormal = target.hitungTotalBiaya();
        double totalDiskon = target.hitungTotalBiaya(diskonPersen);
        return String.format(
                "Harga Barang      : Rp%,.0f\nTotal Normal (+Fee): Rp%,.0f\nTotal Diskon %.0f%%   : Rp%,.0f",
                target.getHargaRupiah(), totalNormal, diskonPersen, totalDiskon);
    }

    /**
     * Memvalidasi aturan bisnis pemesanan barang jastip dan mencatat log transaksi ke berkas teks.
     *
     * @param idMember         ID member terdaftar
     * @param indexBarang      indeks barang yang dipesan
     * @param tanggalTransaksi tanggal transaksi (tidak boleh di masa depan)
     * @return ringkasan struk pemesanan untuk ditampilkan pada antarmuka
     * @throws IOException              jika gagal menulis log transaksi ke berkas teks
     * @throws IllegalArgumentException jika parameter kosong, tanggal masa depan, atau member belum terdaftar
     * @throws IllegalStateException    jika barang berstatus Sold Out / Tutup PO
     */
    public String prosesPemesanan(String idMember, int indexBarang, LocalDate tanggalTransaksi) throws IOException {
        // Validasi 1: Parameter wajib terisi
        if (idMember == null || idMember.isBlank() || tanggalTransaksi == null) {
            throw new IllegalArgumentException("ID Member dan tanggal transaksi wajib diisi.");
        }
        // Validasi 2: Tanggal transaksi tidak boleh melebihi tanggal hari ini
        if (tanggalTransaksi.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal transaksi tidak boleh melebihi hari ini.");
        }
        // Validasi 3: Pastikan ID Member sudah terdaftar di HashMap
        Pelanggan pemesan = getMember(idMember.trim());
        if (pemesan == null) {
            throw new IllegalArgumentException(
                    "ID Member \"" + idMember + "\" belum terdaftar. Daftarkan di tab Manajemen Member terlebih dahulu.");
        }
        // Validasi 4: Pastikan slot barang masih berstatus Open Slot (tersedia)
        BarangJastip item = getKoleksiInt(indexBarang);
        if (!item.isTersedia()) {
            throw new IllegalStateException(
                    "Barang \"" + item.getNamaBarang() + "\" berstatus Sold Out / Tutup PO.");
        }
        // Delegasikan pencatatan struk & penulisan FileWriter ke layanan TransaksiJastip
        return TransaksiJastip.catatTransaksi(pemesan, item, tanggalTransaksi, fileLog);
    }

    /**
     * Menyimpan seluruh daftar barang dan data member ke berkas biner ({@code .dat})
     * menggunakan Object Serialization dan blok {@code try-with-resources}.
     *
     * @throws IOException jika terjadi kegagalan I/O saat menulis berkas database
     */
    public void simpanDataKeFile() throws IOException {
        // try-with-resources menjamin ObjectOutputStream otomatis ditutup meski terjadi error
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            oos.writeObject(this.daftarKoleksi);
            oos.writeObject(this.dataMember);
        }
    }

    /**
     * Memuat ulang daftar barang dan data member dari berkas biner ({@code .dat}) apabila tersedia.
     *
     * @throws IOException            jika terjadi kegagalan I/O saat membaca berkas database
     * @throws ClassNotFoundException jika definisi kelas objek ter-serialisasi tidak cocok/ditemukan
     */
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        File fileDb = new File(fileDatabase);
        if (!fileDb.exists()) {
            // Belum ada file penyimpanan awal; sistem mulai dari koleksi kosong tanpa error
            return;
        }
        // Deserialisasi ArrayList<BarangJastip> dan HashMap<String, Pelanggan> secara berurutan
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileDb))) {
            this.daftarKoleksi = (ArrayList<BarangJastip>) ois.readObject();
            this.dataMember = (HashMap<String, Pelanggan>) ois.readObject();
            // Pulihkan nilai variabel static karena field static tidak ikut diserialisasi Java
            BarangJastip.setTotalBarangTerdaftar(this.daftarKoleksi.size());
        }
    }

    /**
     * Membaca seluruh isi berkas log transaksi teks untuk ditampilkan di TextArea Dashboard.
     *
     * @return isi riwayat transaksi atau pesan keterangan apabila berkas log belum ada
     */
    public String getLogTransaksiTeks() {
        File berkasLog = new File(fileLog);
        if (!berkasLog.exists()) {
            return "Belum ada riwayat log transaksi (" + fileLog + " belum ditemukan).";
        }
        StringBuilder sb = new StringBuilder("=== RIWAYAT LOG TRANSAKSI ===\n");
        // try-with-resources menutup Scanner otomatis setelah pembacaan selesai
        try (Scanner mesinBaca = new Scanner(berkasLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membuka file log transaksi: " + e.getMessage();
        }
        return sb.toString();
    }
}
