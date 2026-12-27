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
    private int idTerakhir = 0;

    @Override
    public List<Pelanggan> findAll() {
        return new ArrayList<>(data);
    }

    @Override
    public List<Pelanggan> search(String keyword) {
        String kata = keyword == null ? "" : keyword.trim().toLowerCase();
        List<Pelanggan> hasil = new ArrayList<>();
        for (Pelanggan p : data) {
            boolean cocok = (p.getNama() != null && p.getNama().toLowerCase().contains(kata))
                    || (p.getNoTelepon() != null && p.getNoTelepon().toLowerCase().contains(kata))
                    || (p.getEmail() != null && p.getEmail().toLowerCase().contains(kata));
            if (cocok) {
                hasil.add(p);
            }
        }
        return hasil;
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
    public boolean existsDuplicate(String noTelepon, String email, int excludeId) {
        String tel = noTelepon == null ? "" : noTelepon.trim();
        String mail = email == null ? "" : email.trim();
        for (Pelanggan p : data) {
            if (p.getId() == excludeId) {
                continue;
            }
            boolean telSama = !tel.isEmpty() && p.getNoTelepon() != null
                    && p.getNoTelepon().trim().equals(tel);
            boolean emailSama = !mail.isEmpty() && p.getEmail() != null
                    && p.getEmail().trim().equalsIgnoreCase(mail);
            if (telSama || emailSama) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void insert(Pelanggan pelanggan) {
        if (pelanggan.getId() <= 0) {
            pelanggan.setId(++idTerakhir);
        } else {
            if (findById(pelanggan.getId()) != null) {
                throw new IllegalArgumentException("ID pelanggan sudah digunakan.");
            }
            if (pelanggan.getId() > idTerakhir) {
                idTerakhir = pelanggan.getId();
            }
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
