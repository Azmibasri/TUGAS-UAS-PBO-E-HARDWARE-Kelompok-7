import java.util.ArrayList;

/**
 * Mengelola daftar barang sementara yang dipilih pelanggan sebelum checkout.
 */
public class Keranjang {
    /** Daftar barang yang dipilih pelanggan. */
    public ArrayList<Barang> barang;

    /**
     * Membuat keranjang kosong.
     */
    public Keranjang() {
        this.barang = new ArrayList<>();
    }

    /**
     * Menambahkan barang ke keranjang.
     *
     * @param b barang yang dipilih
     */
    public void tambahBarang(Barang b) {
        barang.add(b);
    }

    /**
     * Menghapus barang berdasarkan indeks.
     *
     * @param index indeks barang yang akan dihapus
     * @throws IndexOutOfBoundsException jika indeks berada di luar daftar
     */
    public void hapusBarang(int index) throws IndexOutOfBoundsException {
        barang.remove(index);
    }

    /**
     * Menghapus seluruh barang dari keranjang.
     */
    public void kosongkan() {
        barang.clear();
    }

    /**
     * Menghitung total harga barang dalam keranjang.
     *
     * @return total harga keranjang
     */
    public double getTotalHarga() {
        double total = 0;
        for (Barang b : barang) {
            total += b.getHarga();
        }
        return total;
    }
    /**
     * Mengambil daftar barang dalam keranjang.
     *
     * @return daftar barang
     */
    public ArrayList<Barang> getBarang() {
        return barang;
    }
}