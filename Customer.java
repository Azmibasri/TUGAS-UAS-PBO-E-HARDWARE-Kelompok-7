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
     */
    public Customer(String id, String username, String password) {
        // Sesuaikan parameter super() dengan konstruktor Akun buatan temanmu
        super(id, username, password);
        this.keranjang = new Keranjang();
        this.invoiceSelesai = new ArrayList<>();
    }

    public Keranjang getKeranjang() {
        return keranjang;
    }

    public void setKeranjang(Keranjang keranjang) {
        this.keranjang = keranjang;
    }

    public ArrayList<Invoice> getInvoiceSelesai() {
        return invoiceSelesai;
    }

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