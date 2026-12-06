package com.mycompany.smartjastip.model;

import java.io.Serializable;

/**
 * Entitas domain yang merepresentasikan pelanggan/member Smart Jastip K-Pop.
 * Menegakkan aturan validasi format ID ({@code CUST-XXX}), panjang minimal nama, serta format email.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    // Konstanta pola Regex & aturan panjang nama yang juga digunakan bersama di Controller
    public static final String POLA_ID_MEMBER = "^CUST-\\d{3,}$";
    public static final String POLA_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    public static final int PANJANG_MINIMAL_NAMA = 3;

    private String id;
    private String nama;
    private String email;

    /**
     * Konstruktor overloading untuk membuat pelanggan tanpa alamat email (diisi {@code "-"}).
     *
     * @param id   ID member berformat {@code CUST-XXX}
     * @param nama nama lengkap pelanggan
     * @throws IllegalArgumentException jika ID atau nama tidak valid
     */
    public Pelanggan(String id, String nama) {
        validasiIdDanNama(id, nama);
        this.id = id.trim().toUpperCase();
        this.nama = nama.trim();
        this.email = "-";
    }

    /**
     * Konstruktor lengkap dengan validasi format ID, panjang nama, dan format email aktif.
     *
     * @param id    ID member berformat {@code CUST-XXX} (minimal 3 digit angka)
     * @param nama  nama lengkap pelanggan (minimal {@value #PANJANG_MINIMAL_NAMA} karakter)
     * @param email alamat email aktif yang memenuhi pola {@link #POLA_EMAIL}
     * @throws IllegalArgumentException jika salah satu field melanggar aturan validasi domain
     */
    public Pelanggan(String id, String nama, String email) {
        validasiIdDanNama(id, nama);
        if (email == null || !email.trim().matches(POLA_EMAIL)) {
            throw new IllegalArgumentException("Format email tidak valid (contoh: nama@email.com).");
        }
        this.id = id.trim().toUpperCase();
        this.nama = nama.trim();
        this.email = email.trim();
    }

    // Helper privat agar validasi ID dan nama tidak diduplikasi antar konstruktor
    private void validasiIdDanNama(String id, String nama) {
        if (id == null || !id.trim().toUpperCase().matches(POLA_ID_MEMBER)) {
            throw new IllegalArgumentException("Format ID wajib CUST-XXX dengan minimal 3 digit angka (cth: CUST-004).");
        }
        if (nama == null || nama.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama lengkap minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
    }

    /** @return ID unik pelanggan */
    public String getId() {
        return this.id;
    }

    /**
     * Memvalidasi dan memperbarui ID member.
     *
     * @param id ID baru berformat {@code CUST-XXX}
     * @throws IllegalArgumentException jika format ID tidak sesuai pola
     */
    public void setId(String id) {
        if (id == null || !id.trim().toUpperCase().matches(POLA_ID_MEMBER)) {
            throw new IllegalArgumentException("Format ID wajib CUST-XXX dengan minimal 3 digit angka.");
        }
        this.id = id.trim().toUpperCase();
    }

    /** @return nama lengkap pelanggan */
    public String getNama() {
        return this.nama;
    }

    /**
     * Memvalidasi dan memperbarui nama lengkap pelanggan.
     *
     * @param nama nama lengkap baru
     * @throws IllegalArgumentException jika panjang nama kurang dari {@value #PANJANG_MINIMAL_NAMA} karakter
     */
    public void setNama(String nama) {
        if (nama == null || nama.trim().length() < PANJANG_MINIMAL_NAMA) {
            throw new IllegalArgumentException("Nama lengkap minimal " + PANJANG_MINIMAL_NAMA + " karakter.");
        }
        this.nama = nama.trim();
    }

    /** @return email pelanggan (atau {@code "-"} jika tidak tersedia) */
    public String getEmail() {
        return (this.email == null || this.email.isBlank()) ? "-" : this.email;
    }

    /**
     * Memvalidasi dan memperbarui alamat email pelanggan.
     *
     * @param email alamat email baru
     * @throws IllegalArgumentException jika format email tidak sesuai regex
     */
    public void setEmail(String email) {
        if (email == null || !email.trim().matches(POLA_EMAIL)) {
            throw new IllegalArgumentException("Format email tidak valid (contoh: nama@email.com).");
        }
        this.email = email.trim();
    }

    /** @return alias ID pelanggan */
    public String getIdPelanggan() {
        return this.id;
    }
}
