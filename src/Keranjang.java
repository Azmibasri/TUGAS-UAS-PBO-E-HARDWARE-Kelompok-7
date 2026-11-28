import java.util.ArrayList;

/**
 * Mengelola daftar barang sementara yang dipilih pelanggan sebelum checkout.
 */
public class Keranjang {
    public ArrayList<Barang> barang;

    public Keranjang() {
        this.barang = new ArrayList<>();
    }

    public void tambahBarang(Barang b) {
        barang.add(b);
    }

    public void hapusBarang(int index) throws IndexOutOfBoundsException {
        barang.remove(index);
    }

    public void kosongkan() {
        barang.clear();
    }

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