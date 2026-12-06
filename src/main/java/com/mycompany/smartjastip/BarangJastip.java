package com.mycompany.smartjastip;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class BarangJastip implements Serializable {
    private static final long serialVersionUID = 1L;

    private String kodeBarang;
    private String namaBarang;
    private String namaGrup;
    private double hargaRupiah;
    private int beratGram;

    private String asalRilis = "Korea Selatan (Weverse/Ktown4u)";
    private LocalDate tanggalMasuk;
    private String catatan = "-";
    private Boolean tersedia = Boolean.TRUE;

    public static int totalKoleksiBerhasilDibuat = 0;
    private static int totalBarangTerdaftar = 0;

    public BarangJastip(String kodeBarang, String namaBarang, String namaGrup, double hargaRupiah, int beratGram) {
        if (kodeBarang == null || kodeBarang.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang tidak boleh kosong!");
        }
        this.kodeBarang = kodeBarang.trim();
        this.namaBarang = namaBarang;
        this.namaGrup = namaGrup;
        setHargaRupiah(hargaRupiah);
        setBeratGram(beratGram);

        totalBarangTerdaftar++;
        totalKoleksiBerhasilDibuat++;
    }
    
    public static int getTotalBarangTerdaftar() {
        return totalBarangTerdaftar;
    }

    public static void setTotalBarangTerdaftar(int total) {
        totalBarangTerdaftar = total;
        totalKoleksiBerhasilDibuat = total;
    }
    
    public String getKodeBarang() {
        return this.kodeBarang;
    }
    
    public void setKodeBarang(String kodeBarang) {
        if (kodeBarang != null && !kodeBarang.trim().isEmpty()) {
            this.kodeBarang = kodeBarang;
        } else {
            System.out.println("Peringatan! Kode Barang tidak boleh kosong.");
        }
    }
    
    public String getNamaBarang() {
        return this.namaBarang;
    }

    public String getJudul() {
        return this.namaBarang;
    }
    
    public void setNamaBarang(String namaBarang) {
        if (namaBarang != null && !namaBarang.trim().isEmpty()) {
            this.namaBarang = namaBarang;
        } else {
            System.out.println("Peringatan! Nama barang tidak boleh kosong.");
        }
    }
    
    public String getNamaGrup() {
        return this.namaGrup;
    }

    public String getPengarang() {
        return this.namaGrup;
    }
    
    public void setNamaGrup(String namaGrup) {
        if (namaGrup != null && !namaGrup.trim().isEmpty()) {
            this.namaGrup = namaGrup;
        } else {
            System.out.println("Peringatan! Nama grup tidak boleh kosong.");
        }
    }
    
    public double getHargaRupiah() {
        return this.hargaRupiah;
    }
    
    public void setHargaRupiah(double hargaRupiah) {
        if (hargaRupiah > 0) {
            this.hargaRupiah = hargaRupiah;
        } else {
            throw new IllegalArgumentException("Harga barang harus bernilai lebih dari Rp 0!");
        }
    }

    public int getBeratGram() {
        return this.beratGram;
    }

    public void setBeratGram(int beratGram) {
        if (beratGram >= 10) {
            this.beratGram = beratGram;
        } else {
            throw new IllegalArgumentException("Berat barang minimal 10 gram!");
        }
    }

    public String getAsalRilis() {
        return (asalRilis == null || asalRilis.isBlank()) ? "Korea Selatan (Weverse/Ktown4u)" : asalRilis;
    }

    public void setAsalRilis(String asalRilis) {
        this.asalRilis = asalRilis;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? "-" : catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public boolean isTersedia() {
        return tersedia == null || tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getInfoTeks() {
        return String.format("[%s] %s | Grup: %s | Harga: Rp%,.0f | Berat: %d g",
                this.kodeBarang, this.namaBarang, this.namaGrup, this.hargaRupiah, this.beratGram);
    }

    public String getDetailLengkap() {
        String tgl = (tanggalMasuk != null) ? tanggalMasuk.toString() : "-";
        String status = isTersedia() ? "Tersedia (Open Slot Jastip)" : "Sold Out / Tutup PO";
        String garansi = (this instanceof DapatDiasuransikan) ? "Tersedia (Elektronik)" : "Standar Packing";
        return getInfoTeks()
                + "\nAsal Batch     : " + getAsalRilis()
                + "\nTanggal Input  : " + tgl
                + "\nStatus Slot    : " + status
                + "\nProteksi       : " + garansi
                + String.format("\nEstimasi Total : Rp%,.0f (incl. Fee Jastip Rp50.000)", hitungTotalBiaya())
                + "\nCatatan        : " + getCatatan();
    }

    public void tampilkanInfo() {
        System.out.printf("[%s] %-12s | Grup: %-12s | Harga: Rp%,10.0f | Berat: %4d g%n",
                this.kodeBarang, this.namaBarang, this.namaGrup, this.hargaRupiah, this.beratGram);
    }
    
    public void rincianPengiriman() {
        System.out.println("    Standar Pengiriman: Bubble wrap tebal dan box karton.");
    }

    public void caraPinjam() {
        rincianPengiriman();
    }
    
    public double hitungTotalBiaya() {
        double feeJastip = 50000;
        return this.hargaRupiah + feeJastip;
    }
    
    public double hitungTotalBiaya(double diskonPersen) {
        double feeJastip = 50000;
        double potongan = this.hargaRupiah * (diskonPersen / 100.0);
        return (this.hargaRupiah - potongan) + feeJastip;
    }
    
    public abstract void hitungPajakBeaCukai();

    public void hitungDendaKeterlambatan() {
        hitungPajakBeaCukai();
    }
}