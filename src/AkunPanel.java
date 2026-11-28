import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel untuk menambah, menghapus, dan melihat akun pegawai.
 */
public class AkunPanel extends JPanel {
    private JTextField txtId, txtUsername, txtNama;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private DefaultTableModel tableModel;
    private JTable tblAkun;

    /**
     * Membuat panel pengelolaan akun pegawai.
     */
    public AkunPanel() {
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel Form Input (Kiri)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Tambah Akun Pegawai"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(15);
        txtUsername = new JTextField(15);
        txtPassword = new JPasswordField(15);
        txtNama = new JTextField(15);
        cmbRole = new JComboBox<>(new String[] { "Admin", "Kasir" });

        tambahField(formPanel, gbc, 0, "ID Akun:", txtId);
        tambahField(formPanel, gbc, 1, "Nama Lengkap:", txtNama);
        tambahField(formPanel, gbc, 2, "Username:", txtUsername);
        tambahField(formPanel, gbc, 3, "Password:", txtPassword);
        tambahField(formPanel, gbc, 4, "Role:", cmbRole);

        JButton btnTambah = new JButton("Simpan Akun");
        JButton btnHapus = new JButton("Hapus Terpilih");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(btnHapus);
        btnPanel.add(btnTambah);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        formPanel.add(btnPanel, gbc);

        // Panel Tabel Daftar Akun (Tengah)
        String[] kolom = { "ID Akun", "Nama Lengkap", "Username", "Role" };
        tableModel = new DefaultTableModel(kolom, 0) {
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
        tblAkun = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblAkun);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Akun Terdaftar"));

        add(formPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // Event Listeners
        btnTambah.addActionListener(e -> prosesTambahAkun());
        btnHapus.addActionListener(e -> prosesHapusAkun());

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
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }

    /**
     * Memvalidasi input dan menambahkan akun pegawai.
     */
    private void prosesTambahAkun() {
        String id = txtId.getText().trim();
        String nama = txtNama.getText().trim();
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();
        String role = (String) cmbRole.getSelectedItem();

        if (id.isEmpty() || nama.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean berhasil = AkunService.tambahAkun(new Akun(id, user, pass, nama, role));
        if (berhasil) {
            refreshTabel();
            txtId.setText("");
            txtNama.setText("");
            txtUsername.setText("");
            txtPassword.setText("");
            JOptionPane.showMessageDialog(this, "Akun berhasil ditambahkan.");
        } else {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan!", "Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Menghapus akun yang dipilih pada tabel.
     */
    private void prosesHapusAkun() {
        int selectedRow = tblAkun.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris akun yang ingin dihapus.");
            return;
        }
        String idAkun = (String) tableModel.getValueAt(selectedRow, 0);
        AkunService.hapusAkun(idAkun);
        refreshTabel();
    }

    /**
     * Memuat ulang tabel akun dari layanan akun.
     */
    private void refreshTabel() {
        tableModel.setRowCount(0);
        for (Akun a : AkunService.getSemuaAkun()) {
            tableModel.addRow(new Object[] { a.getIdAkun(), a.getNamaLengkap(), a.getUsername(), a.getRole() });
        }
    }
}