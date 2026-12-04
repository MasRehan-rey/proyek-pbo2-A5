
package id.ac.uniska.pbo2.proyek.pbo2.a5.controller;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LapanganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;

import java.util.List;

public class LapanganController {

    private final LapanganDao dao;

    public LapanganController(LapanganDao dao) {
        this.dao = dao;
    }

    public List<Lapangan> tampilkanData() {
        return dao.findAll();
    }

    public void tambahLapangan(Lapangan lapangan) {
        validasi(lapangan);
        dao.insert(lapangan);
    }

    public void ubahLapangan(Lapangan lapangan) {
        validasi(lapangan);
        dao.update(lapangan);
    }

    public void hapusLapangan(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID tidak valid.");
        }

        dao.delete(id);
    }

    private void validasi(Lapangan lapangan) {
        if (lapangan == null) {
            throw new IllegalArgumentException("Data wajib diisi.");
        }

        if (lapangan.getId() <= 0) {
            throw new IllegalArgumentException("ID harus lebih dari 0.");
        }

        if (lapangan.getNama() == null || lapangan.getNama().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama lapangan wajib diisi.");
        }

        if (lapangan.getJenis() == null || lapangan.getJenis().trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis lapangan wajib diisi.");
        }

        if (lapangan.getTarifPerJam() <= 0) {
            throw new IllegalArgumentException("Tarif harus lebih dari 0.");
        }

        if (lapangan.getStatus() == null || lapangan.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException("Status wajib dipilih.");
        }
    }
}
