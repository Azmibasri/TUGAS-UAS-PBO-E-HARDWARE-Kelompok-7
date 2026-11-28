/**
 * Merepresentasikan akun administrator toko.
 */
public class Admin extends Akun {
    /**
     * Membuat akun administrator baru.
     *
     * @param idAkun ID unik akun
     * @param username nama pengguna untuk login
     * @param password kata sandi untuk login
     * @param namaLengkap nama lengkap administrator
     */
    public Admin(String idAkun, String username, String password, String namaLengkap) {
        super(idAkun, username, password, namaLengkap, "Admin");
    }
}