package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LapanganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Implementasi DAO lapangan menggunakan JDBC. */
public class LapanganDaoJdbc implements LapanganDao {
    @Override
    public List<Lapangan> findAll() {
        String sql = "SELECT id_lapangan, nama, jenis, tarif_per_jam, status FROM lapangan ORDER BY id_lapangan";
        List<Lapangan> hasil = new ArrayList<>();
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Lapangan(rs.getInt("id_lapangan"), rs.getString("nama"),
                    rs.getString("jenis"), rs.getDouble("tarif_per_jam"), rs.getString("status")));
            }
            return hasil;
        } catch (SQLException e) {
            throw new IllegalStateException("Gagal mengambil data lapangan: " + e.getMessage(), e);
        }
    }

    @Override
    public Lapangan findById(int id) {
        String sql = "SELECT id_lapangan, nama, jenis, tarif_per_jam, status FROM lapangan WHERE id_lapangan=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Lapangan(rs.getInt("id_lapangan"), rs.getString("nama"),
                    rs.getString("jenis"), rs.getDouble("tarif_per_jam"), rs.getString("status"));
                return null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Gagal mencari lapangan: " + e.getMessage(), e);
        }
    }

    @Override
    public void insert(Lapangan l) {
        String sql = "INSERT INTO lapangan(id_lapangan,nama,jenis,tarif_per_jam,status) VALUES(?,?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            isiParameter(ps, l); ps.executeUpdate();
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) throw new IllegalArgumentException("ID lapangan sudah digunakan.");
            throw new IllegalStateException("Gagal menyimpan lapangan: " + e.getMessage(), e);
        }
    }

    @Override
    public void update(Lapangan l) {
        String sql = "UPDATE lapangan SET nama=?,jenis=?,tarif_per_jam=?,status=? WHERE id_lapangan=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, l.getNama()); ps.setString(2, l.getJenis());
            ps.setDouble(3, l.getTarifPerJam()); ps.setString(4, l.getStatus());
            ps.setInt(5, l.getId());
            if (ps.executeUpdate() == 0) throw new IllegalArgumentException("Data lapangan tidak ditemukan.");
        } catch (SQLException e) {
            throw new IllegalStateException("Gagal mengubah lapangan: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM lapangan WHERE id_lapangan=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new IllegalArgumentException("Data lapangan tidak ditemukan.");
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) throw new IllegalArgumentException("Lapangan tidak dapat dihapus karena sudah digunakan dalam reservasi.");
            throw new IllegalStateException("Gagal menghapus lapangan: " + e.getMessage(), e);
        }
    }

    private void isiParameter(PreparedStatement ps, Lapangan l) throws SQLException {
        ps.setInt(1, l.getId()); ps.setString(2, l.getNama()); ps.setString(3, l.getJenis());
        ps.setDouble(4, l.getTarifPerJam()); ps.setString(5, l.getStatus());
    }
}
