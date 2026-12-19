
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.DataAksesException;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.PelangganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganDaoJdbc implements PelangganDao {

    private static final String SELECT =
        "SELECT id_pelanggan, nama, no_telepon, email FROM pelanggan";

    @Override
    public List<Pelanggan> findAll() {
        return query(SELECT + " ORDER BY id_pelanggan");
    }

    @Override
    public List<Pelanggan> search(String keyword) {
        String k = "%" + keyword.trim() + "%";

        return query(
            SELECT + " WHERE nama LIKE ? OR no_telepon LIKE ? OR email LIKE ? ORDER BY id_pelanggan",
            k, k, k
        );
    }

    @Override
    public Pelanggan findById(int id) {
        List<Pelanggan> rows =
            query(SELECT + " WHERE id_pelanggan = ?", id);

        return rows.isEmpty() ? null : rows.get(0);
    }

    @Override
    public boolean existsDuplicate(
            String phone, String email, int excludeId) {

        String sql = SELECT + " WHERE id_pelanggan <> ? AND "
            + "((? <> '' AND no_telepon = ?) OR (? <> '' AND email = ?))";

        return !query(
            sql, excludeId, phone, phone, email, email
        ).isEmpty();
    }

    @Override
    public void insert(Pelanggan x) {

        String sql =
            "INSERT INTO pelanggan(nama, no_telepon, email) VALUES(?,?,?)";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, x.getNama().trim());
            ps.setString(2, emptyToNull(x.getNoTelepon()));
            ps.setString(3, emptyToNull(x.getEmail()));

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                "Data pelanggan gagal ditambahkan. Nomor telepon atau email mungkin sudah digunakan.", e
            );
        }
    }

    @Override
    public void update(Pelanggan x) {

        String sql =
            "UPDATE pelanggan SET nama=?, no_telepon=?, email=? WHERE id_pelanggan=?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, x.getNama().trim());
            ps.setString(2, emptyToNull(x.getNoTelepon()));
            ps.setString(3, emptyToNull(x.getEmail()));
            ps.setInt(4, x.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                "Data pelanggan gagal diubah.", e
            );
        }
    }

    @Override
    public void delete(int id) {

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "DELETE FROM pelanggan WHERE id_pelanggan=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                "Pelanggan tidak dapat dihapus karena sudah memiliki riwayat reservasi.", e
            );

        } catch (SQLException e) {
            throw new DataAksesException(
                "Data pelanggan gagal dihapus.", e
            );
        }
    }

    private static String emptyToNull(String s) {
        return s == null || s.trim().isEmpty()
            ? null : s.trim();
    }

    private List<Pelanggan> query(String sql, Object... params) {

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {

                List<Pelanggan> list = new ArrayList<>();

                while (rs.next()) {
                    list.add(new Pelanggan(
                        rs.getInt("id_pelanggan"),
                        rs.getString("nama"),
                        rs.getString("no_telepon"),
                        rs.getString("email")
                    ));
                }

                return list;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                "Data pelanggan gagal dibaca dari database.", e
            );
        }
    }
}
