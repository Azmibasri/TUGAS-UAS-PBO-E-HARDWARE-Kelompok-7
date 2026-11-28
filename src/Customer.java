import java.util.ArrayList;

/**
 * Merepresentasikan akun pelanggan dalam sistem e-commerce hardware.
 * Mewarisi atribut dasar dari class Akun serta menyimpan keranjang dan riwayat invoice.
 */
public class Customer extends Akun {
    private Keranjang keranjang;
    private ArrayList<Invoice> invoiceSelesai;

    /**
     * Konstruktor untuk membuat objek Customer baru.
     *
     * @param id       ID unik pelanggan
     * @param username Username untuk login
     * @param password Password untuk login
     * @param namaLengkap nama lengkap pelanggan
     */
    public Customer(String id, String username, String password, String namaLengkap) {
        super(id, username, password, namaLengkap, "Customer");
        this.keranjang = new Keranjang();
        this.invoiceSelesai = new ArrayList<>();
    }

    /**
     * Mengambil keranjang milik pelanggan.
     *
     * @return keranjang pelanggan
     */
    public Keranjang getKeranjang() {
        return keranjang;
    }

    /**
     * Mengatur keranjang milik pelanggan.
     *
     * @param keranjang keranjang baru
     */
    public void setKeranjang(Keranjang keranjang) {
        this.keranjang = keranjang;
    }

    /**
     * Mengambil riwayat invoice yang telah selesai.
     *
     * @return daftar invoice selesai
     */
    public ArrayList<Invoice> getInvoiceSelesai() {
        return invoiceSelesai;
    }

    /**
     * Mengatur daftar riwayat invoice yang telah selesai.
     *
     * @param invoiceSelesai daftar invoice baru
     */
    public void setInvoiceSelesai(ArrayList<Invoice> invoiceSelesai) {
        this.invoiceSelesai = invoiceSelesai;
    }

    /**
     * Menambahkan invoice yang sudah dikonfirmasi admin ke dalam riwayat belanja selesai.
     *
     * @param invoice Objek Invoice yang telah selesai
     */
    public void tambahInvoiceSelesai(Invoice invoice) {
        if (invoice != null) {
            this.invoiceSelesai.add(invoice);
        }
    }
}