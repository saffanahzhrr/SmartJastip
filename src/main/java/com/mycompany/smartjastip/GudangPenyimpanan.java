package com.mycompany.smartjastip;

import java.io.Serializable;

public class GudangPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String namaRuangan;
    private int kapasitasGudang;

    public GudangPenyimpanan(String namaRuangan, int kapasitasGudang) {
        this.namaRuangan = namaRuangan;
        this.kapasitasGudang = kapasitasGudang;
    }

    public void bukaGudang() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasGudang + " slot barang.");
    }

    public void bukaRuangan() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasGudang + " kursi/slot.");
    }

    public String getNamaRuangan() {
        return this.namaRuangan;
    }

    public int getKapasitasGudang() {
        return this.kapasitasGudang;
    }

    public int getKapasitasKursi() {
        return this.kapasitasGudang;
    }
}
