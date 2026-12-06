package com.mycompany.smartjastip.model;

import java.io.Serializable;

/**
 * Subclass dari {@link Pelanggan} yang merepresentasikan member terdaftar pada Smart Jastip K-Pop.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Member extends Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Membuat instance {@code Member} baru tanpa email.
     *
     * @param id   ID member berformat {@code CUST-XXX}
     * @param nama nama lengkap member
     * @throws IllegalArgumentException jika ID atau nama tidak valid
     */
    public Member(String id, String nama) {
        super(id, nama);
    }

    /**
     * Membuat instance {@code Member} lengkap dengan validasi email aktif.
     *
     * @param id    ID member berformat {@code CUST-XXX}
     * @param nama  nama lengkap member
     * @param email alamat email aktif member
     * @throws IllegalArgumentException jika ID, nama, atau format email tidak valid
     */
    public Member(String id, String nama, String email) {
        super(id, nama, email);
    }
}
