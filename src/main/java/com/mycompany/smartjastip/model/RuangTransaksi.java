package com.mycompany.smartjastip.model;

import java.io.Serializable;

/**
 * Subclass dari {@link GudangPenyimpanan} yang merepresentasikan ruang transaksi operasional jastip.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class RuangTransaksi extends GudangPenyimpanan implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Membuat instance {@code RuangTransaksi} baru.
     *
     * @param namaRuangan     nama ruang transaksi
     * @param kapasitasGudang kapasitas slot transaksi
     */
    public RuangTransaksi(String namaRuangan, int kapasitasGudang) {
        super(namaRuangan, kapasitasGudang);
    }
}
