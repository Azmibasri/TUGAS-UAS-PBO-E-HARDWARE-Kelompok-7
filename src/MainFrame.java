import javax.swing.*;
import java.awt.*;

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

        // Navigasi Tab Utama (Tempat menggabungkan modul anggota kelompok)
        JTabbedPane tabbedPane = new JTabbedPane();

        if ("Admin".equalsIgnoreCase(akunAktif.getRole())) {
            // Placeholder untuk modul Admin (Bagian Azmi)
            JPanel panelBarang = new JPanel(new BorderLayout());
            panelBarang.add(new JLabel("Area Modul Stok & Data Peralatan Elektronik", SwingConstants.CENTER));

            JPanel panelTransaksi = new JPanel(new BorderLayout());
            panelTransaksi.add(new JLabel("Area Modul Kasir & Transaksi Penjualan", SwingConstants.CENTER));

            tabbedPane.addTab("Stok Barang", panelBarang);
            tabbedPane.addTab("Transaksi Kasir", panelTransaksi);
            tabbedPane.addTab("Kelola Akun", new AkunPanel());
        } else {
            // Modul Pelanggan / Customer (Bagian Khisal)
            Customer customerAktif = (akunAktif instanceof Customer)
                    ? (Customer) akunAktif
                    : new Customer(akunAktif.getId(), akunAktif.getNamaLengkap(), "");

            // Sesuaikan pengambilan ListBarang & daftarTransaksi dengan class penyimpanan data tim
            ListBarang listBarang = new ListBarang(); 
            Customer_driver customerDriver = new Customer_driver(customerAktif, listBarang);
            CustomerPanel customerPanel = new CustomerPanel(customerDriver, DataStore.daftarTransaksi);

            tabbedPane.addTab("Belanja & Keranjang", customerPanel);
        }

        // Placeholder untuk modul anggota tim lain
        JPanel panelBarang = new JPanel(new BorderLayout());
        panelBarang.add(new JLabel("Area Modul Stok & Data Peralatan Elektronik", SwingConstants.CENTER));

        JPanel panelTransaksi = new JPanel(new BorderLayout());
        panelTransaksi.add(new JLabel("Area Modul Kasir & Transaksi Penjualan", SwingConstants.CENTER));

        tabbedPane.addTab("Stok Barang", panelBarang);
        tabbedPane.addTab("Transaksi Kasir", panelTransaksi);

        // Pembatasan hak akses: Hanya Admin yang bisa membuka tab Kelola Akun
        if ("Admin".equalsIgnoreCase(akunAktif.getRole())) {
            tabbedPane.addTab("Kelola Akun", new AkunPanel());
        }

        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }
}