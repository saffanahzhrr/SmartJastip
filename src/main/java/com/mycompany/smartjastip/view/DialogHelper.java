package com.mycompany.smartjastip.view;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;

/**
 * Utilitas pembantu pada lapisan View untuk menampilkan berbagai dialog standar JavaFX
 * ({@link Alert}, {@link TextInputDialog}, dan {@link ChoiceDialog}) agar kode di Controller tetap ringkas (DRY).
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class DialogHelper {

    /**
     * Menampilkan dialog Alert umum dengan judul, header kustom, dan isi pesan.
     *
     * @param tipe   jenis alert ({@code INFORMATION}, {@code WARNING}, {@code ERROR}, dll.)
     * @param judul  judul jendela dialog
     * @param header teks header dialog (boleh {@code null})
     * @param pesan  isi pesan utama dialog
     */
    public static void tampilkanAlert(AlertType tipe, String judul, String header, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(header);
        alert.setContentText(pesan);
        // showAndWait() menahan interaksi jendela utama sampai pengguna menutup dialog
        alert.showAndWait();
    }

    /**
     * Overloading ringkas untuk menampilkan dialog Alert tanpa teks header.
     *
     * @param tipe  jenis alert
     * @param judul judul jendela dialog
     * @param pesan isi pesan utama dialog
     */
    public static void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        tampilkanAlert(tipe, judul, null, pesan);
    }

    /**
     * Menampilkan dialog konfirmasi (OK / Cancel) dan mengembalikan keputusan pengguna dalam boolean.
     *
     * @param judul  judul jendela dialog
     * @param header teks header konfirmasi
     * @param pesan  pertanyaan konfirmasi
     * @return {@code true} jika pengguna menekan tombol OK, selain itu {@code false}
     */
    public static boolean tampilkanKonfirmasi(String judul, String header, String pesan) {
        Alert konfirmasi = new Alert(AlertType.CONFIRMATION);
        konfirmasi.setTitle(judul);
        konfirmasi.setHeaderText(header);
        konfirmasi.setContentText(pesan);

        Optional<ButtonType> hasil = konfirmasi.showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    /**
     * Menampilkan dialog input teks tunggal dan mengembalikan hasilnya dalam {@link Optional}.
     *
     * @param judul        judul jendela dialog
     * @param header       teks header dialog
     * @param prompt       label keterangan di sebelah kolom input
     * @param nilaiDefault nilai awal pada kolom input
     * @return {@link Optional} berisi teks yang diketik pengguna jika menekan OK
     */
    public static Optional<String> tampilkanInputTeks(String judul, String header, String prompt, String nilaiDefault) {
        TextInputDialog dialog = new TextInputDialog(nilaiDefault);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(prompt);
        return dialog.showAndWait();
    }

    /**
     * Menampilkan dialog pilihan dropdown generik dan mengembalikan opsi yang dipilih.
     *
     * @param <T>          tipe elemen opsi
     * @param judul        judul jendela dialog
     * @param header       teks header dialog
     * @param prompt       keterangan pilihan
     * @param nilaiDefault opsi default yang terpilih
     * @param opsi         daftar pilihan yang tersedia
     * @return {@link Optional} berisi pilihan pengguna jika menekan OK
     */
    public static <T> Optional<T> tampilkanPilihan(String judul, String header, String prompt, T nilaiDefault, List<T> opsi) {
        ChoiceDialog<T> dialog = new ChoiceDialog<>(nilaiDefault, opsi);
        dialog.setTitle(judul);
        dialog.setHeaderText(header);
        dialog.setContentText(prompt);
        return dialog.showAndWait();
    }
}
