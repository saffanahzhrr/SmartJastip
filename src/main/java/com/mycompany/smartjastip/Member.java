package com.mycompany.smartjastip;

import java.io.Serializable;

public class Member extends Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    public Member(String id, String nama) {
        super(id, nama);
    }

    public Member(String id, String nama, String email) {
        super(id, nama, email);
    }
}
