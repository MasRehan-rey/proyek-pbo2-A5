package id.ac.uniska.pbo2.proyek.pbo2.a5.dao;

import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Reservasi;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Kontrak akses data transaksi reservasi lapangan olahraga.
 */
public interface ReservasiDao {

    List<Reservasi> findAll();

    /** Mengembalikan null jika reservasi tidak ditemukan. */
    Reservasi findById(int id);

    /** Mengambil seluruh reservasi pada lapangan dan tanggal tertentu. */
    List<Reservasi> findByLapanganDanTanggal(int lapanganId, LocalDate tanggal);

    /** Mengambil reservasi berdasarkan status (Menunggu, Dikonfirmasi, Selesai, Dibatalkan). */
    List<Reservasi> findByStatus(String status);

    /**
     * Memeriksa apakah terdapat reservasi aktif (selain Dibatalkan) pada lapangan dan tanggal
     * yang rentang jamnya bertumpang tindih dengan jamMulai..jamSelesai.
     * Parameter excludeId diisi 0 untuk reservasi baru, atau id reservasi saat memperbarui.
     */
    boolean existsBentrok(int lapanganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai, int excludeId);

    /** Menyimpan reservasi baru dan mengembalikan salinan dengan ID hasil penyimpanan. */
    Reservasi insert(Reservasi reservasi);

    void update(Reservasi reservasi);

    void updateStatus(int id, String status);
}
