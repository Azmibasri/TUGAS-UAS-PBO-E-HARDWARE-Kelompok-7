import java.util.ArrayList;
import java.util.List;

public class AkunService {
    private static final List<Akun> daftarAkun = new ArrayList<>();

    // Di dalam static block AkunService.java:
    static {
        daftarAkun.add(new Admin("ADM-01", "admin", "admin123", "Budi Santoso"));
        daftarAkun.add(new Customer("CST-01", "customer1", "cust123", "Siti Aminah"));
    }

    public static Akun validasiLogin(String username, String password) {
        for (Akun akun : daftarAkun) {
            if (akun.getUsername().equals(username) && akun.getPassword().equals(password)) {
                return akun;
            }
        }
        return null;
    }

    public static List<Akun> getSemuaAkun() {
        return daftarAkun;
    }

    public static boolean tambahAkun(Akun akunBaru) {
        for (Akun a : daftarAkun) {
            if (a.getUsername().equalsIgnoreCase(akunBaru.getUsername())) {
                return false; // Username sudah dipakai
            }
        }
        daftarAkun.add(akunBaru);
        return true;
    }

    public static void hapusAkun(String idAkun) {
        daftarAkun.removeIf(a -> a.getIdAkun().equals(idAkun));
    }
}