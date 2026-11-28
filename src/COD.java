/**
 * Metode pembayaran tunai saat barang diterima (Cash on Delivery).
 */
public class COD extends Pembayaran {
    /**
     * Membuat pembayaran COD dengan ID tertentu.
     *
     * @param id ID pembayaran
     */
    public COD(String id) {
        super(id);
    }

    /**
     * Menghasilkan rincian pembayaran COD.
     *
     * @param total total yang harus dibayar
     * @return teks rincian pembayaran
     */
    @Override
    public String getDetailPembayaran(double total) {
        return "COD E-HARDWARE [ID: " + id + "] - Total: Rp" + total + " (Bayar di Tempat)";
    }
}