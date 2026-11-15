package com.mycompany.smartjastip;

import java.io.Serializable;

// WAJIB implements Serializable agar objek ini bisa disimpan ke Harddisk
public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L; // Pengaman identitas versi objek

    private String id;
    private String nama;

    public Pelanggan(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Alias getter untuk kompatibilitas
    public String getIdPelanggan() {
        return this.id;
    }

    public String getNpm() {
        return this.id;
    }

    public void setNpm(String npm) {
        this.id = npm;
    }
}
