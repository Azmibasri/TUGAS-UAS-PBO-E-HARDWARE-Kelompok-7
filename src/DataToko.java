import java.util.ArrayList;

/**
 * Menyimpan state bersama (katalog barang dan daftar transaksi) selama aplikasi berjalan.
 */
public class DataToko {
    /** Katalog barang yang digunakan bersama oleh seluruh jendela aplikasi. */
    public static final ListBarang listBarang = new ListBarang();
    /** Daftar transaksi aktif yang digunakan bersama oleh pengguna. */
    public static final ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
}