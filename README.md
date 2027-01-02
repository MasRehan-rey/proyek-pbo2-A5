# Aplikasi Reservasi Lapangan Olahraga — Kelompok A5

Aplikasi desktop untuk pengelolaan data lapangan, pelanggan, reservasi, dan laporan. Dibangun menggunakan Java Swing (form NetBeans GUI Builder), Maven, MySQL, JDBC, dan FlatLaf.

## Fitur
- Login admin menggunakan hash SHA-256 yang disimpan pada tabel `admin`.
- CRUD master lapangan dan pelanggan.
- Pembuatan reservasi dengan validasi jam serta pemeriksaan bentrok jadwal.
- Perubahan status reservasi: Menunggu, Dikonfirmasi, Dibatalkan, dan Selesai.
- Laporan JOIN berdasarkan rentang tanggal dan status.
- Rekap reservasi per lapangan dengan agregasi `GROUP BY`.
- Ekspor CSV dan cetak laporan.

## Persyaratan
- JDK 25 (sesuai konfigurasi compiler proyek).
- Apache Maven 3.9 atau lebih baru.
- MySQL 8.0 atau kompatibel.
- NetBeans direkomendasikan untuk mengedit form `.java` dan `.form`.

## Instalasi database
1. Jalankan MySQL.
2. Import `reservasi_lapangan.sql` melalui phpMyAdmin atau MySQL Workbench.
3. Pastikan database `reservasi_lapangan` dan tabel `admin`, `lapangan`, `pelanggan`, serta `reservasi` berhasil dibuat.

## Konfigurasi koneksi
1. Salin `config.example.properties` menjadi `config.properties` di folder root proyek.
2. Sesuaikan `db.url`, `db.username`, dan `db.password`.
3. `config.properties` sengaja diabaikan Git. Jangan commit kredensial pribadi.

Contoh konfigurasi:
```properties
db.url=jdbc:mysql://localhost:3306/reservasi_lapangan?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true
db.username=root
db.password=
```

## Akun awal
SQL menyediakan akun awal `admin` dengan password `admin123` untuk pengujian lokal. Ganti password setelah instalasi dan jangan gunakan akun contoh pada lingkungan produksi. Password disimpan sebagai SHA-256; untuk penggunaan nyata, migrasikan ke algoritma password hashing khusus seperti bcrypt atau Argon2.

## Menjalankan dari NetBeans
1. Pilih **File → Open Project**, lalu pilih folder proyek.
2. Tunggu Maven mengunduh dependensi.
3. Pastikan MySQL aktif dan `config.properties` sudah benar.
4. Jalankan class `id.ac.uniska.pbo2.proyek.pbo2.a5.ProyekPbo2A5`.

## Perintah Maven
```bash
mvn clean test
mvn clean package
```
JAR berisi dependensi dibuat di `target/proyek-pbo2-A5-1.0.0.jar` setelah `mvn clean package`. Jalankan:
```bash
java -jar target/proyek-pbo2-A5-1.0.0.jar
```
Aplikasi tetap memerlukan server MySQL dan file konfigurasi eksternal.

## Struktur package utama
- `model/` — objek domain Lapangan dan Pelanggan.
- `dao/` — kontrak akses data master.
- `dao/jdbc/` — implementasi JDBC untuk master dan reservasi.
- `dao/memori/` — implementasi DAO berbasis memori untuk latihan/pengujian.
- `controller/` — validasi dan koordinasi aksi master.
- `service/` — layanan autentikasi.
- `view/` — antarmuka Swing dan form NetBeans.
- `config/` — konfigurasi koneksi database.
- `exception/` — exception aplikasi dan validasi reservasi.
- `util/` — aturan validasi yang dapat diuji tanpa database.

## Pengujian
Jalankan `mvn test`. Test otomatis yang tersedia mencakup operasi DAO memori lapangan serta aturan validasi input dan perhitungan biaya reservasi. Pengujian integrasi MySQL perlu dilakukan dengan database yang aktif.

## Kontributor
Isi nama dan kontribusi setiap anggota sesuai pembagian kerja dan riwayat Pull Request aktual sebelum pengumpulan. Jangan mengklaim review atau kontribusi yang tidak dilakukan.
