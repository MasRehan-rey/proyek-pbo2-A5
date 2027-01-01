package id.ac.uniska.pbo2.proyek.pbo2.a5.dao; import java.util.*; import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
public interface PelangganDao { List<Pelanggan> findAll(); Optional<Pelanggan> findById(int id); void insert(Pelanggan x); void update(Pelanggan x); void delete(int id); }
