/**
 * Menyimpan identitas dan informasi login akun pengguna.
 */
public class Akun {
    private String idAkun;
    private String username;
    private String password;
    private String namaLengkap;
    private String role; // "Admin" atau "Kasir"

    /**
     * Membuat akun dengan identitas dan peran yang diberikan.
     *
     * @param idAkun ID unik akun
     * @param username nama pengguna untuk login
     * @param password kata sandi untuk login
     * @param namaLengkap nama lengkap pemilik akun
     * @param role peran akun dalam sistem
     */
    public Akun(String idAkun, String username, String password, String namaLengkap, String role) {
        this.idAkun = idAkun;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.role = role;
    }

    /**
     * Mengambil ID akun.
     *
     * @return ID akun
     */
    public String getIdAkun() {
        return idAkun;
    }

    /**
     * Mengambil nama pengguna akun.
     *
     * @return nama pengguna
     */
    public String getUsername() {
        return username;
    }

    /**
     * Mengambil kata sandi akun.
     *
     * @return kata sandi
     */
    public String getPassword() {
        return password;
    }

    /**
     * Mengambil nama lengkap pemilik akun.
     *
     * @return nama lengkap
     */
    public String getNamaLengkap() {
        return namaLengkap;
    }

    /**
     * Mengambil peran akun.
     *
     * @return peran akun
     */
    public String getRole() {
        return role;
    }

    /**
     * Mengubah kata sandi akun.
     *
     * @param password kata sandi baru
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Mengubah nama lengkap pemilik akun.
     *
     * @param namaLengkap nama lengkap baru
     */
    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    /**
     * Mengubah peran akun.
     *
     * @param role peran baru
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Mengambil ID akun.
     *
     * @return ID akun
     */
    public String getId() {
    return idAkun;
}
}