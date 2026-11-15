package com.mycompany.smartjastip;

import java.io.Serializable;

/**
 * Class Anggota sebagai representasi entitas anggota / peminjam
 * (kompatibel penuh dengan materi dan modul praktikum Pertemuan 11).
 */
public class Anggota extends Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    public Anggota(String npm, String nama) {
        super(npm, nama);
    }
}
