# Struktur dan desain aplikasi

## Package
`id.ac.uniska.pbo2.proyek.pbo2.a5` berisi launcher aplikasi. Subpackage `model`, `dao`, `dao.memori`, `controller`, `service`, `config`, `util`, dan `view` memisahkan tanggung jawab data, akses data, logika, autentikasi, konfigurasi, utilitas, dan antarmuka.

## Alur CRUD Master Lapangan
View `FormMasterLapangan` menerima `LapanganController`. Controller memvalidasi masukan dan meneruskan operasi ke kontrak `LapanganDao`. Implementasi `LapanganDaoMemori` menyimpan objek dalam `LinkedHashMap`.

## Diagram kelas ringkas
```mermaid
classDiagram
 class Lapangan
 class Pelanggan
 class LapanganDao
 class PelangganDao
 class LapanganDaoMemori
 class PelangganDaoMemori
 class LapanganController
 class PelangganController
 LapanganDao <|.. LapanganDaoMemori
 PelangganDao <|.. PelangganDaoMemori
 LapanganController --> LapanganDao
 PelangganController --> PelangganDao
 LapanganDaoMemori --> Lapangan
 PelangganDaoMemori --> Pelanggan
```
