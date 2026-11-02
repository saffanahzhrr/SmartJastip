package com.mycompany.smartjastip;

/**
 * Class Entitas Pendukung Mandiri untuk menerapkan konsep AGGREGATION (Agregasi).
 * 
 * Karakteristik Agregasi:
 * 1. Objek Pelanggan memiliki siklus hidup yang mandiri (Independent Lifecycle).
 * 2. Menggambarkan relasi "Has-A" (Toko memiliki data Pelanggan).
 * 3. Objek Pelanggan diciptakan di LUAR TokoJastip (di class main), lalu disuntikkan
 *    ke dalam TokoJastip melalui method tambahPelanggan().
 * 4. Jika TokoJastip dihapus, data Pelanggan tetap eksis secara logis.
 */
public class Pelanggan {
    private String npm;  // Digunakan sebagai ID Pelanggan / NPM
    private String nama;

    public Pelanggan(String npm, String nama) {
        this.npm = npm;
        this.nama = nama;
    }

    public String getNpm() {
        return this.npm;
    }

    public String getNama() {
        return this.nama;
    }

    // Alias method untuk konteks aplikasi Jastip
    public String getIdPelanggan() {
        return this.npm;
    }
}
