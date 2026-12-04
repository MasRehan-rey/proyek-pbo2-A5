/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.PelangganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class PelangganDaoMemori implements PelangganDao {

    private final List<Pelanggan> data = new ArrayList<>();

    @Override
    public List<Pelanggan> findAll() {
        return new ArrayList<>(data);
    }

    @Override
    public Pelanggan findById(int id) {
        for (Pelanggan p : data) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void insert(Pelanggan pelanggan) {
        if (findById(pelanggan.getId()) != null) {
            throw new IllegalArgumentException("ID pelanggan sudah digunakan.");
        }
        data.add(pelanggan);
    }

    @Override
    public void update(Pelanggan pelanggan) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == pelanggan.getId()) {
                data.set(i, pelanggan);
                return;
            }
        }
        throw new IllegalArgumentException("Pelanggan tidak ditemukan.");
    }

    @Override
    public void delete(int id) {
        boolean removed = data.removeIf(p -> p.getId() == id);
        if (!removed) {
            throw new IllegalArgumentException("Pelanggan tidak ditemukan.");
        }
    }
}
