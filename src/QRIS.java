/**
 * Metode pembayaran menggunakan QRIS.
 */
public class QRIS extends Pembayaran {
    /**
     * Membuat pembayaran QRIS dengan ID tertentu.
     *
     * @param id ID pembayaran
     */
    public QRIS(String id) {
        super(id);
    }

    /**
     * Menghasilkan rincian pembayaran QRIS.
     *
     * @param total total yang harus dibayar
     * @return teks rincian pembayaran
     */
    @Override
    public String getDetailPembayaran(double total) {
        return "QRIS E-HARDWARE [ID: " + id + "] - Total: Rp" + total + " (Scan QR)";
    }
}