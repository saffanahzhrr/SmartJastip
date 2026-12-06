package com.mycompany.smartjastip;

import java.io.Serializable;

public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String email;

    public Pelanggan(String id, String nama) {
        this(id, nama, "-");
    }

    public Pelanggan(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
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

    public String getEmail() {
        return (this.email == null || this.email.isBlank()) ? "-" : this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdPelanggan() {
        return this.id;
    }
}