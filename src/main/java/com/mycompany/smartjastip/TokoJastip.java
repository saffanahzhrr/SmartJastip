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

    public void simpanDataKeFile() {
        try {
            FileOutputStream fileKeluar = new FileOutputStream("data_jastip.dat");
            ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);

            mesinPembeku.writeObject(this.daftarKoleksi);
            mesinPembeku.writeObject(this.dataMember);

            mesinPembeku.close();
            System.out.println("-> [SYSTEM LOG] Seluruh data berhasil disimpan (Serialization) ke dalam Harddisk!");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile() {
        try {
            File cekFile = new File("data_jastip.dat");
            if (!cekFile.exists()) {
                cekFile = new File("data_perpustakaan.dat");
                if (!cekFile.exists()) return;
            }

            FileInputStream fileMasuk = new FileInputStream(cekFile);
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);

            this.daftarKoleksi = (ArrayList<BarangJastip>) mesinPembangkit.readObject();
            this.dataMember = (HashMap<String, Pelanggan>) mesinPembangkit.readObject();

            BarangJastip.setTotalBarangTerdaftar(this.daftarKoleksi.size());

            mesinPembangkit.close();
            System.out.println("-> [SYSTEM LOG] Data sistem berhasil dimuat ulang dari penyimpanan.");
        } catch (Exception e) {
            System.out.println("-> [SYSTEM ERROR] Gagal memuat data: " + e.getMessage());
        }
    }

    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi ---");
        try {
            File fileLog = new File("log_transaksi.txt");
            if (!fileLog.exists()) {
                System.out.println("Belum ada log transaksi.");
                return;
            }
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

    public void cariKoleksi(String judul) throws BarangTidakDitemukanException {
        cariBarang(judul);
    }

    public void cariBarang(String nama) throws BarangTidakDitemukanException {
        System.out.println("Mencari Barang dengan Nama/Grup: " + nama);
        boolean ditemukan = false;
        for (BarangJastip k : daftarKoleksi) {
            if (k.getNamaBarang().equalsIgnoreCase(nama) || k.getNamaGrup().equalsIgnoreCase(nama)) {
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new BarangTidakDitemukanException("Gagal: Barang dengan nama/grup '" + nama + "' tidak terdaftar di sistem.");
        }
    }

    public void cariMember(String id) {
        Pelanggan p = getMember(id);
        if (p != null) {
            System.out.println("Ditemukan! Nama: " + p.getNama());
        } else {
            System.out.println("Member dengan ID tersebut tidak terdaftar.");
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
            System.out.println("- ID: " + a.getId() + " | Nama: " + a.getNama());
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

    public int getJumlahMember() {
        return this.dataMember.size();
    }

    public String getSemuaBarangTeks() {
        if (daftarKoleksi.isEmpty()) {
            return "Belum ada barang jastip yang tersimpan di sistem.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < daftarKoleksi.size(); i++) {
            sb.append(i + 1).append(". ")
              .append(daftarKoleksi.get(i).getInfoTeks())
              .append("\n");
        }
        return sb.toString();
    }

    public String cariBarangLiveTeks(String kataKunci) {
        if (kataKunci == null || kataKunci.trim().isEmpty()) {
            return getSemuaBarangTeks();
        }
        String keyword = kataKunci.trim().toLowerCase();
        StringBuilder sb = new StringBuilder();
        int nomor = 1;
        for (BarangJastip b : daftarKoleksi) {
            if (b.getNamaBarang().toLowerCase().contains(keyword)
                    || b.getNamaGrup().toLowerCase().contains(keyword)
                    || b.getKodeBarang().toLowerCase().contains(keyword)) {
                sb.append(nomor++).append(". ")
                  .append(b.getInfoTeks())
                  .append("\n");
            }
        }
        if (sb.length() == 0) {
            return "Tidak ada barang jastip yang cocok dengan kata kunci: \"" + kataKunci + "\"";
        }
        return sb.toString();
    }

    public String getSemuaMemberTeks() {
        if (dataMember.isEmpty()) {
            return "Belum ada member yang terdaftar.";
        }
        StringBuilder sb = new StringBuilder("=== DAFTAR MEMBER SMART JASTIP ===\n");
        int nomor = 1;
        for (Pelanggan p : dataMember.values()) {
            sb.append(nomor++).append(". ID: ").append(p.getId())
              .append(" | Nama: ").append(p.getNama()).append("\n");
        }
        return sb.toString();
    }

    public String getLogTransaksiTeks() {
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            return "Belum ada riwayat log transaksi (log_transaksi.txt belum ditemukan).";
        }
        StringBuilder sb = new StringBuilder("=== RIWAYAT LOG TRANSAKSI ===\n");
        try (Scanner mesinBaca = new Scanner(fileLog)) {
            while (mesinBaca.hasNextLine()) {
                sb.append(mesinBaca.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membuka file log transaksi: " + e.getMessage();
        }
        return sb.toString();
    }

    public void setNamaJastipan(String namaJastipan) {
        this.namaJastipan = namaJastipan;
    }

    public boolean isKodeBarangTerdaftar(String kode) {
        if (kode == null) return false;
        String target = kode.trim();
        for (BarangJastip b : daftarKoleksi) {
            if (b.getKodeBarang().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public boolean isIdMemberTerdaftar(String id) {
        return getMember(id) != null;
    }

    public ArrayList<Pelanggan> getDaftarMember() {
        return new ArrayList<>(this.dataMember.values());
    }

    public void hapusBarang(int index) {
        if (index < 0 || index >= daftarKoleksi.size()) {
            throw new IndexOutOfBoundsException("Indeks barang tidak valid.");
        }
        daftarKoleksi.remove(index);
        BarangJastip.setTotalBarangTerdaftar(daftarKoleksi.size());
    }

    public BarangJastip cariBarangObjek(String kataKunci) throws BarangTidakDitemukanException {
        String target = kataKunci.trim();
        for (BarangJastip b : daftarKoleksi) {
            if (b.getNamaBarang().equalsIgnoreCase(target)
                    || b.getKodeBarang().equalsIgnoreCase(target)) {
                return b;
            }
        }
        throw new BarangTidakDitemukanException(
                "Barang dengan kode/nama '" + kataKunci + "' tidak terdaftar di sistem.");
    }
}