package com.mycompany.smartjastip;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SmartJastip {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            TokoJastip jastipan = new TokoJastip("Smart Jastip K-Pop (Seoul to Indo)");
            jastipan.bukaJastipan();

            // DEMO DESERIALIZATION: Memuat data secara otomatis dari file .dat di awal program berjalan
            jastipan.muatDataDariFile();

            // Inisialisasi data awal jika belum ada data tersimpan (pertama kali dijalankan)
            if (jastipan.getJumlahKoleksi() == 0) {
                jastipan.tambahKoleksi(new Album("ALB-01", "New Wave", "TREASURE", 285000, 650, "Ice Ver.", true));
                jastipan.tambahKoleksi(new Album("ALB-02", "Choom", "BABYMONSTER", 240000, 420, "Metallic Ver.", true));
                jastipan.tambahKoleksi(new Lightstick("LS-01", "Teulight", "TREASURE", 850000, 480, "Ver 2", true));
                jastipan.tambahKoleksi(new Lightstick("LS-02", "Bbyongbong", "BLACKPINK", 990000, 390, "Special Edition", true));
                jastipan.tambahKoleksi(new Photocard("PC-01", "Choom", "BABYMONSTER", 175000, 25, "Ahyeon", "Plushie Keyring Ver."));
            }

            if (jastipan.getDataMember().isEmpty()) {
                jastipan.tambahMember(new Member("CUST-001", "Saffanah Azzahra"));
                jastipan.tambahMember(new Member("CUST-002", "Jung Ahyeon"));
                jastipan.tambahMember(new Member("CUST-003", "Enami Asa"));
            }

            boolean isRunning = true;

            while (isRunning) {
                System.out.println("\nMenu Utama:");
                System.out.println("1. Tambah Koleksi");
                System.out.println("2. Lihat Daftar Koleksi");
                System.out.println("3. Cari Koleksi");
                System.out.println("4. Manajemen Member");
                System.out.println("5. Peminjaman (Demo Association)");
                System.out.println("6. Baca File Log Transaksi (Demo File I/O Teks)");
                System.out.println("7. Simpan & Keluar");
                System.out.print("Pilih Menu: 1-7: ");

                int pilihan;
                try {
                    pilihan = scanner.nextInt();
                    scanner.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Error: Input harus berupa angka. Silakan coba lagi.");
                    scanner.nextLine();
                    continue;
                }

                switch (pilihan) {
                    case 1 -> {
                        System.out.println("\n--- Pilih Kategori Barang ---");
                        System.out.println("1. Album");
                        System.out.println("2. Official Lightstick");
                        System.out.println("3. Photocard");
                        System.out.print("Pilih Kategori (1/2/3): ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Masukkan Kode Barang: ");
                        String kode = scanner.nextLine();
                        System.out.print("Masukkan Judul / Nama Barang: ");
                        String judul = scanner.nextLine();
                        System.out.print("Masukkan Nama Grup: ");
                        String pengarang = scanner.nextLine();
                        System.out.print("Masukkan Harga (Rp): ");
                        double harga = scanner.nextDouble();
                        System.out.print("Masukkan Estimasi Berat (Gram): ");
                        int berat = scanner.nextInt();
                        scanner.nextLine();

                        if (jenis == 1) {
                            System.out.print("Masukkan Versi Album: ");
                            String versi = scanner.nextLine();
                            System.out.print("Dengan benefit Pre-Order / POB? (y/n): ");
                            boolean adaPob = scanner.nextLine().equalsIgnoreCase("y");
                            jastipan.tambahKoleksi(new Album(kode, judul, pengarang, harga, berat, versi, adaPob));
                        } else if (jenis == 2) {
                            System.out.print("Masukkan Versi Lightstick: ");
                            String versiGen = scanner.nextLine();
                            System.out.print("Fitur Bluetooth Sync Konser? (y/n): ");
                            boolean adaBt = scanner.nextLine().equalsIgnoreCase("y");
                            jastipan.tambahKoleksi(new Lightstick(kode, judul, pengarang, harga, berat, versiGen, adaBt));
                        } else if (jenis == 3) {
                            System.out.print("Masukkan Nama Member: ");
                            String member = scanner.nextLine();
                            System.out.print("Masukkan Jenis Event: ");
                            String event = scanner.nextLine();
                            jastipan.tambahKoleksi(new Photocard(kode, judul, pengarang, harga, berat, member, event));
                        } else {
                            System.out.println("Pilihan kategori tidak valid.");
                        }
                    }

                    case 2 -> {
                        System.out.println("\n--- Daftar Koleksi di Jastipan ---");
                        jastipan.lihatSemuaKoleksi();
                    }

                    case 3 -> {
                        System.out.println("\n-- Fitur Cari Koleksi --");
                        System.out.print("Masukkan Judul: ");
                        String kataKunci = scanner.nextLine();

                        try {
                            jastipan.cariKoleksi(kataKunci);
                        } catch (KoleksiTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        }
                    }

                    case 4 -> {
                        System.out.println("\n-- Kelola Member --");
                        System.out.println("1. Tambah Member");
                        System.out.println("2. Cari Member");
                        System.out.println("3. Lihat Semua");
                        System.out.print("Pilih: ");
                        int menuA = scanner.nextInt();
                        scanner.nextLine();

                        if (menuA == 1) {
                            System.out.print("Masukkan ID: ");
                            String id = scanner.nextLine();
                            System.out.print("Masukkan Nama: ");
                            String nama = scanner.nextLine();
                            jastipan.tambahMember(new Member(id, nama));
                        } else if (menuA == 2) {
                            System.out.print("ID yg dicari: ");
                            jastipan.cariMember(scanner.nextLine());
                        } else if (menuA == 3) {
                            jastipan.lihatSemuaMember();
                        } else {
                            System.out.println("Pilihan tidak valid.");
                        }
                    }

                    case 5 -> {
                        System.out.println("\n-- Sistem Peminjaman (Asosiasi) --");
                        System.out.print("Masukkan ID Peminjam: ");
                        String inputId = scanner.nextLine();

                        Pelanggan peminjam = jastipan.getMember(inputId);

                        if (peminjam == null) {
                            System.out.println("Gagal: Member belum terdaftar!");
                        } else if (jastipan.getJumlahKoleksi() == 0) {
                            System.out.println("Gagal: Belum ada koleksi yang bisa dipinjam.");
                        } else {
                            jastipan.lihatSemuaKoleksi();
                            System.out.print("Pilih Nomor Koleksi yg ingin dipinjam: ");
                            int noKoleksi = scanner.nextInt() - 1;
                            scanner.nextLine();

                            if (noKoleksi >= 0 && noKoleksi < jastipan.getJumlahKoleksi()) {
                                BarangJastip itemPinjam = jastipan.getKoleksiInt(noKoleksi);

                                TransaksiPeminjaman.prosesPinjam(peminjam, itemPinjam);
                            } else {
                                System.out.println("Nomor koleksi tidak valid!");
                            }
                        }
                    }

                    case 6 -> {
                        // DEMO MEMBACA FILE TEKS
                        jastipan.bacaLogTransaksi();
                    }

                    case 7 -> {
                        System.out.println("Menyimpan sesi ke database internal...");
                        // DEMO SERIALIZATION: Membekukan seluruh data memori ke file sebelum keluar
                        jastipan.simpanDataKeFile();
                        System.out.println("Terima kasih telah menggunakan Smart Jastip!");
                        isRunning = false;
                    }

                    default -> System.out.println("Pilihan tidak valid.");
                }
            }
        }
    }
}
