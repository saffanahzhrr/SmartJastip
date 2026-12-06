package com.mycompany.smartjastip.model;

/**
 * Subclass alias dari {@link TokoJastip} untuk menjaga kompatibilitas penamaan model jastip.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Jastipan extends TokoJastip {

    /**
     * Membuat instance {@code Jastipan} baru.
     *
     * @param namaJastipan nama identitas toko jastip
     */
    public Jastipan(String namaJastipan) {
        super(namaJastipan);
    }
}
