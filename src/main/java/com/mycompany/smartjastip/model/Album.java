package com.mycompany.smartjastip.model;

/**
 * Subclass dari {@link BarangJastip} yang merepresentasikan barang jastip kategori Album K-Pop.
 * Mengimplementasikan {@link DapatDiinspeksi} untuk pengecekan segel dan kelengkapan isi album.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Album extends BarangJastip implements DapatDiinspeksi {
    private static final long serialVersionUID = 1L;

    // Atribut khusus yang hanya dimiliki oleh Album
    private String versiAlbum;
    private boolean dapatBenefitPo;

    /**
     * Membuat instance {@code Album} baru beserta validasi versi album.
     *
     * @param kodeBarang     kode unik barang
     * @param namaBarang     judul album
     * @param namaGrup       nama grup K-Pop
     * @param hargaRupiah    harga dasar dalam Rupiah
     * @param beratGram      berat barang dalam gram
     * @param versiAlbum     nama versi album (tidak boleh kosong)
     * @param dapatBenefitPo {@code true} apabila mendapat benefit Pre-Order (POB)
     * @throws IllegalArgumentException jika parameter dasar tidak valid atau {@code versiAlbum} kosong
     */
    public Album(String kodeBarang, String namaBarang, String namaGrup,
            double hargaRupiah, int beratGram, String versiAlbum, boolean dapatBenefitPo) {
        // Panggil konstruktor Superclass (BarangJastip) untuk validasi kode, nama, grup, harga, dan berat
        super(kodeBarang, namaBarang, namaGrup, hargaRupiah, beratGram);
        setVersiAlbum(versiAlbum);
        this.dapatBenefitPo = dapatBenefitPo;
    }

    /** @return nama versi album */
    public String getVersiAlbum() {
        return this.versiAlbum;
    }

    /**
     * Memvalidasi dan mengatur versi album.
     *
     * @param versiAlbum nama versi album (tidak boleh null atau kosong)
     * @throws IllegalArgumentException jika {@code versiAlbum} kosong
     */
    public void setVersiAlbum(String versiAlbum) {
        if (versiAlbum == null || versiAlbum.trim().isEmpty()) {
            throw new IllegalArgumentException("Versi album tidak boleh kosong.");
        }
        this.versiAlbum = versiAlbum.trim();
    }

    /** @return {@code true} jika termasuk benefit Pre-Order */
    public boolean isDapatBenefitPo() {
        return this.dapatBenefitPo;
    }

    /** @param dapatBenefitPo status benefit Pre-Order */
    public void setDapatBenefitPo(boolean dapatBenefitPo) {
        this.dapatBenefitPo = dapatBenefitPo;
    }

    /** {@inheritDoc} */
    @Override
    public String getInfoTeks() {
        String statusPob = this.dapatBenefitPo ? "Inc. POB" : "No POB";
        return String.format("[Album]      %s - %s | Grup: %s | Rp%,.0f | %d g | Versi: %s (%s)",
                getKodeBarang(), getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(),
                this.versiAlbum, statusPob);
    }

    /** {@inheritDoc} */
    @Override
    public void tampilkanInfo() {
        String statusPob = this.dapatBenefitPo ? "Ya (Inc. POB Web)" : "Tidak (No POB)";
        System.out.printf("ALBUM: %-10s | Grup: %-10s | Rp%,10.0f | Berat: %4d g | Versi: %-12s | POB: %s%n",
                getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(), this.versiAlbum, statusPob);
    }

    /** {@inheritDoc} */
    @Override
    public void rincianPengiriman() {
        System.out.println("    Standar Kirim Album: Wajib kardus tebal dan triple bubble wrap agar outbox tidak damage.");
    }

    /** {@inheritDoc} */
    @Override
    public void hitungPajakBeaCukai() {
        System.out.println("    [BEA CUKAI] Kategori Buku/CD Musik: Bebas bea masuk, dikenakan PPN 11%.");
    }

    /** {@inheritDoc} */
    @Override
    public void inspeksiKondisi() {
        System.out.println("    [INSPEKSI] Cek segel plastik unsealed/sealed dan kelengkapan photocard di dalam album.");
    }
}
