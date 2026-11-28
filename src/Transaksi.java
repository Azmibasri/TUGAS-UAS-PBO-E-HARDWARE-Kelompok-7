import java.util.ArrayList;

/**
 * Merepresentasikan data transaksi pembelian pelanggan pada E-HARDWARE.
 */
public class Transaksi {
    /** Akun pelanggan yang melakukan transaksi. */
    public Customer akun;
    /** Barang yang dibeli dalam transaksi. */
    public ArrayList<Barang> barang;
    /** Metode pembayaran yang dipilih. */
    public Pembayaran pembayaran;
    /** Status pemrosesan transaksi. */
    public String status; // "Menunggu Konfirmasi" atau "Diterima"

    /**
     * Membuat transaksi dan menyalin daftar barang yang dibeli.
     *
     * @param akun pelanggan pemilik transaksi
     * @param barang daftar barang yang dibeli
     * @param pembayaran metode pembayaran yang dipilih
     */
    public Transaksi(Customer akun, ArrayList<Barang> barang, Pembayaran pembayaran) {
        this.akun = akun;
        this.barang = new ArrayList<>(barang);
        this.pembayaran = pembayaran;
        this.status = "Menunggu Konfirmasi";
    }

    /**
     * Menghitung total harga seluruh barang dalam transaksi.
     *
     * @return total harga transaksi
     */
    public double getTotalHarga() {
        double total = 0;
        for (Barang b : barang) {
            total += b.getHarga();
        }
        return total;
    }


    /**
     * Mengambil daftar barang dalam transaksi.
     *
     * @return daftar barang yang dibeli
     */
    public ArrayList<Barang> getBarang() {
    return barang;
}
}