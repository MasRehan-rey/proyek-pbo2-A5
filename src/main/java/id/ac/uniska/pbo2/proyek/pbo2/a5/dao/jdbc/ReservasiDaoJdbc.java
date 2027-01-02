
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.exception.DataAksesException;
import id.ac.uniska.pbo2.proyek.pbo2.a5.util.ValidasiReservasi;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.*;
import java.time.*;
import java.util.*;

/**
 * JDBC operations for reservations, schedule validation,
 * reporting, and field recap.
 */
public class ReservasiDaoJdbc {
    private static final Logger LOGGER = Logger.getLogger(ReservasiDaoJdbc.class.getName());

    // =========================================
    // DATA PILIHAN
    // =========================================

    public record Pilihan(int id, String nama) {

        @Override
        public String toString() {
            return nama + " (#" + id + ")";
        }
    }

    public List<Pilihan> lapangan() {
        return pilihan(
            "SELECT id_lapangan, nama FROM lapangan "
            + "WHERE status='Tersedia' ORDER BY nama"
        );
    }

    public List<Pilihan> pelanggan() {
        return pilihan(
            "SELECT id_pelanggan, nama FROM pelanggan ORDER BY nama"
        );
    }

    private List<Pilihan> pilihan(String sql) {
        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            ResultSet r = p.executeQuery()
        ) {
            List<Pilihan> hasil = new ArrayList<>();

            while (r.next()) {
                hasil.add(new Pilihan(
                    r.getInt(1),
                    r.getString(2)
                ));
            }

            return hasil;

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // CEK KETERSEDIAAN JADWAL
    // =========================================

    public boolean tersedia(
        int lap,
        LocalDate tanggal,
        LocalTime mulai,
        LocalTime selesai
    ) {
        String sql = """
            SELECT COUNT(*)
            FROM reservasi
            WHERE id_lapangan = ?
              AND tanggal = ?
              AND status <> 'Dibatalkan'
              AND jam_mulai < ?
              AND jam_selesai > ?
            """;

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql)
        ) {
            p.setInt(1, lap);
            p.setDate(2, java.sql.Date.valueOf(tanggal));
            p.setTime(3, Time.valueOf(selesai));
            p.setTime(4, Time.valueOf(mulai));

            try (ResultSet r = p.executeQuery()) {
                r.next();
                return r.getInt(1) == 0;
            }

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // TAMBAH RESERVASI
    // =========================================

    public void tambah(
        int lap,
        int pelanggan,
        LocalDate tanggal,
        LocalTime mulai,
        LocalTime selesai
    ) {
        ValidasiReservasi.validasi(lap, pelanggan, tanggal, mulai, selesai);

        if (!tersedia(lap, tanggal, mulai, selesai)) {
            throw new IllegalArgumentException(
                "Jadwal lapangan sudah terisi."
            );
        }

        // Menghitung durasi menggunakan Java
        long durasiMenit = Duration.between(
            mulai,
            selesai
        ).toMinutes();

        java.math.BigDecimal durasiJam =
            java.math.BigDecimal.valueOf(durasiMenit)
                .divide(
                    java.math.BigDecimal.valueOf(60),
                    4,
                    java.math.RoundingMode.HALF_UP
                );

        String sql = """
            INSERT INTO reservasi (
                id_lapangan,
                id_pelanggan,
                tanggal,
                jam_mulai,
                jam_selesai,
                total_biaya,
                status
            )
            SELECT
                ?,
                ?,
                ?,
                ?,
                ?,
                l.tarif_per_jam * ?,
                'Menunggu'
            FROM lapangan l
            WHERE l.id_lapangan = ?
            """;

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql)
        ) {
            p.setInt(1, lap);
            p.setInt(2, pelanggan);
            p.setDate(3, java.sql.Date.valueOf(tanggal));
            p.setTime(4, Time.valueOf(mulai));
            p.setTime(5, Time.valueOf(selesai));
            p.setBigDecimal(6, durasiJam);
            p.setInt(7, lap);

            int hasil = p.executeUpdate();

            if (hasil == 0) {
                throw new IllegalArgumentException(
                    "Lapangan tidak ditemukan."
                );
            }

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // DAFTAR RESERVASI
    // =========================================

    public List<Object[]> daftar() {
        String sql = """
            SELECT
                r.id_reservasi,
                l.nama,
                p.nama,
                r.tanggal,
                r.jam_mulai,
                r.jam_selesai,
                r.total_biaya,
                r.status
            FROM reservasi r
            JOIN lapangan l
                ON l.id_lapangan = r.id_lapangan
            JOIN pelanggan p
                ON p.id_pelanggan = r.id_pelanggan
            ORDER BY r.tanggal DESC, r.jam_mulai
            """;

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            ResultSet r = p.executeQuery()
        ) {
            List<Object[]> hasil = new ArrayList<>();

            while (r.next()) {
                hasil.add(new Object[]{
                    r.getInt(1),
                    r.getString(2),
                    r.getString(3),
                    r.getDate(4),
                    r.getTime(5),
                    r.getTime(6),
                    r.getBigDecimal(7),
                    r.getString(8)
                });
            }

            return hasil;

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // MENGUBAH STATUS RESERVASI
    // =========================================

    public void status(int id, String status) {
        if (!List.of(
            "Dikonfirmasi",
            "Dibatalkan",
            "Selesai"
        ).contains(status)) {
            throw new IllegalArgumentException(
                "Status tidak valid."
            );
        }

        String sql =
            "UPDATE reservasi SET status=? WHERE id_reservasi=?";

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql)
        ) {
            p.setString(1, status);
            p.setInt(2, id);

            if (p.executeUpdate() == 0) {
                throw new IllegalArgumentException(
                    "Reservasi tidak ditemukan."
                );
            }

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // DATA LAPORAN BERDASARKAN TANGGAL DAN STATUS
    // =========================================

    public List<Object[]> laporan(
        LocalDate dari,
        LocalDate sampai,
        String status
    ) {
        String sql = """
            SELECT
                r.id_reservasi,
                l.nama,
                p.nama,
                r.tanggal,
                r.jam_mulai,
                r.jam_selesai,
                r.total_biaya,
                r.status
            FROM reservasi r
            JOIN lapangan l
                ON l.id_lapangan = r.id_lapangan
            JOIN pelanggan p
                ON p.id_pelanggan = r.id_pelanggan
            WHERE r.tanggal BETWEEN ? AND ?
              AND (? = 'Semua' OR r.status = ?)
            ORDER BY r.tanggal DESC, r.jam_mulai
            """;

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql)
        ) {
            p.setDate(1, java.sql.Date.valueOf(dari));
            p.setDate(2, java.sql.Date.valueOf(sampai));
            p.setString(3, status);
            p.setString(4, status);

            try (ResultSet r = p.executeQuery()) {
                List<Object[]> hasil = new ArrayList<>();

                while (r.next()) {
                    hasil.add(new Object[]{
                        r.getInt(1),
                        r.getString(2),
                        r.getString(3),
                        r.getDate(4),
                        r.getTime(5),
                        r.getTime(6),
                        r.getBigDecimal(7),
                        r.getString(8)
                    });
                }

                return hasil;
            }

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // REKAP RESERVASI PER LAPANGAN
    // =========================================

    public List<Object[]> rekapLapangan() {

        String sql = """
            SELECT
                l.nama,
                l.jenis,
                COUNT(
                    CASE
                        WHEN r.status <> 'Dibatalkan' THEN 1
                    END
                ) AS jumlah_reservasi,
                COALESCE(
                    SUM(
                        CASE
                            WHEN r.status <> 'Dibatalkan'
                            THEN r.total_biaya
                            ELSE 0
                        END
                    ),
                    0
                ) AS total_pendapatan
            FROM lapangan l
            LEFT JOIN reservasi r
                ON r.id_lapangan = l.id_lapangan
            GROUP BY
                l.id_lapangan,
                l.nama,
                l.jenis
            ORDER BY l.nama
            """;

        try (
            Connection c = Database.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            ResultSet r = p.executeQuery()
        ) {
            List<Object[]> hasil = new ArrayList<>();

            while (r.next()) {
                hasil.add(new Object[]{
                    r.getString("nama"),
                    r.getString("jenis"),
                    r.getInt("jumlah_reservasi"),
                    r.getBigDecimal("total_pendapatan")
                });
            }

            return hasil;

        } catch (SQLException e) {
            throw fail(e);
        }
    }

    // =========================================
    // PENANGANAN ERROR DATABASE
    // =========================================

    private RuntimeException fail(SQLException e) {
        LOGGER.log(Level.SEVERE, "Operasi database reservasi gagal", e);
        return new DataAksesException(
            "Operasi database reservasi gagal. Periksa koneksi dan struktur database.",
            e
        );
    }
}
