import java.util.ArrayList;

/**
 * Menyimpan state bersama (katalog barang & daftar transaksi) selama aplikasi berjalan.
 */
public class DataToko {
    public static final ListBarang listBarang = new ListBarang();
    public static final ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
}