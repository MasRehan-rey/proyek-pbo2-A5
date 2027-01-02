package id.ac.uniska.pbo2.proyek.pbo2.a5.util;

import static org.junit.jupiter.api.Assertions.*;
import id.ac.uniska.pbo2.proyek.pbo2.a5.exception.ValidasiReservasiException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class ValidasiReservasiTest {
    @Test void menerimaInputReservasiValid() {
        assertDoesNotThrow(() -> ValidasiReservasi.validasi(1, 2,
                LocalDate.of(2027, 1, 2), LocalTime.of(8, 0), LocalTime.of(9, 0)));
    }
    @Test void menolakIdLapanganTidakValid() {
        assertThrows(ValidasiReservasiException.class, () -> ValidasiReservasi.validasi(
                0, 2, LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(9, 0)));
    }
    @Test void menolakJamSelesaiSamaDenganJamMulai() {
        assertThrows(ValidasiReservasiException.class, () -> ValidasiReservasi.validasi(
                1, 2, LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(8, 0)));
    }
    @Test void menolakJamSelesaiSebelumJamMulai() {
        assertThrows(ValidasiReservasiException.class, () -> ValidasiReservasi.validasi(
                1, 2, LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(9, 0)));
    }
    @Test void menghitungBiayaSatuSetengahJam() {
        assertEquals(new BigDecimal("150000.00"), ValidasiReservasi.hitungBiaya(
                new BigDecimal("100000"), LocalTime.of(8, 0), LocalTime.of(9, 30)));
    }
    @Test void menolakTarifNol() {
        assertThrows(ValidasiReservasiException.class, () -> ValidasiReservasi.hitungBiaya(
                BigDecimal.ZERO, LocalTime.of(8, 0), LocalTime.of(9, 0)));
    }
}
