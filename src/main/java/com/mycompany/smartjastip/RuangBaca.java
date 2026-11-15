package com.mycompany.smartjastip;

import java.io.Serializable;

/**
 * Class RuangBaca sebagai alias dari GudangPenyimpanan
 * (kompatibel penuh dengan materi dan modul praktikum Pertemuan 11).
 */
public class RuangBaca extends GudangPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;

    public RuangBaca(String namaRuangan, int kapasitasKursi) {
        super(namaRuangan, kapasitasKursi);
    }
}
