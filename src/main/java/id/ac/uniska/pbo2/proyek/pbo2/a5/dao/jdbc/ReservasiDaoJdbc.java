package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.DataAksesException;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.ReservasiDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Reservasi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi ReservasiDao dengan MySQL menggunakan JDBC PreparedStatement.
 * LocalDate dan LocalTime dikirim serta dibaca langsung lewat JDBC.
 */
public class ReservasiDaoJdbc implements ReservasiDao {

    private static final String SELECT =
            "SELECT id_reservasi, id_lapangan, id_pelanggan, tanggal, "
            + "jam_mulai, jam_selesai, total_biaya, status FROM reservasi";

    @Override
    public List<Reservasi> findAll() {
        return query(SELECT + " ORDER BY tanggal DESC, jam_mulai ASC, id_reservasi ASC");
    }

    @Override
    public Reservasi findById(int id) {
        List<Reservasi> rows = query(SELECT + " WHERE id_reservasi = ?", id);
        return rows.isEmpty() ? null : rows.get(0);
    }

    @Override
    public List<Reservasi> findByLapanganDanTanggal(int lapanganId, LocalDate tanggal) {
        return query(SELECT + " WHERE id_lapangan = ? AND tanggal = ? ORDER BY jam_mulai ASC",
                lapanganId, tanggal);
    }

    @Override
    public List<Reservasi> findByStatus(String status) {
        return query(SELECT + " WHERE status = ? ORDER BY tanggal ASC, jam_mulai ASC", status);
    }

    @Override
    public boolean existsBentrok(int lapanganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai, int excludeId) {
        String sql = "SELECT COUNT(*) FROM reservasi "
                + "WHERE id_lapangan = ? AND tanggal = ? AND status <> ? "
                + "AND id_reservasi <> ? AND jam_mulai < ? AND jam_selesai > ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, lapanganId);
            ps.setObject(2, tanggal);
            ps.setString(3, Reservasi.STATUS_DIBATALKAN);
            ps.setInt(4, excludeId);
            ps.setObject(5, jamSelesai);
            ps.setObject(6, jamMulai);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Pemeriksaan bentrok jadwal reservasi gagal.", e);
        }
    }

    @Override
    public Reservasi insert(Reservasi r) {
        String sql = "INSERT INTO reservasi "
                + "(id_lapangan, id_pelanggan, tanggal, jam_mulai, jam_selesai, total_biaya, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getLapanganId());
            ps.setInt(2, r.getPelangganId());
            ps.setObject(3, r.getTanggal());
            ps.setObject(4, r.getJamMulai());
            ps.setObject(5, r.getJamSelesai());
            ps.setDouble(6, r.getTotalBiaya());
            ps.setString(7, r.getStatus());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return r.denganId(keys.getInt(1));
                }
                return r;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data reservasi gagal disimpan.", e);
        }
    }

    @Override
    public void update(Reservasi r) {
        String sql = "UPDATE reservasi SET id_lapangan = ?, id_pelanggan = ?, tanggal = ?, "
                + "jam_mulai = ?, jam_selesai = ?, total_biaya = ?, status = ? "
                + "WHERE id_reservasi = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, r.getLapanganId());
            ps.setInt(2, r.getPelangganId());
            ps.setObject(3, r.getTanggal());
            ps.setObject(4, r.getJamMulai());
            ps.setObject(5, r.getJamSelesai());
            ps.setDouble(6, r.getTotalBiaya());
            ps.setString(7, r.getStatus());
            ps.setInt(8, r.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data reservasi gagal diperbarui.", e);
        }
    }

    @Override
    public void updateStatus(int id, String status) {
        String sql = "UPDATE reservasi SET status = ? WHERE id_reservasi = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Status reservasi gagal diperbarui.", e);
        }
    }

    private List<Reservasi> query(String sql, Object... params) {
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<Reservasi> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keReservasi(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data reservasi gagal dibaca dari database.", e);
        }
    }

    private static Reservasi keReservasi(ResultSet rs) throws SQLException {
        return new Reservasi(
                rs.getInt("id_reservasi"),
                rs.getInt("id_lapangan"),
                rs.getInt("id_pelanggan"),
                rs.getObject("tanggal", LocalDate.class),
                rs.getObject("jam_mulai", LocalTime.class),
                rs.getObject("jam_selesai", LocalTime.class),
                rs.getDouble("total_biaya"),
                rs.getString("status")
        );
    }
}
