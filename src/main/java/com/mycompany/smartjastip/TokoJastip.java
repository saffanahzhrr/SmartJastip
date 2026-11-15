package com.mycompany.smartjastip;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class TokoJastip {
    private String namaJastipan;

    private GudangPenyimpanan ruangTransaksiUtama;

    private ArrayList<BarangJastip> daftarKoleksi;
    private HashMap<String, Pelanggan> dataMember;

    public TokoJastip(String namaToko) {
        this.namaJastipan = namaToko;

        this.ruangTransaksiUtama = new GudangPenyimpanan("Gudang Transit Seoul - Incheon", 500);

        this.daftarKoleksi = new ArrayList<>();
        this.dataMember = new HashMap<>();
    }

    public void bukaJastipan() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaJastipan + " ***");
        ruangTransaksiUtama.bukaRuangan();
    }

    public void bukaToko() {
        bukaJastipan();
    }

    public void bukaPerpustakaan() {
        bukaJastipan();
    }

    // --- FITUR SERIALIZATION (MEMBEKUKAN OBJEK KE FILE) ---
    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_jastip.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            // Kita bisa langsung membekukan seluruh struktur ArrayList & HashMap sekaligus
            mesinPembeku.writeObject(this.daftarKoleksi);
            mesinPembeku.writeObject(this.dataMember);

            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke dalam Harddisk!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    // --- FITUR DESERIALIZATION (MENGHIDUPKAN OBJEK DARI FILE) ---
    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_jastip.dat");
            if (!cekFile.exists()) {
                cekFile = new File("data_perpustakaan.dat");
                if (!cekFile.exists()) return; // Jika file belum ada (baru pertama kali buka), batalkan proses
            }

            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);

            // Merakit kembali (Deserialize) byte menjadi bentuk ArrayList & HashMap
            this.daftarKoleksi = (ArrayList<BarangJastip>) mesinPembangkit.readObject();
            this.dataMember = (HashMap<String, Pelanggan>) mesinPembangkit.readObject();

            // Mengembalikan nilai static karena variabel static tidak ikut di-serialize
            BarangJastip.setTotalBarangTerdaftar(this.daftarKoleksi.size());

            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    // --- FITUR MEMBACA FILE TEKS (READ) ---
    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi ---");
        try {
            File fileLog = new File("log_transaksi.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log transaksi.");
                return;
            }
            // Menggunakan Scanner untuk membaca teks di dalam file, baris demi baris
            Scanner mesinBaca = new Scanner(fileLog);
            while (mesinBaca.hasNextLine()) {
                System.out.println(mesinBaca.nextLine());
            }
            mesinBaca.close();
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log.");
        }
    }

    public void tambahKoleksi(BarangJastip k) {
        daftarKoleksi.add(k);
        System.out.println("Sukses! Koleksi ditambahkan. (Total Koleksi: " + daftarKoleksi.size() + ")");
    }

    public void tambahBarang(BarangJastip b) {
        tambahKoleksi(b);
    }

    public void tambahMember(Pelanggan a) {
        dataMember.put(a.getId(), a);
        System.out.println("Berhasil menambahkan member!");
    }

    public void tambahPelanggan(Pelanggan p) {
        tambahMember(p);
    }

    public void tambahAnggota(Pelanggan a) {
        tambahMember(a);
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

    public void cariMember(String id) {
        Pelanggan p = getMember(id);
        if (p != null) {
            System.out.println("Ditemukan! Nama: " + p.getNama());
        } else {
            System.out.println("Member dengan NPM/ID tersebut tidak terdaftar.");
        }
    }

    public void cariPelanggan(String id) {
        cariMember(id);
    }

    public void cariAnggota(String id) {
        cariMember(id);
    }

    public void lihatSemuaMember() {
        System.out.println("Total Member Terdaftar: " + dataMember.size());
        for (Pelanggan a : dataMember.values()) {
            System.out.println("- NPM/ID: " + a.getId() + " | Nama: " + a.getNama());
        }
    }

    public void lihatSemuaPelanggan() {
        lihatSemuaMember();
    }

    public void lihatSemuaAnggota() {
        lihatSemuaMember();
    }

    public Pelanggan getMember(String id) {
        if (id == null) return null;
        if (dataMember.containsKey(id)) {
            return dataMember.get(id);
        }
        for (String key : dataMember.keySet()) {
            if (key.equalsIgnoreCase(id.trim())) {
                return dataMember.get(key);
            }
        }
        return null;
    }

    public Pelanggan getPelanggan(String id) {
        return getMember(id);
    }

    public Pelanggan getAnggota(String id) {
        return getMember(id);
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

    public ArrayList<BarangJastip> getDaftarKoleksi() {
        return this.daftarKoleksi;
    }

    public HashMap<String, Pelanggan> getDataMember() {
        return this.dataMember;
    }

    public HashMap<String, Pelanggan> getDataAnggota() {
        return this.dataMember;
    }

    public String getNamaJastipan() {
        return this.namaJastipan;
    }

    public String getNamaToko() {
        return this.namaJastipan;
    }

    public String getNamaPerpus() {
        return this.namaJastipan;
    }

    public GudangPenyimpanan getRuangTransaksiUtama() {
        return this.ruangTransaksiUtama;
    }

    public GudangPenyimpanan getRuangBacaUtama() {
        return this.ruangTransaksiUtama;
    }
}
