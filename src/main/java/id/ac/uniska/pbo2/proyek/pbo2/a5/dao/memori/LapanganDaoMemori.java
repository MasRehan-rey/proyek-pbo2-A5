/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LapanganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class LapanganDaoMemori implements LapanganDao {

    private final List<Lapangan> data = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Lapangan> findAll() {
        return new ArrayList<>(data);
    }

    @Override
    public List<Lapangan> search(String keyword) {
        String kata = keyword == null ? "" : keyword.trim().toLowerCase();
        List<Lapangan> hasil = new ArrayList<>();
        for (Lapangan l : data) {
            boolean cocok = (l.getNama() != null && l.getNama().toLowerCase().contains(kata))
                    || (l.getJenis() != null && l.getJenis().toLowerCase().contains(kata))
                    || (l.getStatus() != null && l.getStatus().toLowerCase().contains(kata));
            if (cocok) {
                hasil.add(l);
            }
        }
        return hasil;
    }

    @Override
    public Lapangan findById(int id) {
        for (Lapangan l : data) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    @Override
    public boolean existsByNama(String nama, int excludeId) {
        if (nama == null) {
            return false;
        }
        String target = nama.trim();
        for (Lapangan l : data) {
            if (l.getId() != excludeId && l.getNama() != null
                    && l.getNama().trim().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void insert(Lapangan lapangan) {
        if (lapangan.getId() <= 0) {
            lapangan.setId(++idTerakhir);
        } else {
            if (findById(lapangan.getId()) != null) {
                throw new IllegalArgumentException("ID lapangan sudah digunakan.");
            }
            if (lapangan.getId() > idTerakhir) {
                idTerakhir = lapangan.getId();
            }
        }
        data.add(lapangan);
    }

    @Override
    public void update(Lapangan lapangan) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == lapangan.getId()) {
                data.set(i, lapangan);
                return;
            }
        }
        throw new IllegalArgumentException("Data lapangan tidak ditemukan.");
    }

    @Override
    public void delete(int id) {
        boolean removed = data.removeIf(l -> l.getId() == id);
        if (!removed) {
            throw new IllegalArgumentException("Data tidak ditemukan.");
        }
    }
}
