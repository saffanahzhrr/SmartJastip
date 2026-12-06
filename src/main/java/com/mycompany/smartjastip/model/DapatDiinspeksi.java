package com.mycompany.smartjastip.model;

/**
 * Interface kontrak untuk barang jastip yang mendukung layanan inspeksi kondisi fisik
 * sebelum dikirimkan ke alamat pelanggan di Indonesia.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public interface DapatDiinspeksi {

    /**
     * Menjalankan pengecekan kondisi fisik barang sesuai standar kategori masing-masing.
     */
    void inspeksiKondisi();
}
