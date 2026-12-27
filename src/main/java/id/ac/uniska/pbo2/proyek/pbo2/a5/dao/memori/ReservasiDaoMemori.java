package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.ReservasiDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Reservasi;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Implementasi ReservasiDao di memori, digunakan untuk pengujian unit test tanpa database MySQL.
 */
public class ReservasiDaoMemori implements ReservasiDao {

    private final List<Reservasi> data = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Reservasi> findAll() {
        return data.stream()
                .sorted(Comparator.comparing(Reservasi::getTanggal)
                        .thenComparing(Reservasi::getJamMulai)
                        .thenComparingInt(Reservasi::getId))
                .toList();
    }

    @Override
    public Reservasi findById(int id) {
        for (Reservasi r : data) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    @Override
    public List<Reservasi> findByLapanganDanTanggal(int lapanganId, LocalDate tanggal) {
        return data.stream()
                .filter(r -> r.getLapanganId() == lapanganId && tanggal.equals(r.getTanggal()))
                .sorted(Comparator.comparing(Reservasi::getJamMulai))
                .toList();
    }

    @Override
    public List<Reservasi> findByStatus(String status) {
        return data.stream()
                .filter(r -> status.equalsIgnoreCase(r.getStatus()))
                .sorted(Comparator.comparing(Reservasi::getTanggal)
                        .thenComparing(Reservasi::getJamMulai))
                .toList();
    }

    @Override
    public boolean existsBentrok(int lapanganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai, int excludeId) {
        for (Reservasi r : data) {
            if (r.getId() == excludeId) {
                continue;
            }
            if (!r.menahanJadwal()) {
                continue;
            }
            if (r.getLapanganId() == lapanganId && tanggal.equals(r.getTanggal())) {
                boolean tumpangTindih = r.getJamMulai().isBefore(jamSelesai)
                        && r.getJamSelesai().isAfter(jamMulai);
                if (tumpangTindih) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Reservasi insert(Reservasi reservasi) {
        int idBaru = reservasi.getId() > 0 ? reservasi.getId() : ++idTerakhir;
        if (idBaru > idTerakhir) {
            idTerakhir = idBaru;
        }
        Reservasi tersimpan = reservasi.denganId(idBaru);
        data.add(tersimpan);
        return tersimpan;
    }

    @Override
    public void update(Reservasi reservasi) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == reservasi.getId()) {
                data.set(i, reservasi);
                return;
            }
        }
        throw new IllegalArgumentException("Data reservasi tidak ditemukan.");
    }

    @Override
    public void updateStatus(int id, String status) {
        for (int i = 0; i < data.size(); i++) {
            Reservasi lama = data.get(i);
            if (lama.getId() == id) {
                data.set(i, lama.denganStatus(status));
                return;
            }
        }
        throw new IllegalArgumentException("Data reservasi tidak ditemukan.");
    }
}
