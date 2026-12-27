package id.ac.uniska.pbo2.proyek.pbo2.a5.util;

import java.time.LocalTime;

/**
 * Aturan validasi format isian form untuk Aplikasi Reservasi Lapangan Olahraga.
 * Setiap method mengembalikan pesan kesalahan jika tidak valid, atau null jika sudah benar.
 * Tidak bergantung pada Swing sehingga mudah diuji dengan JUnit 5.
 */
public final class Validator {

    private Validator() {
        // kelas utilitas, tidak perlu dibuat object-nya
    }

    public static String wajibDiisi(String nilai, String namaIsian) {
        if (nilai == null || nilai.isBlank()) {
            return namaIsian + " wajib diisi.";
        }
        return null;
    }

    /** Memvalidasi tarif per jam berupa angka positif (lebih dari 0). */
    public static String tarif(String teks) {
        String kosong = wajibDiisi(teks, "Tarif per jam");
        if (kosong != null) {
            return kosong;
        }
        String bersih = teks.trim().replace(".", "").replace(",", ".");
        try {
            double nilai = Double.parseDouble(bersih);
            return nilai > 0 ? null : "Tarif per jam harus lebih dari 0.";
        } catch (NumberFormatException e) {
            return "Tarif per jam harus berupa angka yang valid.";
        }
    }

    /** Memvalidasi status lapangan ("Tersedia" atau "Tidak Tersedia"). */
    public static String statusLapangan(String status) {
        String kosong = wajibDiisi(status, "Status lapangan");
        if (kosong != null) {
            return kosong;
        }
        String s = status.trim();
        if ("Tersedia".equals(s) || "Tidak Tersedia".equals(s)) {
            return null;
        }
        return "Status lapangan harus Tersedia atau Tidak Tersedia.";
    }

    /** Nomor telepon boleh kosong. Jika diisi, panjang 8-20 karakter angka/spasi/+/-. */
    public static String noTelepon(String telepon) {
        if (telepon == null || telepon.isBlank()) {
            return null;
        }
        return telepon.trim().matches("[0-9+ -]{8,20}")
                ? null
                : "Nomor telepon hanya boleh berisi angka, spasi, + atau -, panjang 8-20 karakter.";
    }

    /** Email boleh kosong. Jika diisi, formatnya harus valid. */
    public static String email(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        return email.trim().matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")
                ? null
                : "Format email belum benar, contoh: nama@contoh.com.";
    }

    /** Memvalidasi bahwa jam selesai lebih besar dari jam mulai. */
    public static String rentangJam(LocalTime jamMulai, LocalTime jamSelesai) {
        if (jamMulai == null || jamSelesai == null) {
            return "Jam mulai dan jam selesai wajib diisi.";
        }
        if (!jamSelesai.isAfter(jamMulai)) {
            return "Jam selesai harus lebih besar dari jam mulai.";
        }
        return null;
    }
}
