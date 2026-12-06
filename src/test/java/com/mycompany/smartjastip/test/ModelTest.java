package com.mycompany.smartjastip.test;

import com.mycompany.smartjastip.model.*;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

/**
 * Pengujian Unit dan Integrasi mandiri untuk lapisan Model Smart Jastip K-Pop.
 * Berkat penerapan arsitektur MVC, seluruh aturan bisnis dan File I/O dapat diuji secara otomatis
 * menggunakan keyword {@code assert} (VM option {@code -ea}) tanpa harus menjalankan GUI JavaFX.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class ModelTest {

    /**
     * Menjalankan 6 skenario pengujian (Positive, Negative, Encapsulation, dan Integration File I/O).
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN UNIT & INTEGRATION TEST SMARTJASTIP ===");

        // TC-01 (Positive Test Case): Memastikan konstruksi Album valid dan perhitungan biaya + fee akurat
        try {
            Album album = new Album("ALB-01", "New Wave", "TREASURE", 285000, 650, "Ice Ver.", true);
            assert "ALB-01".equals(album.getKodeBarang()) : "Kode barang tidak sesuai";
            assert album.hitungTotalBiaya() == 335000.0 : "Perhitungan total biaya seharusnya 335.000";
            System.out.println("[PASS] TC-01: Pembuatan objek Album valid & hitungTotalBiaya akurat.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-01: " + e.getMessage());
        }

        // TC-02 (Negative Test Case): Memastikan Model menolak harga <= 0 dan berat < 10 gram
        try {
            new Lightstick("LS-99", "Invalid Stick", "TestGroup", -5000, 5, "Ver 1", false);
            System.out.println("[FAIL] TC-02: Seharusnya melempar IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-02: Harga dan berat tidak valid ditolak -> " + e.getMessage());
        }

        // TC-03 (Negative Test Case): Memastikan Model menolak format ID Member yang tidak sesuai CUST-XXX
        try {
            new Member("INVALID-1", "Ahyeon", "ahyeon@yg.kr");
            System.out.println("[FAIL] TC-03: Seharusnya menolak format ID Member tidak valid.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-03: Validasi format ID Member tepat -> " + e.getMessage());
        }

        // TC-04 (Negative & Encapsulation Test): List dari Model bersifat read-only (unmodifiableList)
        try {
            TokoJastip model = new TokoJastip("Uji Enkapsulasi", "test_jastip.dat", "test_jastip_log.txt");
            model.tambahKoleksi(new Photocard("PC-01", "Choom", "BABYMONSTER", 175000, 25, "Ahyeon", "Weverse"));
            assert model.getJumlahKoleksi() == 1 : "Jumlah barang seharusnya 1";
            List<BarangJastip> readOnly = model.getDaftarKoleksi();
            // Operasi mutasi langsung dari luar Model wajib melempar UnsupportedOperationException
            readOnly.clear();
            System.out.println("[FAIL] TC-04: Seharusnya melempar UnsupportedOperationException.");
        } catch (UnsupportedOperationException e) {
            System.out.println("[PASS] TC-04: Enkapsulasi unmodifiableList & getJumlahKoleksi valid.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-04: " + e.getMessage());
        }

        // TC-05 (Negative Test Case): Memastikan TokoJastip menolak pendaftaran ID Member duplikat
        try {
            TokoJastip model = new TokoJastip("Uji Duplikasi", "test_jastip.dat", "test_jastip_log.txt");
            model.tambahMember(new Member("CUST-001", "Saffanah", "saffanah@unila.ac.id"));
            model.tambahMember(new Member("CUST-001", "Member Duplikat", "dup@unila.ac.id"));
            System.out.println("[FAIL] TC-05: Seharusnya menolak duplikasi ID Member.");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] TC-05: Duplikasi ID Member ditolak di Model -> " + e.getMessage());
        }

        // TC-06 (Integration Test File I/O): Uji simpan ke .dat & .txt lalu muat kembali oleh instance baru
        String fileDbUji = "test_jastip.dat";
        String fileLogUji = "test_jastip_log.txt";
        try {
            TokoJastip modelSimpan = new TokoJastip("Uji I/O Jastip", fileDbUji, fileLogUji);
            modelSimpan.tambahKoleksi(new Lightstick("LS-01", "Teulight", "TREASURE", 850000, 480, "Ver 2", true));
            modelSimpan.tambahMember(new Member("CUST-001", "Saffanah Azzahra", "saffanah@unila.ac.id"));
            modelSimpan.prosesPemesanan("CUST-001", 0, LocalDate.now());
            modelSimpan.simpanDataKeFile();

            // Buat instance Model baru untuk mensimulasikan aplikasi ditutup lalu dibuka kembali
            TokoJastip modelMuat = new TokoJastip("Uji I/O Jastip", fileDbUji, fileLogUji);
            modelMuat.muatDataDariFile();
            BarangJastip ditemukan = modelMuat.cariBarangObjek("LS-01");
            assert ditemukan != null && modelMuat.getJumlahKoleksi() == 1 : "Barang gagal dimuat";
            assert modelMuat.getJumlahMember() == 1 : "Member gagal dimuat";
            assert modelMuat.getLogTransaksiTeks().contains("CUST-001") : "Log transaksi tidak tercatat";
            System.out.println("[PASS] TC-06: Integrasi File I/O (.dat & .txt) berhasil.");
        } catch (Throwable e) {
            System.out.println("[FAIL] TC-06: " + e.getMessage());
        } finally {
            // Selalu bersihkan berkas uji sementara agar tidak mengotori folder proyek
            new File(fileDbUji).delete();
            new File(fileLogUji).delete();
        }
    }
}
