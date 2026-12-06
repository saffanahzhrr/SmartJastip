package com.mycompany.smartjastip.model;

/**
 * Subclass dari {@link BarangJastip} yang merepresentasikan Official Lightstick K-Pop.
 * Menerapkan dua interface sekaligus: {@link DapatDiinspeksi} (pengecekan LED/tombol)
 * dan {@link DapatDiasuransikan} (garansi penggantian unit elektronik saat unboxing).
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Lightstick extends BarangJastip implements DapatDiinspeksi, DapatDiasuransikan {
    private static final long serialVersionUID = 1L;

    // Atribut khusus Lightstick (versi generasi dan dukungan sinkronisasi Bluetooth konser)
    private String versiGenerasi;
    private boolean adaFiturBluetooth;

    /**
     * Membuat instance {@code Lightstick} baru dengan validasi versi generasi.
     *
     * @param kodeBarang        kode unik barang
     * @param namaBarang        nama lightstick
     * @param namaGrup          nama grup K-Pop
     * @param hargaRupiah       harga dasar dalam Rupiah
     * @param beratGram         berat barang dalam gram
     * @param versiGenerasi     versi generasi lightstick (tidak boleh kosong)
     * @param adaFiturBluetooth {@code true} apabila mendukung Bluetooth Sync
     * @throws IllegalArgumentException jika parameter dasar tidak valid atau {@code versiGenerasi} kosong
     */
    public Lightstick(String kodeBarang, String namaBarang, String namaGrup,
            double hargaRupiah, int beratGram,
            String versiGenerasi, boolean adaFiturBluetooth) {
        super(kodeBarang, namaBarang, namaGrup, hargaRupiah, beratGram);
        setVersiGenerasi(versiGenerasi);
        this.adaFiturBluetooth = adaFiturBluetooth;
    }

    /** @return versi generasi lightstick */
    public String getVersiGenerasi() {
        return this.versiGenerasi;
    }

    /**
     * Memvalidasi dan mengatur versi generasi lightstick.
     *
     * @param versiGenerasi versi generasi lightstick (tidak boleh kosong)
     * @throws IllegalArgumentException jika {@code versiGenerasi} null atau kosong
     */
    public void setVersiGenerasi(String versiGenerasi) {
        if (versiGenerasi == null || versiGenerasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Versi generasi lightstick tidak boleh kosong.");
        }
        this.versiGenerasi = versiGenerasi.trim();
    }

    /** @return {@code true} jika mendukung Bluetooth Sync konser */
    public boolean isAdaFiturBluetooth() {
        return this.adaFiturBluetooth;
    }

    /** @param adaFiturBluetooth status fitur Bluetooth Sync */
    public void setAdaFiturBluetooth(boolean adaFiturBluetooth) {
        this.adaFiturBluetooth = adaFiturBluetooth;
    }

    /** {@inheritDoc} */
    @Override
    public String getInfoTeks() {
        String statusBt = this.adaFiturBluetooth ? "Bluetooth Sync" : "Manual";
        return String.format("[Lightstick] %s - %s | Grup: %s | Rp%,.0f | %d g | Gen: %s (%s)",
                getKodeBarang(), getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(),
                this.versiGenerasi, statusBt);
    }

    /** {@inheritDoc} */
    @Override
    public void tampilkanInfo() {
        String statusBt = this.adaFiturBluetooth ? "Support Bluetooth (Konser Sync)" : "Manual Mode Saja";
        System.out.printf("LIGHTSTICK: %-10s | Grup: %-10s | Rp%,10.0f | Berat: %4d g | Gen: %-14s | Mode: %s%n",
                getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(), this.versiGenerasi, statusBt);
    }

    /** {@inheritDoc} */
    @Override
    public void rincianPengiriman() {
        System.out.println("    Standar Kirim Lightstick: Baterai dilepas sesuai regulasi kargo udara bandara Incheon. Hardbox + stiker Fragile.");
    }

    /** {@inheritDoc} */
    @Override
    public void hitungPajakBeaCukai() {
        System.out.println("    [BEA CUKAI] Kategori Barang Elektronik: Bea masuk 10% + PPN 11%.");
    }

    /** {@inheritDoc} */
    @Override
    public void inspeksiKondisi() {
        System.out.println("    [INSPEKSI] Pengetesan tombol saklar LED dan fungsi pairing Bluetooth konser.");
    }

    /** {@inheritDoc} */
    @Override
    public void klaimGaransi() {
        System.out.println("    [ASURANSI] Garansi proteksi unit elektronik: Penggantian unit jika lampu mati saat unboxing.");
    }
}
