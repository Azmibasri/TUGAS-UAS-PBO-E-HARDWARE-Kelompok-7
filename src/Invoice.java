import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Merepresentasikan bukti transaksi (Invoice) resmi pada toko E-HARDWARE.
 */
public class Invoice {
    /** Nomor unik invoice. */
    public String nomorInvoice;
    /** Waktu invoice dibuat dalam format tanggal dan jam. */
    public String tanggalCetak;
    /** Transaksi yang dirangkum oleh invoice. */
    public Transaksi transaksi;
    /** Metode pembayaran transaksi. */
    public Pembayaran pembayaran;

    /**
     * Membuat invoice untuk transaksi dengan waktu cetak saat ini.
     *
     * @param nomorInvoice nomor unik invoice
     * @param transaksi transaksi yang dirangkum
     * @param pembayaran metode pembayaran transaksi
     */
    public Invoice(String nomorInvoice, Transaksi transaksi, Pembayaran pembayaran) {
        this.nomorInvoice = nomorInvoice;
        this.transaksi = transaksi;
        this.pembayaran = pembayaran;
        this.tanggalCetak = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    /**
     * Menghasilkan teks rincian struk belanja untuk ditampilkan di GUI Customer.
     *
     * @return teks invoice lengkap
     */
    public String cetakStruk() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INVOICE E-HARDWARE ===\n");
        sb.append("No. Invoice : ").append(nomorInvoice).append("\n");
        sb.append("Tanggal     : ").append(tanggalCetak).append("\n");
        sb.append("Pelanggan   : ").append(transaksi.akun.getIdAkun()).append("\n");
        sb.append("--------------------------\n");
        for (Barang b : transaksi.barang) {
            sb.append("- ").append(b.getNamaBarang())
              .append(" : Rp").append(b.getHarga()).append("\n");
        }
        sb.append("--------------------------\n");
        sb.append("Total Bayar : Rp").append(transaksi.getTotalHarga()).append("\n");
        sb.append("Metode      : ").append(pembayaran.getDetailPembayaran(transaksi.getTotalHarga())).append("\n");
        sb.append("Status      : LUNAS / DITERIMA\n");
        return sb.toString();
    }

    /**
     * Mengambil nomor invoice.
     *
     * @return nomor invoice
     */
    public String getId() {
        return nomorInvoice;
    }

    /**
     * Mengambil transaksi yang dirangkum invoice.
     *
     * @return transaksi terkait
     */
    public Transaksi getTransaksi() {
        return transaksi;
    }

    /**
     * Mengambil metode pembayaran invoice.
     *
     * @return metode pembayaran
     */
    public Pembayaran getPembayaran() {
        return pembayaran;
}
}