package com.mycompany.smartjastip;

import java.io.FileWriter;
import java.io.IOException;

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

        // 1. FILE I/O (WRITE): Menulis riwayat transaksi ke dalam format teks biasa
        // Parameter 'true' pada FileWriter berarti kita menambahkan (append) data, bukan menimpanya
        try {
            FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true);
            String log = "Peminjam: " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ") | Item: " + barang.getNamaBarang() + " (" + barang.getNamaGrup() + ") | Total: Rp" + String.format("%,.0f", barang.hitungTotalBiaya()) + "\n";
            pipaTulis.write(log); // Menyemprotkan data teks ke dalam file
            pipaTulis.close();
            System.out.println("-> [SYSTEM LOG] Transaksi berhasil dicatat ke file log_transaksi.txt");
        } catch (IOException e) {
            System.out.println("Peringatan: Gagal menulis log transaksi ke file. " + e.getMessage());
        }
    }

    // Alias method untuk keselarasan modul praktikum
    public static void prosesPinjam(Pelanggan anggota, BarangJastip koleksi) {
        prosesTransaksi(anggota, koleksi);
    }

    public static void prosesPemesanan(Pelanggan pelanggan, BarangJastip barang) {
        prosesTransaksi(pelanggan, barang);
    }
}
