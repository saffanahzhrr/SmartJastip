package com.mycompany.smartjastip;

/**
 * Custom Exception untuk menangani kasus ketika barang tidak ditemukan
 * dalam daftar koleksi Toko Jastip.
 */
public class BarangTidakDitemukanException extends Exception {
    public BarangTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
