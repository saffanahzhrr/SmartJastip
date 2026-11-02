package com.mycompany.smartjastip;

/**
 * Class Transaksi / Layanan untuk menerapkan konsep ASSOCIATION (Asosiasi).
 * 
 * Karakteristik Asosiasi:
 * 1. Bentuk relasi antar-objek yang paling longgar (Loose Coupling).
 * 2. Objek Pelanggan dan objek BarangJastip berinteraksi hanya lewat method
 *    (dilewatkan sebagai parameter method).
 * 3. Masing-masing objek memiliki siklus hidup mandiri dan tidak saling memiliki.
 */
public class TransaksiJastip {

    public static void prosesTransaksi(Pelanggan pelanggan, BarangJastip barang) {
        System.out.println("\n===== STRUK TRANSAKSI =====");
        System.out.println("Peminjam : " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ")");
        System.out.println("Item     : " + barang.getNamaBarang() + " (" + barang.getNamaGrup() + ")");
        System.out.println("Status   : Berhasil dicatat di sistem.");
        System.out.println("----------------------------------------");
        
        barang.rincianPengiriman();

        if (barang instanceof DapatDiinspeksi) {
            ((DapatDiinspeksi) barang).inspeksiKondisi();
        }

        if (barang instanceof DapatDiasuransikan) {
            ((DapatDiasuransikan) barang).klaimGaransi();
        }

        System.out.printf("Total    : Rp%,.0f (Harga + Fee Jastip Rp50.000)%n", barang.hitungTotalBiaya());
        System.out.println("========================================");
    }

    // Alias method untuk keselarasan 100% dengan modul praktikum
    public static void prosesPinjam(Pelanggan anggota, BarangJastip koleksi) {
        prosesTransaksi(anggota, koleksi);
    }

    public static void prosesPemesanan(Pelanggan pelanggan, BarangJastip barang) {
        prosesTransaksi(pelanggan, barang);
    }
}
