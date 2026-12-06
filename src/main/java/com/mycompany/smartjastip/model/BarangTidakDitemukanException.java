package com.mycompany.smartjastip.model;

/**
 * Custom Exception bisnis yang dilempar apabila pencarian tepat (exact match)
 * pada {@link TokoJastip} tidak menemukan barang yang sesuai dengan kode maupun nama.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class BarangTidakDitemukanException extends Exception {

    /**
     * Membuat instance {@code BarangTidakDitemukanException} dengan pesan penjelasan.
     *
     * @param pesan pesan detail alasan barang tidak ditemukan di katalog
     */
    public BarangTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
