import java.util.ArrayList;

/**
 * Merepresentasikan data transaksi pembelian pelanggan pada E-HARDWARE.
 */
public class Transaksi {
    public Customer akun;
    public ArrayList<Barang> barang;
    public Pembayaran pembayaran;
    public String status; // "Menunggu Konfirmasi" atau "Diterima"

    public Transaksi(Customer akun, ArrayList<Barang> barang, Pembayaran pembayaran) {
        this.akun = akun;
        this.barang = new ArrayList<>(barang);
        this.pembayaran = pembayaran;
        this.status = "Menunggu Konfirmasi";
    }

    /**
     * Menghitung total harga seluruh barang dalam transaksi.
     */
    public double getTotalHarga() {
        double total = 0;
        for (Barang b : barang) {
            total += b.getHarga();
        }
        return total;
    }


    public ArrayList<Barang> getBarang() {
    return barang;
}
}