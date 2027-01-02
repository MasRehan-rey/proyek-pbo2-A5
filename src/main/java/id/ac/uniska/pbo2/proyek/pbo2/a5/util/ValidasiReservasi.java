package id.ac.uniska.pbo2.proyek.pbo2.a5.util;

import id.ac.uniska.pbo2.proyek.pbo2.a5.exception.ValidasiReservasiException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/** Pure reservation rules; intentionally independent of the database and Swing UI. */
public final class ValidasiReservasi {
    private ValidasiReservasi() {}

    public static void validasi(int idLapangan, int idPelanggan,
            LocalDate tanggal, LocalTime mulai, LocalTime selesai) {
        if (idLapangan <= 0) throw new ValidasiReservasiException("Lapangan harus dipilih.");
        if (idPelanggan <= 0) throw new ValidasiReservasiException("Pelanggan harus dipilih.");
        Objects.requireNonNull(tanggal, "Tanggal wajib diisi.");
        Objects.requireNonNull(mulai, "Jam mulai wajib diisi.");
        Objects.requireNonNull(selesai, "Jam selesai wajib diisi.");
        if (!selesai.isAfter(mulai))
            throw new ValidasiReservasiException("Jam selesai harus setelah jam mulai.");
    }

    public static BigDecimal hitungBiaya(BigDecimal tarifPerJam,
            LocalTime mulai, LocalTime selesai) {
        Objects.requireNonNull(tarifPerJam, "Tarif wajib diisi.");
        Objects.requireNonNull(mulai, "Jam mulai wajib diisi.");
        Objects.requireNonNull(selesai, "Jam selesai wajib diisi.");
        if (tarifPerJam.signum() <= 0)
            throw new ValidasiReservasiException("Tarif harus lebih dari nol.");
        if (!selesai.isAfter(mulai))
            throw new ValidasiReservasiException("Jam selesai harus setelah jam mulai.");
        long menit = Duration.between(mulai, selesai).toMinutes();
        return tarifPerJam.multiply(BigDecimal.valueOf(menit))
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
}
