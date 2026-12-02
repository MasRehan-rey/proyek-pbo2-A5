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

    @Override
    public List<Lapangan> findAll() {
        return new ArrayList<>(data);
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
    public void insert(Lapangan lapangan) {
        if (findById(lapangan.getId()) != null) {
            throw new IllegalArgumentException("ID lapangan sudah digunakan.");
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
