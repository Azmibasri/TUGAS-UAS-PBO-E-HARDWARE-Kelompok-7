import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel GUI Swing untuk Admin mengelola CRUD barang elektronik E-HARDWARE.
 */
public class AdminBarangPanel extends JPanel {
    private final AdminDriver adminDriver;
    private JTextField txtId, txtNama, txtKategori, txtHarga, txtStok;
    private DefaultTableModel tableModel;
    private JTable tblBarang;

    /**
     * Membuat panel pengelolaan katalog barang untuk administrator.
     *
     * @param adminDriver driver yang menjalankan operasi katalog
     */
    public AdminBarangPanel(AdminDriver adminDriver) {
        this.adminDriver = adminDriver;
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Form Input Kiri
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Barang Elektronik"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(14);
        txtNama = new JTextField(14);
        txtKategori = new JTextField(14);
        txtHarga = new JTextField(14);
        txtStok = new JTextField(14);

        tambahField(formPanel, gbc, 0, "ID Barang:", txtId);
        tambahField(formPanel, gbc, 1, "Nama Produk:", txtNama);
        tambahField(formPanel, gbc, 2, "Kategori:", txtKategori);
        tambahField(formPanel, gbc, 3, "Harga (Rp):", txtHarga);
        tambahField(formPanel, gbc, 4, "Stok:", txtStok);

        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 6, 6));
        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(btnPanel, gbc);

        // Tabel Daftar Barang
        String[] kolom = {"ID", "Nama Produk", "Kategori", "Harga", "Stok"};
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
        tblBarang = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblBarang);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Katalog E-HARDWARE (database_barang.txt)"));

        add(formPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // Event Listeners
        tblBarang.getSelectionModel().addListSelectionListener(e -> isiFormDariTabel());
        btnTambah.addActionListener(e -> prosesTambah());
        btnEdit.addActionListener(e -> prosesEdit());
        btnHapus.addActionListener(e -> prosesHapus());
        btnReset.addActionListener(e -> resetForm());

        refreshTabel();
    }

    /**
     * Menempatkan label dan komponen input pada satu baris formulir.
     *
     * @param panel panel formulir
     * @param gbc batasan tata letak yang digunakan
     * @param row indeks baris formulir
     * @param label teks label komponen
     * @param field komponen input
     */
    private void tambahField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panel.add(field, gbc);
    }

    /**
     * Mengisi formulir dengan data baris katalog yang dipilih.
     */
    private void isiFormDariTabel() {
        int row = tblBarang.getSelectedRow();
        if (row != -1) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtId.setEditable(false);
            txtNama.setText(tableModel.getValueAt(row, 1).toString());
            txtKategori.setText(tableModel.getValueAt(row, 2).toString());
            txtHarga.setText(tableModel.getValueAt(row, 3).toString());
            txtStok.setText(tableModel.getValueAt(row, 4).toString());
        }
    }

    /**
     * Memvalidasi formulir dan menambahkan barang baru ke katalog.
     */
    private void prosesTambah() {
        try {
            String id = txtId.getText().trim();
            String nama = txtNama.getText().trim();
            String kat = txtKategori.getText().trim();
            double harga = Double.parseDouble(txtHarga.getText().trim());
            int stok = Integer.parseInt(txtStok.getText().trim());

            if (id.isEmpty() || nama.isEmpty() || kat.isEmpty()) {
                throw new IllegalArgumentException("Semua kolom teks wajib diisi!");
            }
            if (harga < 0 || stok < 0) {
                throw new IllegalArgumentException("Harga dan stok tidak boleh negatif!");
            }

            adminDriver.tambahBarang(new Barang(id, nama, kat, harga, stok));
            refreshTabel();
            resetForm();
            JOptionPane.showMessageDialog(this, "Barang berhasil ditambahkan & disimpan ke .txt!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan Stok harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    /**
     * Memvalidasi formulir dan memperbarui barang yang dipilih.
     */
    private void prosesEdit() {
        int row = tblBarang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang pada tabel yang ingin diedit.");
            return;
        }
        try {
            String id = txtId.getText().trim();
            String nama = txtNama.getText().trim();
            String kat = txtKategori.getText().trim();
            double harga = Double.parseDouble(txtHarga.getText().trim());
            int stok = Integer.parseInt(txtStok.getText().trim());

            adminDriver.editBarang(row, new Barang(id, nama, kat, harga, stok));
            refreshTabel();
            resetForm();
            JOptionPane.showMessageDialog(this, "Data barang berhasil diperbarui!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan Stok harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Meminta konfirmasi lalu menghapus barang yang dipilih.
     */
    private void prosesHapus() {
        int row = tblBarang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang pada tabel yang ingin dihapus.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus barang ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            adminDriver.hapusBarang(row);
            refreshTabel();
            resetForm();
        }
    }

    /**
     * Mengosongkan formulir dan membatalkan pilihan baris tabel.
     */
    private void resetForm() {
        txtId.setText("");
        txtId.setEditable(true);
        txtNama.setText("");
        txtKategori.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        tblBarang.clearSelection();
    }

    /**
     * Memuat ulang baris tabel dari katalog barang.
     */
    public void refreshTabel() {
        tableModel.setRowCount(0);
        for (Barang b : adminDriver.listBarang.getBarang()) {
            tableModel.addRow(new Object[]{b.getIdBarang(), b.getNamaBarang(), b.getKategori(), b.getHarga(), b.getStok()});
        }
    }
}