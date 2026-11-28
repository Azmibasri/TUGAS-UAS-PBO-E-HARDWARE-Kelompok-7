import java.util.ArrayList;
import java.util.List;

/**
 * Kelas {@code AkunService} menyediakan layanan pengelolaan data dan logika
 * bisnis
 * untuk entitas {@link Akun} pada Sistem Manajemen Toko Elektronik.
 * <p>
 * Kelas ini menangani proses autentikasi login, pengambilan daftar seluruh
 * akun,
 * penambahan akun baru dengan validasi duplikasi username, serta penghapusan
 * akun
 * menggunakan penyimpanan sementara berbasis {@link ArrayList}.
 * </p>
 *
 * @author Kelompok 7
 * @version 1.0
 */
public class AkunService {

    /**
     * Daftar statis yang menyimpan seluruh objek {@link Akun} terdaftar di dalam
     * memori.
     */
    private static final List<Akun> daftarAkun = new ArrayList<>();

    static {
        // Akun bawaan untuk pengujian awal
        daftarAkun.add(new Akun("AKN-01", "admin", "admin123", "Budi Santoso", "Admin"));
        daftarAkun.add(new Akun("AKN-02", "kasir1", "kasir123", "Siti Aminah", "Kasir"));
    }

    /**
     * Memvalidasi kredensial login pengguna berdasarkan kecocokan username dan
     * password.
     *
     * @param username nama pengguna yang dimasukkan saat login
     * @param password kata sandi yang dimasukkan saat login
     * @return objek {@link Akun} yang sesuai jika kredensial valid, atau
     *         {@code null}
     *         jika username atau password tidak ditemukan/salah
     */
    public static Akun validasiLogin(String username, String password) {
        for (Akun akun : daftarAkun) {
            if (akun.getUsername().equals(username) && akun.getPassword().equals(password)) {
                return akun;
            }
        }
        return null;
    }

    /**
     * Mengambil seluruh daftar akun pegawai yang tersimpan di dalam sistem.
     *
     * @return {@link List} yang berisi semua objek {@link Akun} terdaftar
     */
    public static List<Akun> getSemuaAkun() {
        return daftarAkun;
    }

    /**
     * Menambahkan akun baru ke dalam daftar akun dengan memeriksa keunikan username
     * secara tidak peka huruf besar/kecil (case-insensitive).
     *
     * @param akunBaru objek {@link Akun} baru yang akan didaftarkan
     * @return {@code true} jika akun berhasil ditambahkan, atau {@code false}
     *         apabila username sudah digunakan oleh akun lain
     */
    public static boolean tambahAkun(Akun akunBaru) {
        for (Akun a : daftarAkun) {
            if (a.getUsername().equalsIgnoreCase(akunBaru.getUsername())) {
                return false; // Username sudah dipakai
            }
        }
        daftarAkun.add(akunBaru);
        return true;
    }

    /**
     * Menghapus akun dari daftar berdasarkan ID akun yang diberikan.
     *
     * @param idAkun kode identitas unik dari {@link Akun} yang akan dihapus
     */
    public static void hapusAkun(String idAkun) {
        daftarAkun.removeIf(a -> a.getIdAkun().equals(idAkun));
    }
}