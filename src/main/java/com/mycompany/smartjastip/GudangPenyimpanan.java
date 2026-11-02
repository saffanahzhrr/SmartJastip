package com.mycompany.smartjastip;

/**
 * Class Komponen Internal untuk menerapkan konsep COMPOSITION (Komposisi).
 * 
 * Karakteristik Komposisi:
 * 1. Objek GudangPenyimpanan merupakan bagian integral (internal) dari TokoJastip.
 * 2. Memiliki hubungan kepemilikan mutlak dan saling bergantung hidup-mati (Has-A).
 * 3. Diciptakan secara langsung (new) di dalam Constructor kelas induk (TokoJastip).
 * 4. Jika objek TokoJastip dihapus, gudang internal ini ikut musnah secara logis.
 */
public class GudangPenyimpanan {
    private String namaRuangan; // Mengikuti namaRuangan pada modul agar seragam
    private int kapasitasKursi; // Mengikuti kapasitasKursi/slot pada modul

    public GudangPenyimpanan(String namaRuangan, int kapasitasKursi) {
        this.namaRuangan = namaRuangan;
        this.kapasitasKursi = kapasitasKursi;
    }

    public void bukaGudang() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasKursi + " slot barang.");
    }

    // Alias method agar kompatibel penuh dengan method bukaRuangan() pada modul
    public void bukaRuangan() {
        System.out.println("-> [" + this.namaRuangan + "] dibuka. Kapasitas: " + this.kapasitasKursi + " kursi/slot.");
    }

    public String getNamaRuangan() {
        return this.namaRuangan;
    }

    public int getKapasitasKursi() {
        return this.kapasitasKursi;
    }
}
