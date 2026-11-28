public class Akun {
    private String idAkun;
    private String username;
    private String password;
    private String namaLengkap;
    private String role; // "Admin" atau "Kasir"

    public Akun(String idAkun, String username, String password, String namaLengkap, String role) {
        this.idAkun = idAkun;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.role = role;
    }

    public String getIdAkun() {
        return idAkun;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getRole() {
        return role;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getId() {
    return idAkun;
}
}