# Panduan Code Review

1. Buat branch fitur dari branch integrasi yang disepakati.
2. Pastikan perubahan fokus pada satu fitur dan tidak memasukkan file lokal (`config.properties`, `target/`).
3. Jalankan `mvn clean test` dan lampirkan hasilnya pada Pull Request.
4. Jelaskan tujuan, perubahan utama, cara menguji, dan risiko.
5. Reviewer memeriksa kesesuaian requirement, validasi input, SQL `PreparedStatement`, penanganan exception, dan dampak UI.
6. Minta minimal satu anggota lain melakukan review sebelum merge sesuai aturan checkpoint.
7. Catat komentar penting dan tindak lanjutnya. Merge hanya setelah konflik selesai dan pemeriksaan lolos.
