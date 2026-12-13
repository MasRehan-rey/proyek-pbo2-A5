package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.DataAksesException;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LapanganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi DAO lapangan menggunakan JDBC.
 */
public class LapanganDaoJdbc implements LapanganDao {

    private static final String SELECT = "SELECT id_lapangan, nama, jenis, tarif_per_jam, status FROM lapangan";

    @Override
    public List<Lapangan> findAll() {
        return query(SELECT + " ORDER BY id_lapangan");
    }

    @Override
    public List<Lapangan> search(String keyword) {
        String k = "%" + keyword.trim() + "%";
        return query(SELECT + " WHERE nama LIKE ? OR jenis LIKE ? OR status LIKE ? ORDER BY id_lapangan", k, k, k);
    }

    @Override
    public Lapangan findById(int id) {
        List<Lapangan> rows = query(SELECT + " WHERE id_lapangan = ?", id);
        return rows.isEmpty() ? null : rows.get(0);
    }

    @Override
    public boolean existsByNama(String nama, int excludeId) {
        return !query(SELECT + " WHERE nama = ? AND id_lapangan <> ?", nama.trim(), excludeId).isEmpty();
    }

    @Override
    public void insert(Lapangan x) {
        String sql = "INSERT INTO lapangan(nama, jenis, tarif_per_jam, status) VALUES(?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, x.getNama().trim());
            ps.setString(2, x.getJenis().trim());
            ps.setDouble(3, x.getTarifPerJam());
            ps.setString(4, x.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data lapangan gagal ditambahkan. Periksa nama yang mungkin sudah digunakan.", e);
        }
    }

    @Override
    public void update(Lapangan x) {
        String sql = "UPDATE lapangan SET nama=?, jenis=?, tarif_per_jam=?, status=? WHERE id_lapangan=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, x.getNama().trim());
            ps.setString(2, x.getJenis().trim());
            ps.setDouble(3, x.getTarifPerJam());
            ps.setString(4, x.getStatus());
            ps.setInt(5, x.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Data lapangan gagal diubah.", e);
        }
    }

    @Override
    public void delete(int id) {
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(
                "DELETE FROM lapangan WHERE id_lapangan=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException("Lapangan tidak dapat dihapus karena sudah digunakan pada data reservasi.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Data lapangan gagal dihapus.", e);
        }
    }

    private List<Lapangan> query(String sql, Object... params) {
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<Lapangan> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(new Lapangan(rs.getInt("id_lapangan"), rs.getString("nama"), rs.getString("jenis"), rs.getDouble("tarif_per_jam"), rs.getString("status")));
                }
                return list;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data lapangan gagal dibaca dari database.", e);
        }
    }
}
