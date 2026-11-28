import java.util.ArrayList;

/**
 * Controller/Driver untuk mengelola operasional Admin pada E-HARDWARE.
 */
public class AdminDriver extends Driver {
    /** Akun administrator yang menjalankan operasi. */
    public Admin akun;
    /** Katalog barang yang dikelola administrator. */
    public ListBarang listBarang;
    /** Transaksi yang menunggu atau telah menerima konfirmasi. */
    public ArrayList<Transaksi> listTransaksi;

    /**
     * Membuat driver administrator untuk mengelola barang dan transaksi.
     *
     * @param akun akun administrator
     * @param listBarang katalog barang toko
     */
    public AdminDriver(Admin akun, ListBarang listBarang) {
        this.akun = akun;
        this.listBarang = listBarang;
        this.listTransaksi = new ArrayList<>();
    }

    // --- FITUR KELOLA BARANG ELEKTRONIK ---
    /**
     * Menambahkan barang ke katalog.
     *
     * @param b barang yang akan ditambahkan
     */
    public void tambahBarang(Barang b) {
        listBarang.tambahBarang(b);
    }

    /**
     * Mengganti barang pada posisi yang ditentukan.
     *
     * @param index indeks barang dalam katalog
     * @param barangBaru data barang pengganti
     */
    public void editBarang(int index, Barang barangBaru) {
        listBarang.editBarang(index, barangBaru);
    }

    /**
     * Menghapus barang dari katalog.
     *
     * @param index indeks barang yang akan dihapus
     */
    public void hapusBarang(int index) {
        listBarang.hapusBarang(index);
    }

    // --- FITUR KONFIRMASI TRANSAKSI PELANGGAN ---
    /**
     * Menerima transaksi, memperbarui stok, dan membuat invoice.
     *
     * @param indexTransaksi indeks transaksi dalam daftar
     * @return invoice untuk transaksi yang diterima
     */
    public Invoice terimaTransaksi(int indexTransaksi) {
        Transaksi t = listTransaksi.get(indexTransaksi);
        t.status = "Diterima";

        // Kurangi stok barang yang dibeli
        for (Barang dibeli : t.barang) {
            for (Barang stokToko : listBarang.getBarang()) {
                if (stokToko.getIdBarang().equals(dibeli.getIdBarang())) {
                    stokToko.setStok(Math.max(0, stokToko.getStok() - 1));
                }
            }
        }
        listBarang.simpanKeFile();

        // Buat Invoice dan masukkan ke riwayat selesai Customer
        String noInv = "INV-" + System.currentTimeMillis();
        Invoice inv = new Invoice(noInv, t, t.pembayaran);
        t.akun.getInvoiceSelesai().add(inv);

        return inv;
    }
}