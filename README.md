# E-HARDWARE - Online Shopping with Java

Sistem belanja online berbasis Java untuk mata kuliah Praktikum Pemrograman Berorientasi Objek (PBO). Aplikasi menggunakan Java Swing sebagai GUI dan menerapkan konsep OOP, Collection, Exception Handling, serta penyimpanan data barang dalam file teks.

## Kebutuhan Sistem

- Pengguna wajib login sebelum mengakses sistem.
- Terdapat dua jenis akun: **Admin** dan **Customer**.
- Admin dapat mengelola barang dan menerima transaksi.
- Customer dapat melihat barang, menggunakan keranjang, memilih metode pembayaran, melakukan checkout, dan melihat history belanja.

## Fitur

### Akun Admin

- Login sebagai Admin.
- Melihat daftar barang elektronik.
- Menambah barang ke dalam sistem.
- Mengubah data barang yang tersedia.
- Menghapus barang dari sistem.
- Melihat daftar transaksi yang dibuat Customer.
- Menerima transaksi.
- Mengurangi stok barang setelah transaksi diterima.
- Membuat dan menampilkan invoice.
- Menambah dan menghapus akun.

### Akun Customer

- Login sebagai Customer.
- Melihat list barang yang dijual.
- Memilih barang dan jumlah pembelian.
- Menambahkan barang ke dalam keranjang.
- Mengosongkan keranjang.
- Melakukan checkout dari isi keranjang.
- Memilih metode pembayaran **QRIS**, **Bank**, atau **COD**.
- Melihat history belanja setelah transaksi diterima oleh Admin.
- Melihat detail invoice atau struk.

## Alur Aplikasi

1. Pengguna membuka aplikasi dan melakukan login.
2. Sistem memvalidasi username dan password.
3. Admin atau Customer diarahkan ke antarmuka sesuai perannya.
4. Customer melihat katalog dan memilih barang.
5. Customer memasukkan barang beserta jumlahnya ke keranjang.
6. Customer melakukan checkout dan memilih metode pembayaran.
7. Sistem membuat transaksi berstatus **Menunggu Konfirmasi**.
8. Admin melihat transaksi yang masuk.
9. Admin menerima transaksi.
10. Sistem mengurangi stok, membuat invoice, dan menambah invoice ke transaksi selesai milik Customer.
11. Customer dapat melihat riwayat belanja beserta detail struk.

## Teknologi dan Konsep PBO

- Java
- Java Swing untuk GUI
- Inheritance pada hubungan `Akun` dengan `Admin` dan `Customer`
- Abstraction pada abstract class `Pembayaran`
- Polymorphism pada implementasi QRIS, Bank, dan COD
- Encapsulation pada atribut dan method getter/setter
- Collection dengan `ArrayList`
- Exception handling pada validasi input dan proses aplikasi
- Javadoc pada class dan method dokumentasi

## Struktur Kelas Utama

```text
Main
├── LoginFrame
├── MainFrame
├── Akun
│   ├── Admin
│   └── Customer
│       └── Keranjang
├── Barang
├── ListBarang
├── Transaksi
├── Invoice
├── Pembayaran
│   ├── QRIS
│   ├── Bank
│   └── COD
├── AdminDriver
├── Customer_driver
├── AkunService
├── DataToko
└── GUI Panel
    ├── AdminBarangPanel
    ├── AdminTransaksiPanel
    ├── CustomerPanel
    └── AkunPanel
```

## Struktur Folder

```text
.
├── src/
├── database_barang.txt
├── LICENSE
└── README.md
```

## Persyaratan

- Java Development Kit (JDK) 8 atau lebih baru
- Terminal atau IDE Java
- Java Swing tersedia pada JDK

Periksa instalasi JDK:

```powershell
java -version
javac -version
```

## Menjalankan Aplikasi

Jalankan perintah berikut dari folder root proyek agar file `database_barang.txt` dapat ditemukan:

```powershell
javac src/*.java
java -cp src Main
```

## Akun Login Awal

| Peran | Username | Password |
|---|---|---|
| Admin | `admin` | `admin123` |
| Customer | `customer1` | `cust123` |

Akun awal didefinisikan pada `AkunService.java`. Akun dan transaksi disimpan dalam memori selama aplikasi berjalan, sedangkan katalog barang disimpan pada file teks.

## Database Barang

Data barang disimpan pada `database_barang.txt` menggunakan format berikut:

```text
ID Barang;Nama Barang;Kategori;Harga;Stok
```

Contoh:

```text
BRG-01;Kulkas 2 Pintu LG;Pendingin;3450000.0;9
BRG-02;Mesin Cuci Samsung Front Load;Kebersihan;4200000.0;7
```

Perubahan barang melalui menu Admin langsung memperbarui file tersebut.

## Akun dan Kontribusi Kelompok

Anggota yang tidak memiliki kontribusi harus dicoret dengan warna merah pada bagian nama atau dokumentasi presentasi.

## Pengumpulan Tugas

- Tugas dikumpulkan paling lambat **10 Desember 2026 pukul 11.00 sebelum masuk lab**.
- Classroom menerima file ZIP berisi:
  - seluruh source code;
  - file `.txt` yang berisi barang yang dijual;
  - link GitHub;
  - bukti bahwa file teks terkoneksi sebagai database aplikasi.
- Source code juga harus diunggah ke GitHub.

Repository GitHub:

<https://github.com/Azmibasri/TUGAS-UAS-PBO-E-HARDWARE-Kelompok-7>

## Kriteria Penilaian

| Bagian | Nilai |
|---|---:|
| Ketepatan waktu pengumpulan | 10 |
| Presentasi | 50 |
| Abstraction, Polymorphism, Inheritance, dan Encapsulation | 10 |
| Abstraction/Interface | 10 |
| Penggunaan Collection | 5 |
| Penggunaan Exception | 5 |
| Javadoc dan kerapian source code | 10 |

## Lisensi

Proyek menggunakan lisensi MIT. Detail tersedia pada [LICENSE](LICENSE).
