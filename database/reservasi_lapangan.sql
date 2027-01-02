CREATE DATABASE IF NOT EXISTS reservasi_lapangan CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE reservasi_lapangan;
CREATE TABLE IF NOT EXISTS lapangan (
 id_lapangan INT AUTO_INCREMENT PRIMARY KEY,
 nama VARCHAR(100) NOT NULL,
 jenis VARCHAR(50) NOT NULL,
 tarif_per_jam DECIMAL(12,2) NOT NULL,
 status ENUM('Tersedia','Tidak Tersedia') NOT NULL DEFAULT 'Tersedia'
);
CREATE TABLE IF NOT EXISTS pelanggan (
 id_pelanggan INT AUTO_INCREMENT PRIMARY KEY,
 nama VARCHAR(100) NOT NULL,
 no_telepon VARCHAR(20) NOT NULL,
 email VARCHAR(100)
);
CREATE TABLE IF NOT EXISTS reservasi (
 id_reservasi INT AUTO_INCREMENT PRIMARY KEY,
 id_lapangan INT NOT NULL,
 id_pelanggan INT NOT NULL,
 tanggal DATE NOT NULL,
 jam_mulai TIME NOT NULL,
 jam_selesai TIME NOT NULL,
 total_biaya DECIMAL(12,2) NOT NULL,
 status ENUM('Menunggu','Dikonfirmasi','Selesai','Dibatalkan') NOT NULL DEFAULT 'Menunggu',
 CONSTRAINT fk_reservasi_lapangan FOREIGN KEY (id_lapangan) REFERENCES lapangan(id_lapangan),
 CONSTRAINT fk_reservasi_pelanggan FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id_pelanggan),
 CONSTRAINT chk_jam CHECK (jam_selesai > jam_mulai)
);

CREATE TABLE IF NOT EXISTS admin (
 id_admin INT AUTO_INCREMENT PRIMARY KEY,
 username VARCHAR(50) NOT NULL UNIQUE,
 password_hash CHAR(64) NOT NULL
);
INSERT INTO admin(username,password_hash) VALUES('admin', SHA2('admin123',256))
ON DUPLICATE KEY UPDATE username=VALUES(username);
