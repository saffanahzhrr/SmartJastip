package com.mycompany.smartjastip.model;

/**
 * Subclass dari {@link BarangJastip} yang merepresentasikan Photocard koleksi K-Pop.
 * Mengimplementasikan {@link DapatDiinspeksi} untuk memastikan kartu bebas goresan/tekukan.
 *
 * @author Saffanah Azzahra
 * @version 2.0
 */
public class Photocard extends BarangJastip implements DapatDiinspeksi {
    private static final long serialVersionUID = 1L;

    // Atribut khusus Photocard: nama member idola dan asal event rilis
    private String namaMember;
    private String jenisEvent;

    /**
     * Membuat instance {@code Photocard} baru beserta validasi nama member dan jenis event.
     *
     * @param kodeBarang  kode unik barang
     * @param namaBarang  nama seri/era photocard
     * @param namaGrup    nama grup K-Pop
     * @param hargaRupiah harga dasar dalam Rupiah
     * @param beratGram   berat barang dalam gram
     * @param namaMember  nama member pada photocard (tidak boleh kosong)
     * @param jenisEvent  jenis event/benefit asal photocard (tidak boleh kosong)
     * @throws IllegalArgumentException jika parameter dasar tidak valid, {@code namaMember} kosong, atau {@code jenisEvent} kosong
     */
    public Photocard(String kodeBarang, String namaBarang, String namaGrup,
            double hargaRupiah, int beratGram,
            String namaMember, String jenisEvent) {
        super(kodeBarang, namaBarang, namaGrup, hargaRupiah, beratGram);
        setNamaMember(namaMember);
        setJenisEvent(jenisEvent);
    }

    /** @return nama member pada photocard */
    public String getNamaMember() {
        return this.namaMember;
    }

    /**
     * Memvalidasi dan mengatur nama member photocard.
     *
     * @param namaMember nama member (tidak boleh kosong)
     * @throws IllegalArgumentException jika {@code namaMember} null atau kosong
     */
    public void setNamaMember(String namaMember) {
        if (namaMember == null || namaMember.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama member photocard tidak boleh kosong.");
        }
        this.namaMember = namaMember.trim();
    }

    /** @return jenis event atau sumber photocard */
    public String getJenisEvent() {
        return this.jenisEvent;
    }

    /**
     * Memvalidasi dan mengatur jenis event photocard.
     *
     * @param jenisEvent jenis event photocard (tidak boleh kosong)
     * @throws IllegalArgumentException jika {@code jenisEvent} null atau kosong
     */
    public void setJenisEvent(String jenisEvent) {
        if (jenisEvent == null || jenisEvent.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis event photocard tidak boleh kosong.");
        }
        this.jenisEvent = jenisEvent.trim();
    }

    /** {@inheritDoc} */
    @Override
    public String getInfoTeks() {
        return String.format("[Photocard]  %s - %s | Grup: %s | Rp%,.0f | %d g | Member: %s (%s)",
                getKodeBarang(), getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(),
                this.namaMember, this.jenisEvent);
    }

    /** {@inheritDoc} */
    @Override
    public void tampilkanInfo() {
        System.out.printf("PHOTOCARD: %-10s | Grup: %-10s | Rp%,10.0f | Berat: %4d g | Member: %-11s | Event: %s%n",
                getNamaBarang(), getNamaGrup(), getHargaRupiah(), getBeratGram(), this.namaMember, this.jenisEvent);
    }

    /** {@inheritDoc} */
    @Override
    public void rincianPengiriman() {
        System.out.println("    Standar Kirim PC: Inner sleeve + hard toploader + yellow board sandwich + bubble mailer (anti tekuk).");
    }

    /** {@inheritDoc} */
    @Override
    public void hitungPajakBeaCukai() {
        System.out.println("    [BEA CUKAI] Kategori Kertas Koleksi: Bea masuk 5% + PPN 11%.");
    }

    /** {@inheritDoc} */
    @Override
    public void inspeksiKondisi() {
        System.out.println("    [INSPEKSI] Pengecekan kondisi fisik photocard (bebas scratch/damage/garis tekukan).");
    }
}
