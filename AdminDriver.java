import java.util.ArrayList;

public class AdminDriver extends Driver {
    public Admin akun;
    public ListBarang listBarang;
    public ArrayList<Transaksi> listTransaksi;

    public AdminDriver(Admin akun, ListBarang listBarang) {
        this.akun = akun;
        this.listBarang = listBarang;
        this.listTransaksi = new ArrayList<>();
    }
}