import java.util.ArrayList;

public class Transaksi {
    public Customer akun;
    public ArrayList<Barang> barang;

    public Transaksi(Customer akun, ArrayList<Barang> barang) {
        this.akun = akun;
        this.barang = barang;
    }
}