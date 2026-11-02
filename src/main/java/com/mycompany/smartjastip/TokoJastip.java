package com.mycompany.smartjastip;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class Induk Pengelola Sistem yang menerapkan konsep:
 * 1. COMPOSITION (Komposisi):
 *    Memiliki objek komponen internal GudangPenyimpanan (ruangBacaUtama) yang
 *    diciptakan secara langsung (new) di dalam tubuh Constructor.
 * 
 * 2. AGGREGATION (Agregasi):
 *    Mengelola struktur data ArrayList<BarangJastip> dan HashMap<String, Pelanggan>.
 *    Objek-objek mandiri ini dibuat di luar kelas lalu disuntikkan/dimasukkan
 *    melalui method tambahKoleksi() dan tambahAnggota().
 */
public class TokoJastip {
    private String namaPerpus;

    // KOMPOSISI: Objek komponen internal
    private GudangPenyimpanan ruangBacaUtama;

    // AGREGASI: Penampung objek entitas mandiri
    private ArrayList<BarangJastip> daftarKoleksi;
    private HashMap<String, Pelanggan> dataAnggota;

    public TokoJastip(String namaToko) {
        this.namaPerpus = namaToko;

        // KOMPOSISI: Objek anak diciptakan secara INTERNAL di dalam Constructor
        // Jika Toko dihapus, gudang internal ini ikut musnah secara logis.
        this.ruangBacaUtama = new GudangPenyimpanan("Gudang Transit Seoul - Incheon", 500);

        // AGREGASI: Inisialisasi struktur data penampung objek mandiri
        this.daftarKoleksi = new ArrayList<>();
        this.dataAnggota = new HashMap<>();
    }

    public void bukaPerpustakaan() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaPerpus + " ***");
        ruangBacaUtama.bukaRuangan();
    }

    public void bukaToko() {
        bukaPerpustakaan();
    }

    public void tambahKoleksi(BarangJastip k) {
        daftarKoleksi.add(k);
        System.out.println("Sukses! Koleksi ditambahkan. (Total Koleksi: " + daftarKoleksi.size() + ")");
    }

    public void tambahBarang(BarangJastip b) {
        tambahKoleksi(b);
    }

    public void tambahAnggota(Pelanggan a) {
        dataAnggota.put(a.getNpm(), a);
        System.out.println("Berhasil menambahkan anggota!");
    }

    public void tambahPelanggan(Pelanggan p) {
        tambahAnggota(p);
    }

    public void lihatSemuaKoleksi() {
        if (daftarKoleksi.isEmpty()) {
            System.out.println("Belum ada koleksi yang tersimpan.");
            return;
        }
        for (int i = 0; i < daftarKoleksi.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarKoleksi.get(i).tampilkanInfo();
        }
    }

    public void lihatSemuaBarang() {
        lihatSemuaKoleksi();
    }

    public void cariKoleksi(String judul) throws KoleksiTidakDitemukanException {
        System.out.println("Mencari Koleksi dengan Judul: " + judul);
        boolean ditemukan = false;
        for (BarangJastip k : daftarKoleksi) {
            if (k.getNamaBarang().equalsIgnoreCase(judul) || k.getNamaGrup().equalsIgnoreCase(judul)) {
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new KoleksiTidakDitemukanException("Gagal: Koleksi dengan judul '" + judul + "' tidak terdaftar di sistem.");
        }
    }

    public void cariBarang(String nama) throws BarangTidakDitemukanException {
        try {
            cariKoleksi(nama);
        } catch (KoleksiTidakDitemukanException e) {
            throw new BarangTidakDitemukanException(e.getMessage());
        }
    }

    public void cariAnggota(String npm) {
        if (dataAnggota.containsKey(npm)) {
            System.out.println("Ditemukan! Nama: " + dataAnggota.get(npm).getNama());
        } else {
            System.out.println("Anggota dengan NPM tersebut tidak terdaftar.");
        }
    }

    public void cariPelanggan(String id) {
        cariAnggota(id);
    }

    public void lihatSemuaAnggota() {
        System.out.println("Total Anggota Terdaftar: " + dataAnggota.size());
        for (Pelanggan a : dataAnggota.values()) {
            System.out.println("- NPM: " + a.getNpm() + " | Nama: " + a.getNama());
        }
    }

    public void lihatSemuaPelanggan() {
        lihatSemuaAnggota();
    }

    public Pelanggan getAnggota(String npm) {
        return dataAnggota.get(npm);
    }

    public Pelanggan getPelanggan(String id) {
        return getAnggota(id);
    }

    public BarangJastip getKoleksiInt(int index) {
        return daftarKoleksi.get(index);
    }

    public BarangJastip getBarangInt(int index) {
        return getKoleksiInt(index);
    }

    public int getJumlahKoleksi() {
        return daftarKoleksi.size();
    }

    public int getJumlahBarang() {
        return getJumlahKoleksi();
    }

    public String getNamaPerpus() {
        return this.namaPerpus;
    }

    public String getNamaToko() {
        return this.namaPerpus;
    }

    public GudangPenyimpanan getRuangBacaUtama() {
        return this.ruangBacaUtama;
    }
}
