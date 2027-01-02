package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori;

import static org.junit.jupiter.api.Assertions.*;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import org.junit.jupiter.api.Test;

class PelangganDaoMemoriTest {
    @Test void insertAndFindPelanggan() {
        var dao = new PelangganDaoMemori();
        dao.insert(new Pelanggan(1, "Ayu", "081234567890", "ayu@example.com"));
        assertEquals("Ayu", dao.findById(1).orElseThrow().getNama());
    }

    @Test void deletePelangganRemovesData() {
        var dao = new PelangganDaoMemori();
        dao.insert(new Pelanggan(2, "Bima", "081234567891", ""));
        dao.delete(2);
        assertTrue(dao.findAll().isEmpty());
    }

    @Test void duplicateIdIsRejected() {
        var dao = new PelangganDaoMemori();
        dao.insert(new Pelanggan(3, "Citra", "081234567892", ""));
        assertThrows(IllegalArgumentException.class, () ->
                dao.insert(new Pelanggan(3, "Dina", "081234567893", "")));
    }
}
