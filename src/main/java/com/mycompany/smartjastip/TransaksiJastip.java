package com.mycompany.smartjastip;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class TransaksiJastip {

    public static void prosesTransaksi(Pelanggan pelanggan, BarangJastip barang) {
        prosesTransaksiGUI(pelanggan, barang, LocalDate.now());
    }

    public static String prosesTransaksiGUI(Pelanggan pelanggan, BarangJastip barang, LocalDate tanggalTransaksi) {
        StringBuilder struk = new StringBuilder();
        struk.append("Member  : ").append(pelanggan.getNama()).append(" (").append(pelanggan.getIdPelanggan()).append(")\n");
        struk.append("Barang  : ").append(barang.getNamaBarang()).append(" - ").append(barang.getNamaGrup()).append("\n");
        struk.append("Kode    : ").append(barang.getKodeBarang()).append("\n");
        struk.append("Tanggal : ").append(tanggalTransaksi).append("\n");
        struk.append("Total   : Rp").append(String.format("%,.0f", barang.hitungTotalBiaya()))
             .append(" (Harga + Fee Jastip Rp50.000)\n");
        struk.append("Status  : Berhasil dicatat di sistem.\n");

        barang.rincianPengiriman();
        if (barang instanceof DapatDiinspeksi) {
            ((DapatDiinspeksi) barang).inspeksiKondisi();
            struk.append("Inspeksi: Lulus pengecekan fisik standar jastip.\n");
        }
        if (barang instanceof DapatDiasuransikan) {
            ((DapatDiasuransikan) barang).klaimGaransi();
            struk.append("Asuransi: Dilindungi garansi unit elektronik.");
        } else {
            struk.append("Asuransi: Packing bubble wrap + kardus standar.");
        }

        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            String log = "[" + tanggalTransaksi + "] Member: " + pelanggan.getNama()
                    + " (" + pelanggan.getIdPelanggan() + ") | Item: " + barang.getNamaBarang()
                    + " (" + barang.getNamaGrup() + ") | Total: Rp"
                    + String.format("%,.0f", barang.hitungTotalBiaya()) + "\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            struk.append("\n[Peringatan Log] Gagal menulis log_transaksi.txt: ").append(e.getMessage());
        }

        return struk.toString();
    }

    public static void prosesPinjam(Pelanggan anggota, BarangJastip koleksi) {
        prosesTransaksi(anggota, koleksi);
    }

    public static void prosesPemesanan(Pelanggan pelanggan, BarangJastip barang) {
        prosesTransaksi(pelanggan, barang);
    }
}