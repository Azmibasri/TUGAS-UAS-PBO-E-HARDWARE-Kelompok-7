import javax.swing.*;
import java.awt.*;

/**
 * Kelas {@code LoginFrame} merepresentasikan jendela antarmuka login
 * pada Sistem Manajemen Toko Elektronik.
 * <p>
 * Jendela ini berfungsi sebagai gerbang autentikasi pengguna dengan meminta
 * input username dan password, lalu memvalidasinya melalui {@link AkunService}
 * sebelum membuka jendela utama {@link MainFrame}.
 * </p>
 *
 * @author Kelompok 7
 * @version 1.0
 */
public class LoginFrame extends JFrame {

    /**
     * Komponen input teks untuk memasukkan username pengguna.
     */
    private JTextField txtUsername;

    /**
     * Komponen input kata sandi untuk memasukkan password pengguna secara
     * tersembunyi.
     */
    private JPasswordField txtPassword;

    /**
     * Membangun dan menginisialisasi jendela {@code LoginFrame} beserta seluruh
     * komponen form autentikasi.
     * <p>
     * Konstruktor ini mengatur ukuran jendela, posisi di tengah layar, tata letak
     * {@link GridBagLayout} untuk label dan kolom input, serta menetapkan tombol
     * {@code Masuk} sebagai tombol default ketika tombol Enter ditekan.
     * </p>
     */
    public LoginFrame() {
        setTitle("Login - Sistem Manajemen Toko Elektronik");
        setSize(380, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblJudul = new JLabel("TOKO ELEKTRONIK MAJU JAYA", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 15));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblJudul, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtUsername, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        JButton btnLogin = new JButton("Masuk");
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> prosesLogin());
        getRootPane().setDefaultButton(btnLogin); // Bisa tekan Enter

        add(panel);
    }

    /**
     * Memproses validasi kredensial login pengguna berdasarkan input pada form.
     * <p>
     * Apabila username dan password cocok melalui
     * {@link AkunService#validasiLogin(String, String)},
     * jendela login akan ditutup dan {@link MainFrame} akan dibuka dengan membawa
     * data
     * {@link Akun} yang aktif. Jika tidak cocok, pesan kesalahan akan ditampilkan.
     * </p>
     */
    private void prosesLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        Akun akunLogin = AkunService.validasiLogin(user, pass);
        if (akunLogin != null) {
            dispose(); // Tutup form login
            new MainFrame(akunLogin).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!", "Login Gagal",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}