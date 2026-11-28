public class QRIS extends Pembayaran {
    public QRIS(String id) {
        super(id);
    }

    @Override
    public String getDetailPembayaran(double total) {
        return "QRIS E-HARDWARE [ID: " + id + "] - Total: Rp" + total + " (Scan QR)";
    }
}