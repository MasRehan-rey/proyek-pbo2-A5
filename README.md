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
- Laporan: filter rentang tanggal/status, ekspor CSV, cetak.

## Teknologi UI
FlatLaf `FlatLightLaf` diaktifkan dari class utama sebelum seluruh Swing form dibuat. File GUI Builder `.form` dipertahankan.

## Catatan
`config.properties` berisi konfigurasi lokal dan diabaikan Git. Jangan commit password database. Jika akun MySQL kamu memiliki password, isi `db.password`.
