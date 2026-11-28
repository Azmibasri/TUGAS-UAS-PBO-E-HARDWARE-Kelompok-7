import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Kelas {@code AkunPanel} merepresentasikan panel antarmuka pengguna untuk
 * mengelola data akun pegawai pada Sistem Manajemen Toko Elektronik.
 * <p>
 * Panel ini menyediakan formulir penambahan akun baru (ID akun, nama lengkap,
 * username, password, dan hak akses/role) di sisi kiri serta tabel daftar akun
 * yang telah terdaftar di sisi tengah lengkap dengan fitur penghapusan akun.
 * </p>
 *
 * @author Kelompok 7
 * @version 1.0
 */
public class AkunPanel extends JPanel {

    /**
     * Komponen input teks untuk ID akun, username, dan nama lengkap pegawai.
     */
    private JTextField txtId, txtUsername, txtNama;

    /**
     * Komponen input kata sandi untuk password akun baru.
     */
    private JPasswordField txtPassword;

    /**
     * Komponen dropdown untuk memilih peran ({@code Role}) akun, seperti Admin atau
     * Kasir.
     */
    private JComboBox<String> cmbRole;

    /**
     * Model data tabel yang mengatur baris dan kolom pada daftar akun terdaftar.
     */
    private DefaultTableModel tableModel;

    /**
     * Komponen tabel untuk menampilkan daftar seluruh akun yang tersimpan di
     * sistem.
     */
    private JTable tblAkun;

    /**
     * Membangun dan menginisialisasi {@code AkunPanel} beserta seluruh komponen
     * formulir input dan tabel daftar akun.
     * <p>
     * Konstruktor ini mengatur tata letak menggunakan {@link BorderLayout},
     * mendaftarkan event listener pada tombol {@code Simpan Akun} dan
     * {@code Hapus Terpilih}, serta memuat data akun awal ke dalam tabel.
     * </p>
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
     * Menambahkan pasangan label dan komponen input ke dalam panel formulir
     * menggunakan tata letak {@link GridBagLayout}.
     *
     * @param panel objek {@link JPanel} tujuan tempat komponen ditambahkan
     * @param gbc   objek {@link GridBagConstraints} untuk mengatur posisi dan
     *              proporsi kolom
     * @param row   indeks baris penempatan komponen pada grid
     * @param label teks keterangan yang ditampilkan pada komponen {@link JLabel}
     * @param field komponen input ({@link JComponent}) yang diletakkan di sebelah
     *              label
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
     * Memvalidasi input formulir dan menyimpan data akun baru melalui
     * {@link AkunService#tambahAkun(Akun)}.
     * <p>
     * Jika terdapat kolom yang kosong atau username sudah terdaftar, pesan
     * peringatan/kesalahan akan ditampilkan. Apabila berhasil, tabel diperbarui
     * dan seluruh kolom input dikosongkan kembali.
     * </p>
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
     * Menghapus akun yang dipilih pengguna pada {@link #tblAkun} melalui
     * {@link AkunService#hapusAkun(String)} dan memperbarui tampilan tabel.
     * <p>
     * Apabila belum ada baris yang dipilih pada tabel, dialog pemberitahuan
     * akan ditampilkan kepada pengguna.
     * </p>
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
     * Memuat ulang seluruh data akun dari {@link AkunService#getSemuaAkun()}
     * ke dalam {@link #tableModel} agar tampilan tabel selalu sinkron.
     */
    private void refreshTabel() {
        tableModel.setRowCount(0);
        for (Akun a : AkunService.getSemuaAkun()) {
            tableModel.addRow(new Object[] { a.getIdAkun(), a.getNamaLengkap(), a.getUsername(), a.getRole() });
        }
    }
}