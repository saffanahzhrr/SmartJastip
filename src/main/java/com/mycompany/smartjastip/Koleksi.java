package com.mycompany.smartjastip;

import java.io.Serializable;

/**
 * Class Koleksi sebagai abstract class kompatibilitas modul praktikum.
 */
public abstract class Koleksi extends BarangJastip implements Serializable {
    private static final long serialVersionUID = 1L;

    public Koleksi(String kodeBarang, String namaBarang, String namaGrup, double hargaRupiah, int beratGram) {
        super(kodeBarang, namaBarang, namaGrup, hargaRupiah, beratGram);
    }
}
