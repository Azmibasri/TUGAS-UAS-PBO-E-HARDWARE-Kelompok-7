/**
 * Merepresentasikan item elektronik rumah tangga pada toko E-HARDWARE.
 */
public class Barang {
    private String idBarang;
    private String namaBarang;
    private String kategori; // Contoh: Dapur, Pendingin, Kebersihan
    private double harga;
    private int stok;

    public Barang(String idBarang, String namaBarang, String kategori, double harga, int stok) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter
    public String getIdBarang() { return idBarang; }
    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    /**
     * Format data untuk disimpan ke file database .txt
     */
    public String toFileFormat() {
        return idBarang + ";" + namaBarang + ";" + kategori + ";" + harga + ";" + stok;
    }

    public String getNama() {
        return namaBarang;
    }

    public String getId() {
        return idBarang;
    }

    @Override
    public String toString() {
        return namaBarang + " (" + kategori + ") - Rp" + harga;
    }
}