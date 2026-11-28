import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel GUI berbasis Java Swing untuk peran Pelanggan (Customer).
 * Mencakup fitur Katalog Barang, Keranjang Belanja, Checkout, dan History Invoice.
 */
public class CustomerPanel extends JPanel {
    private Customer_driver driver;
    private ArrayList<Transaksi> daftarTransaksiSistem;

    // Komponen Tab 1: Katalog & Keranjang
    private JTable tabelKatalog;
    private DefaultTableModel modelKatalog;
    private JSpinner spinnerJumlah;

    private JTable tabelKeranjang;
    private DefaultTableModel modelKeranjang;
    private JLabel labelTotalHarga;
    private JComboBox<String> comboMetodeBayar;

    // Komponen Tab 2: History Belanja
    private JTable tabelHistory;
    private DefaultTableModel modelHistory;
    private JTextArea areaDetailStruk;

    /**
     * Konstruktor CustomerPanel.
     *
     * @param driver                Instance Customer_driver milik customer yang sedang login
     * @param daftarTransaksiSistem Referensi list transaksi global agar transaksi checkout terbaca oleh Admin
     */
    public CustomerPanel(Customer_driver driver, ArrayList<Transaksi> daftarTransaksiSistem) {
        this.driver = driver;
        this.daftarTransaksiSistem = daftarTransaksiSistem;

        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Katalog & Keranjang", buatPanelKatalogDanKeranjang());
        tabbedPane.addTab("History Belanja", buatPanelHistoryBelanja());

        // Refresh data otomatis setiap kali user berpindah tab
        tabbedPane.addChangeListener(e -> {
            refreshTabelKatalog();
            refreshTabelKeranjang();
            refreshTabelHistory();
        });

        add(tabbedPane, BorderLayout.CENTER);
        refreshTabelKatalog();
        refreshTabelKeranjang();
        refreshTabelHistory();
    }

    /**
     * Membangun tampilan Tab 1 yang berisi Katalog Barang (kiri) dan Keranjang + Checkout (kanan).
     *
     * @return panel katalog dan keranjang
     */
    private JPanel buatPanelKatalogDanKeranjang() {
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- PANEL KIRI: KATALOG BARANG ---
        JPanel panelKiri = new JPanel(new BorderLayout(5, 5));
        panelKiri.setBorder(BorderFactory.createTitledBorder("Katalog Barang Elektronik"));

        String[] kolomKatalog = {"ID", "Nama Barang", "Harga (Rp)", "Stok"};
        modelKatalog = new DefaultTableModel(kolomKatalog, 0) {
            /**
             * Menentukan apakah sel tabel dapat diedit langsung.
             *
             * @param row indeks baris
             * @param column indeks kolom
             * @return selalu {@code false}
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelKatalog = new JTable(modelKatalog);
        panelKiri.add(new JScrollPane(tabelKatalog), BorderLayout.CENTER);

        JPanel panelAksiKatalog = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAksiKatalog.add(new JLabel("Jumlah:"));
        spinnerJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        panelAksiKatalog.add(spinnerJumlah);

        JButton btnTambahKeranjang = new JButton("Tambah ke Keranjang");
        btnTambahKeranjang.addActionListener(e -> aksiTambahKeKeranjang());
        panelAksiKatalog.add(btnTambahKeranjang);

        JButton btnRefreshKatalog = new JButton("Refresh");
        btnRefreshKatalog.addActionListener(e -> refreshTabelKatalog());
        panelAksiKatalog.add(btnRefreshKatalog);

        panelKiri.add(panelAksiKatalog, BorderLayout.SOUTH);

        // --- PANEL KANAN: KERANJANG & CHECKOUT ---
        JPanel panelKanan = new JPanel(new BorderLayout(5, 5));
        panelKanan.setBorder(BorderFactory.createTitledBorder("Keranjang Belanja"));

        String[] kolomKeranjang = {"Nama Barang", "Harga Satuan (Rp)"};
        modelKeranjang = new DefaultTableModel(kolomKeranjang, 0) {
            /**
             * Menentukan apakah sel tabel dapat diedit langsung.
             *
             * @param row indeks baris
             * @param column indeks kolom
             * @return selalu {@code false}
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelKeranjang = new JTable(modelKeranjang);
        panelKanan.add(new JScrollPane(tabelKeranjang), BorderLayout.CENTER);

        JPanel panelCheckout = new JPanel(new GridLayout(3, 2, 5, 5));
        panelCheckout.setBorder(BorderFactory.createEmptyBorder(8, 5, 5, 5));

        panelCheckout.add(new JLabel("Total Belanja:"));
        labelTotalHarga = new JLabel("Rp 0");
        labelTotalHarga.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelCheckout.add(labelTotalHarga);

        panelCheckout.add(new JLabel("Metode Pembayaran:"));
        String[] opsiBayar = {"QRIS", "Bank", "COD"};
        comboMetodeBayar = new JComboBox<>(opsiBayar);
        panelCheckout.add(comboMetodeBayar);

        JButton btnKosongkan = new JButton("Kosongkan Keranjang");
        btnKosongkan.addActionListener(e -> {
            driver.getAkun().getKeranjang().getBarang().clear();
            refreshTabelKeranjang();
        });
        panelCheckout.add(btnKosongkan);

        JButton btnCheckout = new JButton("Checkout Sekarang");
        btnCheckout.addActionListener(e -> aksiCheckout());
        panelCheckout.add(btnCheckout);

        panelKanan.add(panelCheckout, BorderLayout.SOUTH);

        // Gabungkan Kiri & Kanan dengan JSplitPane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelKiri, panelKanan);
        splitPane.setResizeWeight(0.55);
        panelUtama.add(splitPane, BorderLayout.CENTER);

        return panelUtama;
    }

    /**
     * Membangun tampilan Tab 2 yang berisi tabel History Invoice dan detail struknya.
     *
     * @return panel riwayat belanja
     */
    private JPanel buatPanelHistoryBelanja() {
        JPanel panelHistory = new JPanel(new BorderLayout(10, 10));
        panelHistory.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tabel Daftar Invoice Selesai
        String[] kolomHistory = {"ID Invoice", "Metode Pembayaran", "Jumlah Item", "Total Bayar (Rp)"};
        modelHistory = new DefaultTableModel(kolomHistory, 0) {
            /**
             * Menentukan apakah sel tabel dapat diedit langsung.
             *
             * @param row indeks baris
             * @param column indeks kolom
             * @return selalu {@code false}
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelHistory = new JTable(modelHistory);
        tabelHistory.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDetailStruk();
            }
        });

        JScrollPane scrollTabel = new JScrollPane(tabelHistory);
        scrollTabel.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi Selesai (Diterima Admin)"));

        // Area Detail Struk
        areaDetailStruk = new JTextArea(10, 40);
        areaDetailStruk.setEditable(false);
        areaDetailStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaDetailStruk.setText("Pilih salah satu baris invoice di atas untuk melihat detail struk...");

        JScrollPane scrollStruk = new JScrollPane(areaDetailStruk);
        scrollStruk.setBorder(BorderFactory.createTitledBorder("Detail Struk / Invoice"));

        JSplitPane splitHistory = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollTabel, scrollStruk);
        splitHistory.setResizeWeight(0.5);

        JButton btnRefreshHistory = new JButton("Refresh History");
        btnRefreshHistory.addActionListener(e -> refreshTabelHistory());

        panelHistory.add(splitHistory, BorderLayout.CENTER);
        panelHistory.add(btnRefreshHistory, BorderLayout.SOUTH);

        return panelHistory;
    }

    /**
     * Menangani aksi tombol Tambah ke Keranjang dengan validasi dan exception handling.
     */
    private void aksiTambahKeKeranjang() {
        int barisDipilih = tabelKatalog.getSelectedRow();
        if (barisDipilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang di tabel katalog terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ArrayList<Barang> daftarBarang = driver.lihatListBarang();
            Barang barangDipilih = daftarBarang.get(barisDipilih);
            int jumlah = (int) spinnerJumlah.getValue();

            driver.tambahKeKeranjang(barangDipilih, jumlah);
            refreshTabelKeranjang();
            JOptionPane.showMessageDialog(this, jumlah + "x " + barangDipilih.getNama() + " ditambahkan ke keranjang.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Menambah Barang", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Menangani aksi Checkout, membuat objek Pembayaran sesuai pilihan, dan mengirim Transaksi ke sistem.
     */
    private void aksiCheckout() {
        try {
            String pilihan = (String) comboMetodeBayar.getSelectedItem();
            Pembayaran metodePembayaran = buatObjekPembayaran(pilihan);

            Transaksi transaksiBaru = driver.checkout(metodePembayaran);
            if (daftarTransaksiSistem != null) {
                daftarTransaksiSistem.add(transaksiBaru);
            }

            refreshTabelKeranjang();
            JOptionPane.showMessageDialog(this,
                    "Checkout berhasil via " + pilihan + "!\nMenunggu konfirmasi Admin sebelum invoice muncul di History.",
                    "Checkout Berhasil", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Checkout Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Factory sederhana untuk instansiasi subclass Pembayaran (Polymorphism).
     *
     * @param pilihan nama metode pembayaran
     * @return objek metode pembayaran yang sesuai
     */
    private Pembayaran buatObjekPembayaran(String pilihan) {
        String idBayar = "PAY-" + System.currentTimeMillis();
        switch (pilihan) {
            case "QRIS":
                return new QRIS(idBayar);
            case "Bank":
                return new Bank(idBayar);
            case "COD":
            default:
                return new COD(idBayar);
        }
    }

    /**
     * Memperbarui isi tabel katalog dari ListBarang.
     */
    public void refreshTabelKatalog() {
        modelKatalog.setRowCount(0);
        if (driver == null || driver.lihatListBarang() == null) return;

        for (Barang b : driver.lihatListBarang()) {
            modelKatalog.addRow(new Object[]{
                    b.getId(),
                    b.getNama(),
                    String.format("%,.0f", b.getHarga()),
                    b.getStok()
            });
        }
    }

    /**
     * Memperbarui isi tabel keranjang dan menghitung ulang total belanja.
     */
    public void refreshTabelKeranjang() {
        modelKeranjang.setRowCount(0);
        double total = 0;

        if (driver != null && driver.getAkun() != null && driver.getAkun().getKeranjang() != null) {
            for (Barang b : driver.getAkun().getKeranjang().getBarang()) {
                modelKeranjang.addRow(new Object[]{
                        b.getNama(),
                        String.format("%,.0f", b.getHarga())
                });
                total += b.getHarga();
            }
        }
        labelTotalHarga.setText("Rp " + String.format("%,.0f", total));
    }

    /**
     * Memperbarui isi tabel history dari invoiceSelesai milik Customer.
     */
    public void refreshTabelHistory() {
        modelHistory.setRowCount(0);
        ArrayList<Invoice> history = driver.lihatHistoryBelanja();
        if (history == null) return;

        for (Invoice inv : history) {
            Transaksi trx = inv.getTransaksi();
            double total = 0;
            int jumlahItem = 0;
            if (trx != null && trx.getBarang() != null) {
                jumlahItem = trx.getBarang().size();
                for (Barang b : trx.getBarang()) {
                    total += b.getHarga();
                }
            }
            String metode = (inv.getPembayaran() != null) ? inv.getPembayaran().getClass().getSimpleName() : "-";
            modelHistory.addRow(new Object[]{
                    inv.getId(),
                    metode,
                    jumlahItem + " item",
                    String.format("%,.0f", total)
            });
        }
    }

    /**
     * Menampilkan detail struk pada JTextArea saat baris tabel history diklik.
     */
    private void tampilkanDetailStruk() {
        int row = tabelHistory.getSelectedRow();
        ArrayList<Invoice> history = driver.lihatHistoryBelanja();
        if (row == -1 || history == null || row >= history.size()) return;

        Invoice inv = history.get(row);
        Transaksi trx = inv.getTransaksi();

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("          INVOICE PEMBELIAN              \n");
        sb.append("=========================================\n");
        sb.append("ID Invoice  : ").append(inv.getId()).append("\n");
        sb.append("Customer    : ").append(driver.getAkun().getId()).append("\n");
        sb.append("Metode Bayar: ").append(inv.getPembayaran().getClass().getSimpleName()).append("\n");
        sb.append("-----------------------------------------\n");
        sb.append("Daftar Barang:\n");

        double total = 0;
        if (trx != null && trx.getBarang() != null) {
            for (Barang b : trx.getBarang()) {
                sb.append(String.format("- %-22s Rp %,.0f\n", b.getNama(), b.getHarga()));
                total += b.getHarga();
            }
        }

        sb.append("-----------------------------------------\n");
        sb.append(String.format("TOTAL BAYAR :            Rp %,.0f\n", total));
        sb.append("Status      : LUNAS / DITERIMA ADMIN\n");
        sb.append("=========================================\n");

        areaDetailStruk.setText(sb.toString());
    }
}