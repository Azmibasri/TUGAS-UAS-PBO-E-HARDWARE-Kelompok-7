/**
 * Abstract class metode pembayaran E-HARDWARE.
 */
public abstract class Pembayaran {
    protected String id;

    /**
     * Membuat metode pembayaran dengan ID yang diberikan.
     *
     * @param id ID pembayaran
     */
    public Pembayaran(String id) {
        this.id = id;
    }

    /**
     * Mengambil ID pembayaran.
     *
     * @return ID pembayaran
     */
    public String getId() { return id; }

    /**
     * Menghasilkan rincian pembayaran untuk total yang diberikan.
     *
     * @param total total pembayaran
     * @return teks rincian pembayaran
     */
    public abstract String getDetailPembayaran(double total);
}