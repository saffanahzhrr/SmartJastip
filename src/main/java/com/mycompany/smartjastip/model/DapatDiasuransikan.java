package com.mycompany.smartjastip.model;

/**
 * Interface kontrak untuk barang jastip elektronik (seperti {@link Lightstick})
 * yang memenuhi syarat perlindungan asuransi dan klaim garansi kerusakan.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public interface DapatDiasuransikan {

    /**
     * Menjalankan atau mencatat prosedur klaim garansi asuransi unit elektronik.
     */
    void klaimGaransi();
}
