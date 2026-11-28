/**
 * Merepresentasikan item elektronik rumah tangga pada toko E-HARDWARE.
 */
public class Barang {
    private String idBarang;
    private String namaBarang;
    private String kategori; // Contoh: Dapur, Pendingin, Kebersihan
    private double harga;
    private int stok;

    /**
     * Membuat barang dengan identitas, kategori, harga, dan stok.
     *
     * @param idBarang ID barang
     * @param namaBarang nama barang
     * @param kategori kategori barang
     * @param harga harga satuan barang
     * @param stok jumlah stok barang
     */
    public Barang(String idBarang, String namaBarang, String kategori, double harga, int stok) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter
    /**
     * Mengambil ID barang.
     *
     * @return ID barang
     */
    public String getIdBarang() { return idBarang; }
    /**
     * Mengambil nama barang.
     *
     * @return nama barang
     */
    public String getNamaBarang() { return namaBarang; }
    /**
     * Mengubah nama barang.
     *
     * @param namaBarang nama barang baru
     */
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    /**
     * Mengambil kategori barang.
     *
     * @return kategori barang
     */
    public String getKategori() { return kategori; }
    /**
     * Mengubah kategori barang.
     *
     * @param kategori kategori baru
     */
    public void setKategori(String kategori) { this.kategori = kategori; }
    /**
     * Mengambil harga satuan barang.
     *
     * @return harga barang
     */
    public double getHarga() { return harga; }
    /**
     * Mengubah harga satuan barang.
     *
     * @param harga harga baru
     */
    public void setHarga(double harga) { this.harga = harga; }
    /**
     * Mengambil jumlah stok barang.
     *
     * @return jumlah stok
     */
    public int getStok() { return stok; }
    /**
     * Mengubah jumlah stok barang.
     *
     * @param stok jumlah stok baru
     */
    public void setStok(int stok) { this.stok = stok; }

    /**
     * Menghasilkan format data untuk disimpan ke file database teks.
     *
     * @return data barang dengan setiap kolom dipisahkan titik koma
     */
    public String toFileFormat() {
        return idBarang + ";" + namaBarang + ";" + kategori + ";" + harga + ";" + stok;
    }

    /**
     * Mengambil nama barang.
     *
     * @return nama barang
     */
    public String getNama() {
        return namaBarang;
    }

    /**
     * Mengambil ID barang.
     *
     * @return ID barang
     */
    public String getId() {
        return idBarang;
    }

    /**
     * Menghasilkan representasi teks barang untuk ditampilkan.
     *
     * @return nama, kategori, dan harga barang
     */
    @Override
    public String toString() {
        return namaBarang + " (" + kategori + ") - Rp" + harga;
    }
}