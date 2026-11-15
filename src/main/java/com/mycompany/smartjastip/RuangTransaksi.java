package com.mycompany.smartjastip;

import java.io.Serializable;

public class RuangTransaksi extends GudangPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;

    public RuangTransaksi(String namaRuangan, int kapasitasGudang) {
        super(namaRuangan, kapasitasGudang);
    }
}
