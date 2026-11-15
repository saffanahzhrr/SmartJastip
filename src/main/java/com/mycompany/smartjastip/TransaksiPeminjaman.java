package com.mycompany.smartjastip;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Class TransaksiPeminjaman sesuai nama kelas pada modul praktikum Pertemuan 10 dan 11.
 */
public class TransaksiPeminjaman extends TransaksiJastip {

    public static void prosesPinjam(Pelanggan anggota, BarangJastip koleksi) {
        prosesTransaksi(anggota, koleksi);
    }
}
