public class COD extends Pembayaran {
    public COD(String id) {
        super(id);
    }

    @Override
    public String getDetailPembayaran(double total) {
        return "COD E-HARDWARE [ID: " + id + "] - Total: Rp" + total + " (Bayar di Tempat)";
    }
}