import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Panel GUI Swing untuk Admin melihat dan menerima transaksi dari Customer.
 */
public class AdminTransaksiPanel extends JPanel {
    private final AdminDriver adminDriver;
    private final AdminBarangPanel barangPanel;
    private DefaultTableModel tableModel;
    private JTable tblTransaksi;

    /**
     * Membuat panel untuk melihat dan mengonfirmasi transaksi pelanggan.
     *
     * @param adminDriver driver administrator
     * @param barangPanel panel katalog yang disegarkan setelah transaksi diterima
     */
    public AdminTransaksiPanel(AdminDriver adminDriver, AdminBarangPanel barangPanel) {
        this.adminDriver = adminDriver;
        this.barangPanel = barangPanel;
        this.adminDriver.listTransaksi = DataToko.daftarTransaksi;

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] kolom = {"No", "ID Pelanggan", "Jumlah Item", "Total Harga", "Metode Bayar", "Status"};
        tableModel = new DefaultTableModel(kolom, 0) {
            /**
             * Menentukan apakah sel tabel dapat diedit langsung.
             *
             * @param row indeks baris
             * @param column indeks kolom
             * @return selalu {@code false}
             */
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tblTransaksi = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblTransaksi);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi Masuk"));

        JButton btnTerima = new JButton("Terima Transaksi & Cetak Invoice");
        JButton btnRefresh = new JButton("Refresh Data");

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnTerima);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> refreshTabel());
        btnTerima.addActionListener(e -> prosesTerimaTransaksi());

        refreshTabel();
    }

    /**
     * Memvalidasi pilihan, menerima transaksi, dan menampilkan invoicenya.
     */
    private void prosesTerimaTransaksi() {
        int row = tblTransaksi.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi yang ingin dikonfirmasi!");
            return;
        }

        Transaksi terpilih = adminDriver.listTransaksi.get(row);
        if ("Diterima".equalsIgnoreCase(terpilih.status)) {
            JOptionPane.showMessageDialog(this, "Transaksi ini sudah diterima sebelumnya.");
            return;
        }

        Invoice inv = adminDriver.terimaTransaksi(row);
        refreshTabel();
        barangPanel.refreshTabel();

        // Tampilkan hasil cetak Invoice
        JTextArea areaStruk = new JTextArea(inv.cetakStruk());
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(areaStruk), "Invoice Berhasil Dicetak", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Memuat ulang tabel dari daftar transaksi.
     */
    public void refreshTabel() {
        tableModel.setRowCount(0);
        int no = 1;
        for (Transaksi t : adminDriver.listTransaksi) {
            tableModel.addRow(new Object[]{
                no++,
                t.akun.getIdAkun(),
                t.barang.size() + " item",
                "Rp" + t.getTotalHarga(),
                t.pembayaran.getClass().getSimpleName(),
                t.status
            });
        }
    }
}