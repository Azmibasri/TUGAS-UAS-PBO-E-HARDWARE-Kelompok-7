/**
 * Metode pembayaran melalui bank.
 */
public class Bank extends Pembayaran {
    /**
     * Membuat pembayaran bank dengan ID tertentu.
     *
     * @param id ID pembayaran
     */
    public Bank(String id) {
        super(id);
    }

    /**
     * Menghasilkan rincian pembayaran bank.
     *
     * @param total total yang harus dibayar
     * @return teks rincian pembayaran
     */
    @Override
    public String getDetailPembayaran(double total) {
        return "QRIS E-HARDWARE [ID: " + id + "] - Total: Rp" + total + " (Scan QR)";
    }
}