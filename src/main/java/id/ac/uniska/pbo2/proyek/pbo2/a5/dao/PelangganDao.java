
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao;

import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import java.util.List;

public interface PelangganDao {

    List<Pelanggan> findAll();

    List<Pelanggan> search(String keyword);

    Pelanggan findById(int id);

    boolean existsDuplicate(String noTelepon, String email, int excludeId);

    void insert(Pelanggan pelanggan);

    void update(Pelanggan pelanggan);

    void delete(int id);
}
