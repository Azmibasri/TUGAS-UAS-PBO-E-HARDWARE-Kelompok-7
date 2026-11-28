import java.util.ArrayList;

/**
 * Mengelola seluruh logika bisnis dan interaksi untuk pengguna dengan peran Customer.
 */
public class Customer_driver extends Driver {
    private Customer akun;
    private Transaksi transaksi;
    private ListBarang barang;

    /**
     * Konstruktor Customer_driver.
     *
     * @param akun   Objek Customer yang sedang login
     * @param barang Objek ListBarang yang memuat katalog produk toko
     */
    public Customer_driver(Customer akun, ListBarang barang) {
        this.akun = akun;
        this.barang = barang;
    }

    /**
     * Mengambil daftar seluruh barang yang tersedia di sistem.
     *
     * @return ArrayList berisi objek Barang
     */
    public ArrayList<Barang> lihatListBarang() {
        return barang.getBarang(); // Sesuaikan nama getter di ListBarang
    }

    /**
     * Memasukkan barang ke dalam keranjang milik customer.
     *
     * @param item   Barang yang dipilih
     * @param jumlah Jumlah barang yang dibeli
     * @throws IllegalArgumentException jika barang null atau jumlah <= 0
     * @throws Exception                jika stok barang tidak mencukupi
     */
    public void tambahKeKeranjang(Barang item, int jumlah) throws Exception {
        if (item == null || jumlah <= 0) {
            throw new IllegalArgumentException("Barang tidak valid atau jumlah minimal 1.");
        }
        if (item.getStok() < jumlah) {
            throw new Exception("Stok " + item.getNama() + " tidak mencukupi!");
        }
        
        for (int i = 0; i < jumlah; i++) {
            akun.getKeranjang().getBarang().add(item);
        }
    }

    /**
     * Melakukan checkout barang dari keranjang dan membuat objek Transaksi baru.
     *
     * @param metodePembayaran Objek Pembayaran (QRIS, Bank, atau COD)
     * @return Objek Transaksi yang siap dikonfirmasi oleh Admin
     * @throws Exception jika keranjang kosong atau metode pembayaran belum dipilih
     */
    public Transaksi checkout(Pembayaran metodePembayaran) throws Exception {
        ArrayList<Barang> isiKeranjang = akun.getKeranjang().getBarang();
        if (isiKeranjang == null || isiKeranjang.isEmpty()) {
            throw new Exception("Keranjang masih kosong, tidak bisa checkout!");
        }
        if (metodePembayaran == null) {
            throw new Exception("Silakan pilih metode pembayaran terlebih dahulu!");
        }

        // Salin isi keranjang ke transaksi baru
        ArrayList<Barang> barangDibeli = new ArrayList<>(isiKeranjang);
        this.transaksi = new Transaksi(akun, barangDibeli, metodePembayaran);

        // Kosongkan keranjang setelah checkout berhasil
        isiKeranjang.clear();

        return this.transaksi;
    }

    /**
     * Mengambil daftar riwayat belanja (invoice) yang sudah diterima oleh Admin.
     *
     * @return ArrayList berisi Invoice yang telah selesai
     */
    public ArrayList<Invoice> lihatHistoryBelanja() {
        return akun.getInvoiceSelesai();
    }

    // Getter & Setter
    public Customer getAkun() { return akun; }
    public void setAkun(Customer akun) { this.akun = akun; }
    public Transaksi getTransaksi() { return transaksi; }
    public void setTransaksi(Transaksi transaksi) { this.transaksi = transaksi; }
    public ListBarang getBarang() { return barang; }
    public void setBarang(ListBarang barang) { this.barang = barang; }
}