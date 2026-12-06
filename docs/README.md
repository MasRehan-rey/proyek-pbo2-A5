# Aplikasi Reservasi Lapangan Olahraga

**Kelompok:** A5  
**Mata Kuliah:** Pemrograman Berbasis Objek 2  
**Program Studi:** Teknik Informatika  
**Fakultas:** Teknologi Informasi  
**Universitas:** UNISKA Banjarmasin

---

## Anggota Kelompok

| No. | Nama | NPM | Peran |
|---|---|---|---|
| 1 | Muhammad Raihan Alfa Rizky | 2410010021 | Ketua Kelompok / Koordinator |
| 2 | Muhammad Nafis | 2410010629 | Analis Sistem |
| 3 | Riyadh Rachmatullah | 2410010510 | Perancang UML dan Database |
| 4 | Ananda Amalia Putri | 2410010406 | Dokumentasi dan Desain Antarmuka |

## Deskripsi Proyek

Aplikasi Reservasi Lapangan Olahraga merupakan aplikasi desktop yang dirancang untuk membantu proses pengelolaan pemesanan lapangan olahraga.

Aplikasi ini direncanakan membantu pelanggan melihat daftar dan ketersediaan lapangan, melakukan reservasi berdasarkan tanggal dan jam, serta melihat atau membatalkan reservasi.

Admin atau pengelola dapat mengelola data lapangan dan pelanggan, memeriksa reservasi, serta melihat laporan.

## Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java
- **Antarmuka:** Java Swing
- **IDE:** NetBeans IDE
- **Database:** MySQL
- **Database Connector:** MySQL Connector/J
- **Build Management:** Apache Maven
- **GUI Library:** FlatLaf

## Struktur Proyek

Struktur package utama aplikasi:

```text
proyek-pbo2-A5/
├── src/
│   └── main/
│       └── java/
│           └── id/ac/uniska/pbo2/proyek/pbo2/a5/
│               ├── config/
│               │   └── Database.java
│               ├── controller/
│               │   └── LapanganController.java
│               ├── dao/
│               │   ├── LapanganDao.java
│               │   ├── PelangganDao.java
│               │   └── memori/
│               │       ├── LapanganDaoMemori.java
│               │       └── PelangganDaoMemori.java
│               ├── model/
│               │   ├── Lapangan.java
│               │   └── Pelanggan.java
│               ├── view/
│               ├── Main.java
│               └── UjiKoneksi.java
├── config.example.properties
├── config.properties
├── .gitignore
├── pom.xml
├── reservasi_lapangan.sql
└── README.md
```

## Dokumen dan Rancangan

Dokumen dan rancangan proyek mencakup:

- Deskripsi masalah.
- Identifikasi aktor.
- Kebutuhan fungsional dan nonfungsional.
- Use Case Diagram.
- Skenario Use Case.
- Activity Diagram.
- Class Diagram.
- Struktur package.
- Rancangan database.

## Struktur Database

Database yang digunakan bernama `reservasi_lapangan`.

Database disiapkan menggunakan skrip SQL `reservasi_lapangan.sql` yang berisi tabel-tabel berikut:

| Nama Tabel | Keterangan |
|---|---|
| `admin` | Menyimpan data akun administrator. |
| `lapangan` | Menyimpan data master lapangan olahraga. |
| `pelanggan` | Menyimpan data master pelanggan. |
| `reservasi` | Menyimpan data transaksi reservasi lapangan. |

Skrip database mencakup pembuatan tabel, relasi antartabel, serta data contoh untuk keperluan pengujian.

## Konfigurasi Database

Aplikasi menggunakan file konfigurasi untuk memisahkan informasi koneksi database dari kode program.

File `config.example.properties` digunakan sebagai contoh konfigurasi yang dapat disimpan di repository.

Contoh konfigurasi:

```properties
db.url=jdbc:mysql://localhost:3306/reservasi_lapangan?useSSL=false&serverTimezone=Asia/Jakarta
db.username=root
db.password=
```

File `config.properties` digunakan untuk konfigurasi lokal masing-masing pengguna dan tidak boleh diunggah ke repository karena dapat berisi informasi kredensial database.

File tersebut telah dicantumkan dalam `.gitignore`.

## Pengujian Koneksi Database

Pengujian koneksi database dilakukan menggunakan class `UjiKoneksi.java`.

Class ini memanfaatkan `Database.java` untuk membuka koneksi ke MySQL dan memeriksa informasi database serta driver yang digunakan.

Pengujian dilakukan untuk memastikan aplikasi Java dapat terhubung dengan database `reservasi_lapangan`.

## Persiapan Praktikum Pertemuan 11 (P11)

Persiapan proyek kelompok untuk P11 meliputi:

1. Menyiapkan skrip SQL untuk membuat database dan tabel.
2. Menyiapkan tabel master beserta data contoh.
3. Menentukan primary key, foreign key, dan unique constraint sesuai rancangan database.
4. Menyiapkan konfigurasi koneksi database.
5. Memisahkan konfigurasi contoh dan konfigurasi lokal.
6. Menyiapkan class pengelola koneksi database `Database.java`.
7. Membuat class `UjiKoneksi.java` untuk menguji koneksi JDBC.
8. Menyiapkan repository agar file konfigurasi yang berisi kredensial tidak ikut diunggah.

Setiap anggota kelompok perlu menjalankan skrip database dan melakukan pengujian koneksi pada perangkat masing-masing.

## Deklarasi Penggunaan Kecerdasan Buatan (AI)

Dalam proses pengerjaan proyek Aplikasi Reservasi Lapangan Olahraga, kelompok menggunakan ChatGPT sebagai alat bantu berbasis kecerdasan buatan (AI).

AI dimanfaatkan untuk membantu beberapa aktivitas pengerjaan proyek, antara lain:

1. **Penyusunan Dokumentasi:** Membantu menyusun dan merapikan redaksi deskripsi proyek, kebutuhan sistem, dan dokumentasi README.
2. **Perancangan Sistem:** Memberikan saran dalam penyusunan skenario Use Case, alur proses aplikasi, dan rancangan awal diagram menggunakan Draw.io.
3. **Perancangan Database:** Membantu memberikan masukan mengenai struktur tabel, relasi database, primary key, foreign key, dan unique constraint.
4. **Implementasi JDBC:** Memberikan panduan dalam konfigurasi koneksi database MySQL menggunakan Java, MySQL Connector/J, serta pengelolaan koneksi melalui `Database.java`.
5. **Pengujian dan Pemecahan Masalah:** Membantu menganalisis pesan kesalahan, memberikan saran perbaikan kode, dan membimbing proses pengujian koneksi database.
6. **Dokumentasi Teknis:** Membantu menyusun penjelasan struktur proyek, konfigurasi database, dan langkah-langkah pengembangan aplikasi.

Penggunaan AI bersifat sebagai alat bantu dalam proses pembelajaran dan pengembangan proyek, bukan sebagai pengganti pemahaman maupun tanggung jawab anggota kelompok.

Setiap hasil yang diperoleh dari AI perlu ditinjau, dipahami, disesuaikan dengan kebutuhan proyek, dan diverifikasi oleh anggota kelompok sebelum digunakan atau dikumpulkan.

Kelompok bertanggung jawab sepenuhnya terhadap isi akhir dokumentasi, rancangan sistem, kode program, serta hasil pengembangan aplikasi.

Penggunaan AI dicantumkan secara terbuka sebagai bentuk transparansi dan tanggung jawab akademik.

## Catatan Pengembangan

Proyek ini dikembangkan secara bertahap sesuai dengan materi dan target praktikum Pemrograman Berbasis Objek 2.

Dokumentasi README akan diperbarui mengikuti perkembangan implementasi, pengujian, dan penyelesaian fitur aplikasi.

---

**Repository:** [proyek-pbo2-A5](https://github.com/MasRehan-rey/proyek-pbo2-A5)
