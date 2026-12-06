package com.mycompany.smartjastip.model;

import java.io.Serializable;

/**
 * Merepresentasikan fasilitas gudang penyimpanan transit (Seoul - Incheon) yang dimiliki oleh {@link TokoJastip}.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class GudangPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String namaRuangan;
    private int kapasitasGudang;

    /**
     * Membuat instance {@code GudangPenyimpanan} baru.
     *
     * @param namaRuangan     nama ruangan atau gudang transit
     * @param kapasitasGudang kapasitas maksimal slot penyimpanan barang
     */
    public GudangPenyimpanan(String namaRuangan, int kapasitasGudang) {
        this.namaRuangan = namaRuangan;
        this.kapasitasGudang = kapasitasGudang;
    }

    /** Membuka gudang penyimpanan dan mencetak informasi kapasitas ke konsol. */
    public void bukaGudang() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasGudang + " slot barang.");
    }

    /** Membuka ruangan transit saat sistem toko diinisialisasi. */
    public void bukaRuangan() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasGudang + " kursi/slot.");
    }

    /** @return nama ruangan atau gudang */
    public String getNamaRuangan() {
        return this.namaRuangan;
    }

    /** @return kapasitas maksimal gudang */
    public int getKapasitasGudang() {
        return this.kapasitasGudang;
    }

    /** @return kapasitas maksimal slot ruangan */
    public int getKapasitasKursi() {
        return this.kapasitasGudang;
    }
}
