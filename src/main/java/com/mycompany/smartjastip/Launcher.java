package com.mycompany.smartjastip;

/**
 * Kelas peluncur (wrapper main class) untuk memulai aplikasi JavaFX {@link SmartJastip}.
 * Pemisahan Launcher membantu Maven dan IDE menjalankan aplikasi JavaFX dengan lancar.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Launcher {

    /**
     * Meneruskan eksekusi program utama ke {@link SmartJastip#main(String[])}.
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        // Memanggil method main pada kelas turunan javafx.application.Application
        SmartJastip.main(args);
    }
}
