import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    private final Akun akunAktif;

    public MainFrame(Akun akunAktif) {
        this.akunAktif = akunAktif;

        setTitle("Sistem Manajemen Toko Elektronik");
        setSize(900, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Atas
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(33, 47, 61));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblBrand = new JLabel("MANAJEMEN TOKO ELEKTRONIK");
        lblBrand.setForeground(Color.WHITE);
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 16));

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        userPanel.setOpaque(false);
        JLabel lblUser = new JLabel("Halo, " + akunAktif.getNamaLengkap() + " (" + akunAktif.getRole() + ")");
        lblUser.setForeground(Color.LIGHT_GRAY);
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        userPanel.add(lblUser);
        userPanel.add(btnLogout);
        headerPanel.add(lblBrand, BorderLayout.WEST);
        headerPanel.add(userPanel, BorderLayout.EAST);

        // Navigasi Tab Utama berdasarkan peran akun yang login
        JTabbedPane tabbedPane = new JTabbedPane();

        if (akunAktif instanceof Admin) {
            AdminDriver adminDriver = new AdminDriver((Admin) akunAktif, DataToko.listBarang);
            AdminBarangPanel panelBarang = new AdminBarangPanel(adminDriver);
            AdminTransaksiPanel panelTransaksi = new AdminTransaksiPanel(adminDriver, panelBarang);

            tabbedPane.addTab("Kelola Barang", panelBarang);
            tabbedPane.addTab("Konfirmasi Transaksi", panelTransaksi);
            tabbedPane.addTab("Kelola Akun", new AkunPanel());
        } else if (akunAktif instanceof Customer) {
            // Placeholder sementara untuk modul GUI Customer bagian Khisal
            JPanel panelBelanja = new JPanel(new BorderLayout());
            panelBelanja.add(new JLabel("Area Katalog & Keranjang Pelanggan", SwingConstants.CENTER));

            JPanel panelHistory = new JPanel(new BorderLayout());
            panelHistory.add(new JLabel("Area History Belanja & Invoice", SwingConstants.CENTER));

            tabbedPane.addTab("Belanja Produk", panelBelanja);
            tabbedPane.addTab("History Belanja", panelHistory);
        }

        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }
}