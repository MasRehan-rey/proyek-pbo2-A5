# Aplikasi Reservasi Lapangan Olahraga — Kelompok A5

Aplikasi desktop Java Swing, Maven, MySQL dan FlatLaf.

## Kebutuhan
- JDK 25
- Apache Maven 3.9+
- MySQL 8.0+
- NetBeans (opsional, untuk GUI Builder)

## Setup database
1. Jalankan MySQL.
2. Buka phpMyAdmin atau MySQL Workbench.
3. Import file `reservasi_lapangan.sql`. Script membuat database `reservasi_lapangan`, tabel `admin`, `lapangan`, `pelanggan`, `reservasi`, serta akun admin awal.
4. Konfigurasi koneksi pada `config.properties` (default: localhost:3306, database reservasi_lapangan, user root, password kosong).

Akun awal: **admin** / **admin123**. Password disimpan sebagai SHA-256 di tabel admin.

## Menjalankan
```bash
mvn clean compile
mvn exec:java
```
Atau buka sebagai Maven Project di NetBeans, lalu Run Project. Main class: `id.ac.uniska.pbo2.proyek.pbo2.a5.ProyekPbo2A5`.

## Fitur yang terhubung ke MySQL
- Login admin melalui tabel `admin`.
- Master lapangan: tambah, tampil, ubah, hapus.
- Master pelanggan: tambah, tampil, ubah, hapus, pencarian.
- Reservasi: pilihan lapangan/pelanggan, validasi bentrok jadwal, simpan reservasi, konfirmasi, pembatalan, penyelesaian.
<<<<<<< HEAD
- Laporan: filter rentang tanggal/status, ekspor CSV, cetak.
=======
- Laporan: filter rentang tanggal/status, ekspor CSV, cetak. Rekap per lapangan saat ini menghitung semua tanggal.
>>>>>>> 10a9d53 (bagian ananda)

## Teknologi UI
FlatLaf `FlatLightLaf` diaktifkan dari class utama sebelum seluruh Swing form dibuat. File GUI Builder `.form` dipertahankan.

## Catatan
`config.properties` berisi konfigurasi lokal dan diabaikan Git. Jangan commit password database. Jika akun MySQL kamu memiliki password, isi `db.password`.
<<<<<<< HEAD
=======

## Cara memakai
1. Login sebagai admin.
2. **Data Lapangan**: tambah lapangan beserta tarif per jam.
3. **Data Pelanggan**: isi nama dan nomor telepon (email boleh kosong), lalu tekan Tambah.
4. **Transaksi Reservasi**: pilih lapangan dan pelanggan, isi tanggal (dd/MM/yyyy) dan jam (HH:mm), tekan Cek Ketersediaan, lalu Simpan Reservasi. Pilih baris di tabel untuk Konfirmasi, Batalkan, atau Selesaikan.
5. **Laporan**: isi rentang tanggal (dd/MM/yyyy) dan status, tekan Tampilkan, lalu Ekspor CSV atau Cetak bila perlu.

## Test dan build
```bash
mvn clean test
mvn clean package
```
JAR hasil build belum bisa dijalankan dengan `java -jar` karena konfigurasi Maven Shade belum ditambahkan. Untuk sementara gunakan `mvn exec:java`.

## Struktur package
`config`, `controller`, `dao` (`jdbc`, `memori`), `model`, `service`, `util`, `view`.

## Anggota kelompok A5
| Nama | NIM | Bagian (sesuai pembagian) |
|---|---|---|
| Muhammad Nafis | 2410010629 | Model dan controller |
| Muhammad Raihan Alfa Rizky | 2410010021 | DAO, JDBC, data laporan |
| Riyadh Rachmatullah | 2410010510 | Database, exception, login, build |
| Ananda Amalia Putri | 2410010406 | GUI, uji kegunaan, dokumentasi |

## Dokumen
- [Lembar uji kegunaan](docs/Uji_Kegunaan_A5.docx) (rencana, belum dilaksanakan)
- [Deklarasi AI dan kontribusi](docs/Deklarasi_AI_dan_Kontribusi.md)
>>>>>>> 10a9d53 (bagian ananda)
