# Catatan diagram
`class-diagram-a5.drawio` berisi dua halaman yang dapat diedit di diagrams.net.
PNG domain dan lapisan disediakan sebagai pratinjau. Periksa kembali kesesuaian nama operasi/relasi dengan implementasi final sebelum presentasi; diagram ini tidak menggambarkan seluruh detail atribut privat maupun seluruh method CRUD.

## Batasan pemodelan
- Diagram domain merangkum model `Lapangan` dan `Pelanggan`.
- Diagram lapisan menggambarkan arsitektur implementasi yang ada (View, Controller, DAO JDBC, MySQL).
- `ReservasiDaoJdbc` saat ini masih berupa class konkret yang dipanggil langsung oleh form reservasi/laporan; diagram tidak mengklaim adanya interface `ReservasiDao` atau `ReservasiService`.
