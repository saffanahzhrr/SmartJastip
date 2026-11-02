package com.mycompany.smartjastip;

/**
 * Custom Exception alias KoleksiTidakDitemukanException sesuai modul praktikum.
 */
public class KoleksiTidakDitemukanException extends BarangTidakDitemukanException {
    public KoleksiTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
