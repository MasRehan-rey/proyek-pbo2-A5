package id.ac.uniska.pbo2.proyek.pbo2.a5.dao; import java.util.*; import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
public interface LapanganDao { List<Lapangan> findAll(); Optional<Lapangan> findById(int id); void insert(Lapangan x); void update(Lapangan x); void delete(int id); }
