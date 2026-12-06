-- ============================================================
-- DATABASE PROYEK PBO 2 KELOMPOK A5
-- Sistem Informasi Reservasi Lapangan Olahraga
-- Sesuai model Java Lapangan dan Pelanggan pada project A5.
--
-- PERINGATAN:
-- Skrip ini menghapus database reservasi_lapangan jika sudah ada,
-- lalu membuat ulang seluruh tabel dan data contoh.
-- Backup database lama sebelum menjalankan skrip ini.
-- ============================================================

DROP DATABASE IF EXISTS reservasi_lapangan;
CREATE DATABASE reservasi_lapangan
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
USE reservasi_lapangan;

-- ------------------------------------------------------------
-- TABEL ADMIN
-- ------------------------------------------------------------
CREATE TABLE admin (
    id_admin INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    PRIMARY KEY (id_admin),
    UNIQUE KEY uk_admin_username (username)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- MASTER 1: LAPANGAN
-- ------------------------------------------------------------
CREATE TABLE lapangan (
    id_lapangan INT NOT NULL AUTO_INCREMENT,
    nama VARCHAR(100) NOT NULL,
    jenis VARCHAR(50) NOT NULL,
    tarif_per_jam DECIMAL(12,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    PRIMARY KEY (id_lapangan),
    CONSTRAINT chk_lapangan_tarif CHECK (tarif_per_jam >= 0),
    CONSTRAINT chk_lapangan_status CHECK (status IN ('Tersedia', 'Tidak Tersedia'))
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- MASTER 2: PELANGGAN
-- ------------------------------------------------------------
CREATE TABLE pelanggan (
    id_pelanggan INT NOT NULL AUTO_INCREMENT,
    nama VARCHAR(100) NOT NULL,
    no_telepon VARCHAR(20) DEFAULT NULL,
    email VARCHAR(100) DEFAULT NULL,
    PRIMARY KEY (id_pelanggan)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- TABEL TRANSAKSI: RESERVASI
-- ------------------------------------------------------------
CREATE TABLE reservasi (
    id_reservasi INT NOT NULL AUTO_INCREMENT,
    id_lapangan INT NOT NULL,
    id_pelanggan INT NOT NULL,
    tanggal DATE NOT NULL,
    jam_mulai TIME NOT NULL,
    jam_selesai TIME NOT NULL,
    total_biaya DECIMAL(12,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    PRIMARY KEY (id_reservasi),
    KEY idx_reservasi_lapangan (id_lapangan),
    KEY idx_reservasi_pelanggan (id_pelanggan),
    CONSTRAINT fk_reservasi_lapangan
        FOREIGN KEY (id_lapangan) REFERENCES lapangan (id_lapangan)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_reservasi_pelanggan
        FOREIGN KEY (id_pelanggan) REFERENCES pelanggan (id_pelanggan)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_reservasi_jam CHECK (jam_selesai > jam_mulai),
    CONSTRAINT chk_reservasi_biaya CHECK (total_biaya >= 0)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- DATA CONTOH ADMIN
-- Password contoh: admin123
-- Disimpan sebagai SHA-256, bukan teks biasa.
-- ------------------------------------------------------------
INSERT INTO admin (username, password_hash) VALUES
('admin', SHA2('admin123', 256));

-- ------------------------------------------------------------
-- DATA CONTOH MASTER LAPANGAN (MINIMAL 5 BARIS)
-- ------------------------------------------------------------
INSERT INTO lapangan (id_lapangan, nama, jenis, tarif_per_jam, status) VALUES
(1, 'Lapangan Futsal A', 'Futsal', 150000.00, 'Tersedia'),
(2, 'Lapangan Futsal B', 'Futsal', 125000.00, 'Tersedia'),
(3, 'Lapangan Badminton A', 'Badminton', 50000.00, 'Tersedia'),
(4, 'Lapangan Basket', 'Basket', 100000.00, 'Tidak Tersedia'),
(5, 'Lapangan Voli', 'Voli', 75000.00, 'Tersedia');

-- ------------------------------------------------------------
-- DATA CONTOH MASTER PELANGGAN (MINIMAL 5 BARIS)
-- ------------------------------------------------------------
INSERT INTO pelanggan (id_pelanggan, nama, no_telepon, email) VALUES
(1, 'Andi Saputra', '081234567801', 'andi@example.com'),
(2, 'Budi Santoso', '081234567802', 'budi@example.com'),
(3, 'Citra Lestari', '081234567803', 'citra@example.com'),
(4, 'Dewi Anggraini', '081234567804', 'dewi@example.com'),
(5, 'Eko Pratama', '081234567805', 'eko@example.com');

-- ------------------------------------------------------------
-- DATA CONTOH RESERVASI
-- ------------------------------------------------------------
INSERT INTO reservasi
(id_reservasi, id_lapangan, id_pelanggan, tanggal, jam_mulai, jam_selesai, total_biaya, status)
VALUES
(1, 1, 1, '2026-12-10', '08:00:00', '09:00:00', 150000.00, 'Dikonfirmasi'),
(2, 3, 2, '2026-12-10', '10:00:00', '12:00:00', 100000.00, 'Dikonfirmasi'),
(3, 2, 3, '2026-12-11', '16:00:00', '17:00:00', 125000.00, 'Menunggu'),
(4, 5, 4, '2026-12-12', '19:00:00', '20:00:00', 75000.00, 'Selesai'),
(5, 1, 5, '2026-12-13', '09:00:00', '11:00:00', 300000.00, 'Menunggu');

-- ------------------------------------------------------------
-- VERIFIKASI JUMLAH DATA
-- ------------------------------------------------------------
SELECT 'lapangan' AS nama_tabel, COUNT(*) AS jumlah_data FROM lapangan
UNION ALL
SELECT 'pelanggan', COUNT(*) FROM pelanggan
UNION ALL
SELECT 'reservasi', COUNT(*) FROM reservasi
UNION ALL
SELECT 'admin', COUNT(*) FROM admin;
