import java.io.*;
import java.util.ArrayList;

/**
 * Mengelola daftar barang E-HARDWARE dan sinkronisasi dengan file .txt.
 */
public class ListBarang {
    private ArrayList<Barang> barang;
    private final String FILE_PATH = "database_barang.txt";

    /**
     * Membuat katalog barang dan memuat data yang tersimpan.
     */
    public ListBarang() {
        this.barang = new ArrayList<>();
        muatDariFile();
    }

    /**
     * Mengambil daftar barang katalog.
     *
     * @return daftar barang
     */
    public ArrayList<Barang> getBarang() {
        return barang;
    }

    /**
     * Menambahkan barang ke katalog dan menyimpan perubahan.
     *
     * @param b barang yang akan ditambahkan
     */
    public void tambahBarang(Barang b) {
        barang.add(b);
        simpanKeFile();
    }

    /**
     * Menghapus barang berdasarkan indeks dan menyimpan perubahan.
     *
     * @param index indeks barang yang akan dihapus
     * @throws IndexOutOfBoundsException jika indeks berada di luar daftar
     */
    public void hapusBarang(int index) throws IndexOutOfBoundsException {
        barang.remove(index);
        simpanKeFile();
    }

    /**
     * Mengganti barang pada indeks tertentu dan menyimpan perubahan.
     *
     * @param index indeks barang yang akan diganti
     * @param barangBaru data barang pengganti
     * @throws IndexOutOfBoundsException jika indeks berada di luar daftar
     */
    public void editBarang(int index, Barang barangBaru) throws IndexOutOfBoundsException {
        barang.set(index, barangBaru);
        simpanKeFile();
    }

    /**
     * Menyimpan seluruh daftar barang ke file teks.
     */
    public void simpanKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Barang b : barang) {
                writer.write(b.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Gagal menyimpan data barang: " + e.getMessage());
        }
    }

    /**
     * Memuat data barang dari file teks ke dalam katalog.
     */
    public void muatDariFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        barang.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 5) {
                    barang.add(new Barang(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4])
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Gagal memuat database barang: " + e.getMessage());
        }
    }
}