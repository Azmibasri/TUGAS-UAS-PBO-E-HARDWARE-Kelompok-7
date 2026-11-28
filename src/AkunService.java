import java.util.ArrayList;
import java.util.List;

/**
 * Menyediakan operasi untuk validasi dan pengelolaan akun dalam aplikasi.
 */
public class AkunService {
    private static final List<Akun> daftarAkun = new ArrayList<>();

    // Di dalam static block AkunService.java:
    static {
        daftarAkun.add(new Admin("ADM-01", "admin", "admin123", "Budi Santoso"));
        daftarAkun.add(new Customer("CST-01", "customer1", "cust123", "Siti Aminah"));
    }

    /**
     * Mencari akun yang cocok dengan kredensial login.
     *
     * @param username nama pengguna
     * @param password kata sandi
     * @return akun yang cocok, atau {@code null} jika tidak ditemukan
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
     * Mengambil daftar akun yang terdaftar.
     *
     * @return daftar akun
     */
    public static List<Akun> getSemuaAkun() {
        return daftarAkun;
    }

    /**
     * Menambahkan akun jika nama penggunanya belum digunakan.
     *
     * @param akunBaru akun yang akan ditambahkan
     * @return {@code true} jika berhasil ditambahkan, selain itu {@code false}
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
     * Menghapus akun berdasarkan ID akun.
     *
     * @param idAkun ID akun yang akan dihapus
     */
    public static void hapusAkun(String idAkun) {
        daftarAkun.removeIf(a -> a.getIdAkun().equals(idAkun));
    }
}