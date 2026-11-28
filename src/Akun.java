/**
 * Kelas {@code Akun} merepresentasikan model data entitas pengguna (pegawai)
 * pada Sistem Manajemen Toko Elektronik.
 * <p>
 * Kelas ini menyimpan atribut informasi akun seperti identitas unik akun,
 * kredensial login (username dan password), nama lengkap pegawai, serta
 * peran atau hak akses ({@code "Admin"} atau {@code "Kasir"}).
 * </p>
 *
 * @author Kelompok 7
 * @version 1.0
 */
public class Akun {

    /**
     * Kode identitas unik untuk membedakan setiap akun pegawai (contoh:
     * {@code "AKN-01"}).
     */
    private String idAkun;

    /**
     * Nama pengguna unik yang digunakan untuk proses autentikasi login.
     */
    private String username;

    /**
     * Kata sandi akun yang digunakan untuk memverifikasi identitas pengguna saat
     * login.
     */
    private String password;

    /**
     * Nama lengkap pegawai pemilik akun.
     */
    private String namaLengkap;

    /**
     * Peran atau tingkat hak akses pengguna di dalam sistem ({@code "Admin"} atau
     * {@code "Kasir"}).
     */
    private String role;

    /**
     * Membangun objek {@code Akun} baru dengan seluruh atribut informasi pegawai.
     *
     * @param idAkun      kode identitas unik akun
     * @param username    nama pengguna untuk login
     * @param password    kata sandi akun
     * @param namaLengkap nama lengkap pegawai
     * @param role        peran atau hak akses pengguna ({@code "Admin"} atau
     *                    {@code "Kasir"})
     */
    public Akun(String idAkun, String username, String password, String namaLengkap, String role) {
        this.idAkun = idAkun;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.role = role;
    }

    /**
     * Mengambil kode identitas unik akun.
     *
     * @return string ID akun
     */
    public String getIdAkun() {
        return idAkun;
    }

    /**
     * Mengambil username yang digunakan untuk login.
     *
     * @return string username akun
     */
    public String getUsername() {
        return username;
    }

    /**
     * Mengambil kata sandi akun.
     *
     * @return string password akun
     */
    public String getPassword() {
        return password;
    }

    /**
     * Mengambil nama lengkap pemilik akun.
     *
     * @return string nama lengkap pegawai
     */
    public String getNamaLengkap() {
        return namaLengkap;
    }

    /**
     * Mengambil peran (hak akses) akun di dalam sistem.
     *
     * @return string role akun ({@code "Admin"} atau {@code "Kasir"})
     */
    public String getRole() {
        return role;
    }

    /**
     * Memperbarui kata sandi akun.
     *
     * @param password kata sandi baru yang akan ditetapkan
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Memperbarui nama lengkap pemilik akun.
     *
     * @param namaLengkap nama lengkap baru pegawai
     */
    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    /**
     * Memperbarui peran atau hak akses akun.
     *
     * @param role peran baru yang akan ditetapkan ({@code "Admin"} atau
     *             {@code "Kasir"})
     */
    public void setRole(String role) {
        this.role = role;
    }
}