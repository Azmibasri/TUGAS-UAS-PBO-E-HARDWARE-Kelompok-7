import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Kelas {@code Main} berfungsi sebagai titik masuk utama (entry point)
 * untuk menjalankan aplikasi Sistem Manajemen Toko Elektronik berbasis Java
 * Swing.
 * <p>
 * Kelas ini mengatur tampilan antarmuka agar menyesuaikan dengan tema bawaan
 * sistem operasi ({@code SystemLookAndFeel}) dan menjalankan jendela login
 * ({@link LoginFrame}) pada Event Dispatch Thread (EDT) Swing.
 * </p>
 *
 * @author Kelompok 7
 * @version 1.0
 */
public class Main {

    /**
     * Metode utama yang pertama kali dieksekusi oleh Java Virtual Machine (JVM)
     * saat program dijalankan.
     *
     * @param args argumen baris perintah (command-line arguments) yang diteruskan
     *             ke aplikasi
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}