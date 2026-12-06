package com.mycompany.smartjastip.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Kelas abstrak dasar (Superclass) yang merepresentasikan entitas barang jastip K-Pop.
 * Diwarisi oleh {@link Album}, {@link Lightstick}, dan {@link Photocard} serta menerapkan
 * {@link Serializable} agar seluruh objek turunannya dapat disimpan ke berkas biner (.dat).
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public abstract class BarangJastip implements Serializable {
    private static final long serialVersionUID = 1L;

    // Konstanta aturan bisnis domain (menghindari magic numbers dan magic strings)
    public static final int PANJANG_MINIMAL_KODE = 3;
    public static final int PANJANG_MINIMAL_NAMA = 2;
    public static final int BERAT_MINIMAL_GRAM = 10;
    public static final double FEE_JASTIP_RUPIAH = 50000.0;
    public static final String DEFAULT_ASAL_RILIS = "Korea Selatan (Weverse/Ktown4u)";
    private static final double PERSEN_PEMBAGI = 100.0;

    // Atribut inti barang jastip (dienkapsulasi sebagai private)
    private String kodeBarang;
    private String namaBarang;
    private String namaGrup;
    private double hargaRupiah;
    private int beratGram;

    // Metadata pelengkap dari form JavaFX (ComboBox, DatePicker, TextArea, CheckBox)
    private String asalRilis = DEFAULT_ASAL_RILIS;
    private LocalDate tanggalMasuk;
    private String catatan = "-";
    private Boolean tersedia = Boolean.TRUE;

    // Penghitung statis bersama (tidak ikut di-serialize, dipulihkan saat muatDataDariFile)
    public static int totalKoleksiBerhasilDibuat = 0;
    private static int totalBarangTerdaftar = 0;

    /**
     * Membuat instance {@code BarangJastip} baru dengan menegakkan seluruh validasi domain melalui setter.
     *
     * @param kodeBarang  kode unik barang (minimal {@value #PANJANG_MINIMAL_KODE} karakter)
     * @param namaBarang  nama barang atau era rilis (minimal {@value #PANJANG_MINIMAL_NAMA} karakter)
     * @param namaGrup    nama grup K-Pop (tidak boleh kosong)
     * @param hargaRupiah harga barang dalam Rupiah (wajib lebih dari 0)
     * @param beratGram   berat barang dalam gram (minimal {@value #BERAT_MINIMAL_GRAM} gram)
     * @throws IllegalArgumentException jika ada parameter yang melanggar ketentuan domain
     */
    public BarangJastip(String kodeBarang, String namaBarang, String namaGrup, double hargaRupiah, int beratGram) {
        // Memanggil setter tervalidasi agar aturan bisnis berjalan konsisten di satu tempat
        setKodeBarang(kodeBarang);
        setNamaBarang(namaBarang);
        setNamaGrup(namaGrup);
        setHargaRupiah(hargaRupiah);
        setBeratGram(beratGram);

        totalBarangTerdaftar++;
        totalKoleksiBerhasilDibuat++;
    }

    /** @return total barang terdaftar yang tercatat secara statis */
    public static int getTotalBarangTerdaftar() {
        return totalBarangTerdaftar;
    }

    /** @param total memperbarui jumlah statis barang terdaftar (misal saat deserialisasi) */
    public static void setTotalBarangTerdaftar(int total) {
        totalBarangTerdaftar = total;
        totalKoleksiBerhasilDibuat = total;
    }

    /** @return kode barang dalam huruf kapital */
    public String getKodeBarang() {
        return this.kodeBarang;
    }

    /**
     * Memvalidasi dan menetapkan kode unik barang jastip.
     *
     * @param kodeBarang kode barang baru
     * @throws IllegalArgumentException jika kode kosong atau kurang dari {@value #PANJANG_MINIMAL_KODE} karakter
     */
    public void setKodeBarang(String kodeBarang) {
        if (kodeBarang == null || kodeBarang.trim().length() < PANJANG_MINIMAL_KODE) {
            throw new IllegalArgumentException(
                    "Kode barang minimal terdiri dari " + PANJANG_MINIMAL_KODE + " karakter.");
        }
        this.kodeBarang = kodeBarang.trim().toUpperCase();
    }

    /** @return nama barang jastip */
    public String getNamaBarang() {
        return this.namaBarang;
    }

    /** @return alias nama barang untuk kompatibilitas */
    public String getJudul() {
        return this.namaBarang;
    }

    /**
     * Memvalidasi dan menetapkan nama barang jastip.
     *
     * @param namaBarang nama barang baru
     * @throws IllegalArgumentException jika nama barang kosong atau kurang dari {@value #PANJANG_MINIMAL_NAMA} karakter
     */
    public void setNamaBarang(String namaBarang) {
        if (namaBarang == null || namaBarang.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException(
                    "Nama barang minimal terdiri dari " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        this.namaBarang = namaBarang.trim();
    }

    /** @return nama grup K-Pop terkait */
    public String getNamaGrup() {
        return this.namaGrup;
    }

    /** @return alias nama grup/artis */
    public String getPengarang() {
        return this.namaGrup;
    }

    /**
     * Memvalidasi dan menetapkan nama grup K-Pop.
     *
     * @param namaGrup nama grup baru (tidak boleh kosong)
     * @throws IllegalArgumentException jika nama grup null atau kosong
     */
    public void setNamaGrup(String namaGrup) {
        if (namaGrup == null || namaGrup.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama grup K-Pop tidak boleh kosong.");
        }
        this.namaGrup = namaGrup.trim();
    }

    /** @return harga dasar barang dalam Rupiah */
    public double getHargaRupiah() {
        return this.hargaRupiah;
    }

    /**
     * Memvalidasi agar harga barang selalu bernilai positif.
     *
     * @param hargaRupiah harga barang dalam Rupiah
     * @throws IllegalArgumentException jika {@code hargaRupiah <= 0}
     */
    public void setHargaRupiah(double hargaRupiah) {
        if (hargaRupiah > 0) {
            this.hargaRupiah = hargaRupiah;
        } else {
            throw new IllegalArgumentException("Harga barang harus bernilai lebih dari Rp 0!");
        }
    }

    /** @return berat barang dalam satuan gram */
    public int getBeratGram() {
        return this.beratGram;
    }

    /**
     * Memvalidasi batas minimal berat barang sebesar {@value #BERAT_MINIMAL_GRAM} gram.
     *
     * @param beratGram berat barang dalam gram
     * @throws IllegalArgumentException jika {@code beratGram < BERAT_MINIMAL_GRAM}
     */
    public void setBeratGram(int beratGram) {
        if (beratGram >= BERAT_MINIMAL_GRAM) {
            this.beratGram = beratGram;
        } else {
            throw new IllegalArgumentException("Berat barang minimal " + BERAT_MINIMAL_GRAM + " gram!");
        }
    }

    /** @return asal batch/store pembelian barang */
    public String getAsalRilis() {
        return (asalRilis == null || asalRilis.isBlank()) ? DEFAULT_ASAL_RILIS : asalRilis;
    }

    /** @param asalRilis asal batch/store rilis barang */
    public void setAsalRilis(String asalRilis) {
        this.asalRilis = asalRilis;
    }

    /** @return tanggal masuk barang ke katalog */
    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    /** @param tanggalMasuk tanggal masuk katalog */
    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    /** @return catatan tambahan barang (atau {@code "-"} jika kosong) */
    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? "-" : catatan;
    }

    /** @param catatan catatan kondisi atau estimasi barang */
    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    /** @return {@code true} jika slot pemesanan barang masih terbuka */
    public boolean isTersedia() {
        return tersedia == null || tersedia;
    }

    /** @param tersedia status ketersediaan slot barang */
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    /**
     * Mengembalikan teks ringkas satu baris untuk ditampilkan pada ListView katalog.
     *
     * @return ringkasan informasi barang
     */
    public String getInfoTeks() {
        return String.format("[%s] %s | Grup: %s | Harga: Rp%,.0f | Berat: %d g",
                this.kodeBarang, this.namaBarang, this.namaGrup, this.hargaRupiah, this.beratGram);
    }

    /**
     * Menyusun rincian lengkap atribut barang untuk ditampilkan pada Alert detail klik ganda.
     *
     * @return teks detail lengkap barang jastip
     */
    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = isTersedia() ? "Tersedia (Open Slot Jastip)" : "Sold Out / Tutup PO";
        String garansi = (this instanceof DapatDiasuransikan) ? "Tersedia (Elektronik)" : "Standar Packing";
        return getInfoTeks()
                + "\nAsal Batch     : " + getAsalRilis()
                + "\nTanggal Input  : " + tgl
                + "\nStatus Slot    : " + status
                + "\nProteksi       : " + garansi
                + String.format("\nEstimasi Total : Rp%,.0f (incl. Fee Jastip Rp%,.0f)",
                        hitungTotalBiaya(), FEE_JASTIP_RUPIAH)
                + "\nCatatan        : " + getCatatan();
    }

    /** Mencetak ringkasan barang ke output standar. */
    public void tampilkanInfo() {
        System.out.printf("[%s] %-12s | Grup: %-12s | Harga: Rp%,10.0f | Berat: %4d g%n",
                this.kodeBarang, this.namaBarang, this.namaGrup, this.hargaRupiah, this.beratGram);
    }

    /** Menampilkan standar packing pengiriman barang jastip. */
    public void rincianPengiriman() {
        System.out.println("    Standar Pengiriman: Bubble wrap tebal dan box karton.");
    }

    /** Alias standar pengiriman barang. */
    public void caraPinjam() {
        rincianPengiriman();
    }

    /**
     * Menghitung total biaya jastip normal (harga barang + fee jastip tetap).
     *
     * @return total biaya dalam Rupiah
     */
    public double hitungTotalBiaya() {
        return this.hargaRupiah + FEE_JASTIP_RUPIAH;
    }

    /**
     * Overloading method untuk menghitung total biaya setelah diskon persentase pada harga barang.
     *
     * @param diskonPersen persentase potongan diskon (misal: {@code 10.0})
     * @return total biaya setelah diskon ditambah fee jastip
     */
    public double hitungTotalBiaya(double diskonPersen) {
        double potongan = this.hargaRupiah * (diskonPersen / PERSEN_PEMBAGI);
        return (this.hargaRupiah - potongan) + FEE_JASTIP_RUPIAH;
    }

    /** Method abstrak untuk menentukan aturan pajak bea cukai di setiap subclass barang. */
    public abstract void hitungPajakBeaCukai();

    /** Alias perhitungan pajak bea cukai. */
    public void hitungDendaKeterlambatan() {
        hitungPajakBeaCukai();
    }
}
