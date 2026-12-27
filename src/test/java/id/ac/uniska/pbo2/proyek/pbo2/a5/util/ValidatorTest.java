package id.ac.uniska.pbo2.proyek.pbo2.a5.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalTime;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {

    @Test
    void wajibDiisiMenolakNullDanSpasi() {
        assertEquals("Nama wajib diisi.", Validator.wajibDiisi(null, "Nama"));
        assertEquals("Nama wajib diisi.", Validator.wajibDiisi("   ", "Nama"));
        assertNull(Validator.wajibDiisi("Lapangan Futsal A", "Nama"));
    }

    @ParameterizedTest
    @CsvSource({
        "50000, true",
        "150.000, true",
        "0, false",
        "-10000, false",
        "gratis, false"
    })
    void validasiTarif(String teks, boolean valid) {
        assertEquals(valid, Validator.tarif(teks) == null);
    }

    @ParameterizedTest
    @CsvSource({
        "Tersedia, true",
        "Tidak Tersedia, true",
        "Rusak, false"
    })
    void validasiStatusLapangan(String status, boolean valid) {
        assertEquals(valid, Validator.statusLapangan(status) == null);
    }

    @Test
    void noTeleponDanEmailBolehKosong() {
        assertNull(Validator.noTelepon(null));
        assertNull(Validator.noTelepon(""));
        assertNull(Validator.email(null));
        assertNull(Validator.email("   "));
    }

    @ParameterizedTest
    @ValueSource(strings = {"081234567801", "+62 812-3456-7890"})
    void noTeleponValidDiterima(String telepon) {
        assertNull(Validator.noTelepon(telepon));
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345", "0812ABCD7890"})
    void noTeleponTidakValidDitolak(String telepon) {
        assertNotNull(Validator.noTelepon(telepon));
    }

    @ParameterizedTest
    @CsvSource({
        "andi@example.com, true",
        "budi.santoso@uniska.ac.id, true",
        "andi@contoh, false",
        "andi.contoh.com, false"
    })
    void validasiFormatEmail(String email, boolean valid) {
        assertEquals(valid, Validator.email(email) == null);
    }

    @Test
    void validasiRentangJam() {
        assertNull(Validator.rentangJam(LocalTime.of(8, 0), LocalTime.of(10, 0)));
        assertNotNull(Validator.rentangJam(LocalTime.of(10, 0), LocalTime.of(10, 0)));
        assertNotNull(Validator.rentangJam(LocalTime.of(11, 0), LocalTime.of(9, 0)));
        assertNotNull(Validator.rentangJam(null, LocalTime.of(9, 0)));
    }
}
