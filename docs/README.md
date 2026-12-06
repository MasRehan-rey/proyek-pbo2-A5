# Aplikasi Reservasi Lapangan Olahraga

**Kelompok:** A5\
**Mata Kuliah:** Pemrograman Berbasis Objek 2\
**Program Studi:** Teknik Informatika\
**Fakultas:** Teknologi Informasi\
**Universitas:** UNISKA Banjarmasin

## Anggota Kelompok

  ------------------------------------------------------------------------
                    No. Nama             NPM              Peran
  --------------------- ---------------- ---------------- ----------------
                      1 Muhammad Raihan  2410010021       Ketua Kelompok /
                        Alfa Rizky                        Koordinator

                      2 Muhammad Nafis   2410010629       Analis Sistem

                      3 Riyadh           2410010510       Perancang UML
                        Rachmatullah                      dan Database

                      4 Ananda Amalia    2410010406       Dokumentasi dan
                        Putri                             Desain Antarmuka
  ------------------------------------------------------------------------

## Deskripsi Proyek

Aplikasi Reservasi Lapangan Olahraga merupakan aplikasi desktop yang
dirancang untuk membantu proses pengelolaan pemesanan lapangan olahraga.
Aplikasi ini direncanakan membantu pelanggan melihat daftar dan
ketersediaan lapangan, melakukan reservasi berdasarkan tanggal dan jam,
serta melihat atau membatalkan reservasi. Admin atau pengelola dapat
mengelola data lapangan dan pelanggan, memeriksa reservasi, serta
melihat laporan.

## Teknologi yang Digunakan

-   Java
-   Java Swing
-   NetBeans IDE
-   MySQL/MariaDB
-   JDBC (MySQL Connector/J)
-   FlatLaf

## Dokumen dan Rancangan

Dokumen kebutuhan dan desain proyek mencakup deskripsi masalah, aktor,
kebutuhan fungsional dan nonfungsional, use case diagram, skenario use
case, activity diagram, class diagram, struktur paket, serta rancangan
database.

## Deklarasi Penggunaan Kecerdasan Buatan (AI)

Dalam proses penyusunan dokumen dan rancangan awal proyek ini, kelompok
menggunakan ChatGPT sebagai alat bantu berbasis kecerdasan buatan (AI).
AI dimanfaatkan untuk membantu:

1.  Menyusun dan merapikan redaksi deskripsi serta kebutuhan sistem.
2.  Membantu menyusun skenario use case dan alur proses aplikasi.
3.  Membantu membuat rancangan awal use case diagram dalam format
    Draw.io.
4.  Memberikan saran struktur dan penyajian dokumentasi proyek.

Penggunaan AI bersifat sebagai alat bantu, bukan pengganti proses
pembelajaran maupun tanggung jawab anggota kelompok. Seluruh hasil yang
diperoleh dari AI perlu ditinjau, dipahami, disesuaikan dengan kebutuhan
tugas, dan diverifikasi oleh anggota kelompok sebelum digunakan atau
dikumpulkan.

Kelompok bertanggung jawab atas isi akhir dokumen, rancangan, serta
pengembangan aplikasi. Kelompok juga menyatakan bahwa penggunaan AI
dalam pengerjaan ini dicantumkan secara terbuka sebagai bentuk
transparansi akademik.

## Catatan

README ini menjelaskan identitas kelompok, gambaran proyek, teknologi
yang direncanakan, dan deklarasi penggunaan AI. Bagian implementasi
dapat diperbarui setelah aplikasi selesai dikembangkan.


## Implementasi yang Tersedia pada Versi Ini

- Form Master Data Lapangan menggunakan Java Swing GUI Builder (NetBeans).
- Operasi CRUD data lapangan: tambah, tampil, ubah, dan hapus.
- Validasi input ID, nama, jenis, tarif, dan status.
- Pemilihan baris tabel untuk mengisi form saat akan mengubah atau menghapus.
- Lapisan controller dan DAO dipisahkan.
- Implementasi DAO JDBC untuk tabel `lapangan`.
- Koneksi database menggunakan konfigurasi terpusat pada `config/Database.java`.

**Batasan versi:** modul login admin, CRUD pelanggan, transaksi reservasi, pemeriksaan bentrok jadwal, dan laporan belum diimplementasikan pada versi kode ini. Kebutuhan tersebut tetap tercantum sebagai target pada dokumen kebutuhan dan perlu dikerjakan pada tahap pengembangan berikutnya. Implementasi DAO memori yang sudah ada dipertahankan untuk kebutuhan latihan/pengujian, sedangkan aplikasi utama menggunakan DAO JDBC.

## Cara Menjalankan

1. Jalankan MySQL/MariaDB melalui XAMPP.
2. Buka phpMyAdmin dan impor file `reservasi_lapangan.sql`. File tersebut membuat struktur database `reservasi_lapangan`.
3. Pastikan tabel `lapangan` tersedia.
4. Buka folder proyek sebagai Maven Project di NetBeans.
5. Pastikan JDK 25 terpasang (sesuai konfigurasi `maven.compiler.release`).
6. Pada NetBeans, klik kanan proyek lalu pilih **Clean and Build**.
7. Jalankan `id.ac.uniska.pbo2.proyek.pbo2.a5.Main`.

### Konfigurasi koneksi

Default koneksi pada `config/Database.java`:
- URL: `jdbc:mysql://localhost:3306/reservasi_lapangan`
- Username: `root`
- Password: kosong

Jika konfigurasi MySQL berbeda, jalankan aplikasi dengan system properties Java:
- `-Ddb.url=jdbc:mysql://HOST:PORT/reservasi_lapangan`
- `-Ddb.user=USERNAME`
- `-Ddb.password=PASSWORD`

### Catatan penggunaan form

ID lapangan diisi manual dan harus unik. Tarif diisi sebagai angka, misalnya `50000`. Status dipilih dari pilihan yang tersedia. Data tersimpan di database MySQL/MariaDB, bukan hanya di memori.
