import java.util.ArrayList;

/**
 * Controller/Driver untuk mengelola operasional Admin pada E-HARDWARE.
 */
public class AdminDriver extends Driver {
    public Admin akun;
    public ListBarang listBarang;
    public ArrayList<Transaksi> listTransaksi;

    public AdminDriver(Admin akun, ListBarang listBarang) {
        this.akun = akun;
        this.listBarang = listBarang;
        this.listTransaksi = new ArrayList<>();
    }

    // --- FITUR KELOLA BARANG ELEKTRONIK ---
    public void tambahBarang(Barang b) {
        listBarang.tambahBarang(b);
    }

    public void editBarang(int index, Barang barangBaru) {
        listBarang.editBarang(index, barangBaru);
    }

    public void hapusBarang(int index) {
        listBarang.hapusBarang(index);
    }

    // --- FITUR KONFIRMASI TRANSAKSI PELANGGAN ---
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