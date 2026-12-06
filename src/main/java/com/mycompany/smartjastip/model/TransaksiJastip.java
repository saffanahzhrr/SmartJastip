package com.mycompany.smartjastip.model;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 * Layanan domain yang memproses transaksi pemesanan antara {@link Pelanggan} dan {@link BarangJastip},
 * menyusun ringkasan struk, serta mencatat log permanen ke berkas teks ({@code log_transaksi.txt}).
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class TransaksiJastip {
    // Konstanta nama berkas log transaksi default (menghindari magic string)
    public static final String DEFAULT_FILE_LOG = "log_transaksi.txt";

    /**
     * Memproses transaksi dengan tanggal hari ini dan berkas log default.
     *
     * @param pelanggan pelanggan/member yang melakukan pemesanan
     * @param barang    barang jastip yang dipesan
     * @throws IOException jika terjadi kegagalan saat menulis ke berkas log
     */
    public static void prosesTransaksi(Pelanggan pelanggan, BarangJastip barang) throws IOException {
        catatTransaksi(pelanggan, barang, LocalDate.now(), DEFAULT_FILE_LOG);
    }

    /**
     * Menyusun struk pemesanan sekaligus menambahkan baris riwayat transaksi ke berkas log teks.
     *
     * @param pelanggan        pelanggan/member pemesan
     * @param barang           barang jastip yang dipesan
     * @param tanggalTransaksi tanggal transaksi pemesanan
     * @param pathLog          jalur berkas log tujuan (dapat dikustomisasi untuk pengujian)
     * @return teks ringkasan struk untuk ditampilkan pada Alert UI
     * @throws IOException jika gagal menulis ke berkas log {@code pathLog}
     */
    public static String catatTransaksi(Pelanggan pelanggan, BarangJastip barang,
            LocalDate tanggalTransaksi, String pathLog) throws IOException {
        // Bangun ringkasan struk pemesanan secara terstruktur dengan StringBuilder
        StringBuilder struk = new StringBuilder();
        struk.append("Member  : ").append(pelanggan.getNama()).append(" (").append(pelanggan.getIdPelanggan()).append(")\n");
        struk.append("Barang  : ").append(barang.getNamaBarang()).append(" - ").append(barang.getNamaGrup()).append("\n");
        struk.append("Kode    : ").append(barang.getKodeBarang()).append("\n");
        struk.append("Tanggal : ").append(tanggalTransaksi).append("\n");
        struk.append("Total   : Rp").append(String.format("%,.0f", barang.hitungTotalBiaya()))
             .append(String.format(" (Harga + Fee Jastip Rp%,.0f)\n", BarangJastip.FEE_JASTIP_RUPIAH));
        struk.append("Status  : Berhasil dicatat di sistem.\n");

        // Terapkan polimorfisme & pengecekan kontrak interface barang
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

        // File I/O Append Mode dengan try-with-resources dan propagasi IOException ke pemanggil
        try (FileWriter pipaTulis = new FileWriter(pathLog, true)) {
            String log = "[" + tanggalTransaksi + "] Member: " + pelanggan.getNama()
                    + " (" + pelanggan.getIdPelanggan() + ") | Item: " + barang.getNamaBarang()
                    + " (" + barang.getNamaGrup() + ") | Total: Rp"
                    + String.format("%,.0f", barang.hitungTotalBiaya()) + "\n";
            pipaTulis.write(log);
        }

        return struk.toString();
    }
}
