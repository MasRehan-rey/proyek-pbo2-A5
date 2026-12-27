package id.ac.uniska.pbo2.proyek.pbo2.a5.service;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LapanganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.PelangganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.ReservasiDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Reservasi;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.logging.Logger;

/**
 * Aturan bisnis transaksi reservasi lapangan olahraga.
 * Kelas ini tidak bergantung pada Swing maupun SQL sehingga dapat diuji cepat
 * dengan JUnit 5 memakai DAO di memori.
 */
public class ReservasiService {

    public static final LocalTime JAM_BUKA = LocalTime.of(6, 0);
    public static final LocalTime JAM_TUTUP = LocalTime.of(23, 0);
    public static final long MIN_DURASI_MENIT = 30;
    public static final String STATUS_LAPANGAN_TERSEDIA = "Tersedia";

    private static final Logger LOG = Logger.getLogger(ReservasiService.class.getName());

    private final LapanganDao lapanganDao;
    private final PelangganDao pelangganDao;
    private final ReservasiDao reservasiDao;

    public ReservasiService(LapanganDao lapanganDao, PelangganDao pelangganDao,
            ReservasiDao reservasiDao) {
        this.lapanganDao = lapanganDao;
        this.pelangganDao = pelangganDao;
        this.reservasiDao = reservasiDao;
    }

    /**
     * Memeriksa apakah lapangan tersedia untuk dipesan pada tanggal dan rentang jam tertentu.
     */
    public boolean cekKetersediaan(int lapanganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai) throws AturanReservasiException {
        validasiJadwal(tanggal, jamMulai, jamSelesai);
        Lapangan lapangan = cariLapanganTersedia(lapanganId);
        return !reservasiDao.existsBentrok(lapangan.getId(), tanggal, jamMulai, jamSelesai, 0);
    }

    /**
     * Mencatat reservasi baru dengan validasi ketersediaan lapangan, pelanggan,
     * rentang waktu, pencegahan bentrok jadwal, serta perhitungan total biaya otomatis.
     * Reservasi baru disimpan dengan status "Menunggu".
     */
    public Reservasi buatReservasi(int lapanganId, int pelangganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai) throws AturanReservasiException {
        validasiJadwal(tanggal, jamMulai, jamSelesai);

        Lapangan lapangan = cariLapanganTersedia(lapanganId);
        if (lapangan.getTarifPerJam() <= 0) {
            throw new AturanReservasiException(
                    "Tarif lapangan \"" + lapangan.getNama() + "\" tidak valid.");
        }

        Pelanggan pelanggan = pelangganDao.findById(pelangganId);
        if (pelanggan == null) {
            throw new AturanReservasiException("Pelanggan tidak ditemukan.");
        }

        if (reservasiDao.existsBentrok(lapanganId, tanggal, jamMulai, jamSelesai, 0)) {
            throw new AturanReservasiException(
                    "Jadwal lapangan \"" + lapangan.getNama() + "\" pada tanggal "
                    + tanggal + " jam " + jamMulai + "-" + jamSelesai
                    + " sudah terisi. Silakan pilih jadwal lain.");
        }

        double totalBiaya = hitungTotalBiaya(lapangan.getTarifPerJam(), jamMulai, jamSelesai);
        Reservasi baru = reservasiDao.insert(new Reservasi(
                0, lapanganId, pelangganId, tanggal, jamMulai, jamSelesai,
                totalBiaya, Reservasi.STATUS_MENUNGGU));

        LOG.info(() -> "Reservasi #" + baru.getId() + " dibuat: " + pelanggan.getNama()
                + " memesan " + lapangan.getNama() + " (" + tanggal + " "
                + jamMulai + "-" + jamSelesai + "), total Rp" + totalBiaya);
        return baru;
    }

    /**
     * Mengonfirmasi reservasi yang masih berstatus "Menunggu" menjadi "Dikonfirmasi".
     */
    public Reservasi konfirmasi(int reservasiId) throws AturanReservasiException {
        Reservasi reservasi = cariReservasiAtauLempar(reservasiId);

        if (!Reservasi.STATUS_MENUNGGU.equalsIgnoreCase(reservasi.getStatus())) {
            throw new AturanReservasiException(
                    "Reservasi tidak dapat dikonfirmasi karena status saat ini adalah \""
                    + reservasi.getStatus() + "\".");
        }

        Lapangan lapangan = lapanganDao.findById(reservasi.getLapanganId());
        if (lapangan == null || !STATUS_LAPANGAN_TERSEDIA.equalsIgnoreCase(lapangan.getStatus())) {
            throw new AturanReservasiException(
                    "Reservasi tidak dapat dikonfirmasi karena lapangan sedang tidak tersedia.");
        }

        if (reservasiDao.existsBentrok(reservasi.getLapanganId(), reservasi.getTanggal(),
                reservasi.getJamMulai(), reservasi.getJamSelesai(), reservasi.getId())) {
            throw new AturanReservasiException(
                    "Reservasi tidak dapat dikonfirmasi karena jadwal bertabrakan dengan reservasi lain.");
        }

        reservasiDao.updateStatus(reservasiId, Reservasi.STATUS_DIKONFIRMASI);
        Reservasi diperbarui = reservasi.denganStatus(Reservasi.STATUS_DIKONFIRMASI);
        LOG.info(() -> "Reservasi #" + reservasiId + " dikonfirmasi.");
        return diperbarui;
    }

    /**
     * Membatalkan reservasi yang berstatus "Menunggu" atau "Dikonfirmasi"
     * sehingga slot jadwal dilepaskan kembali dan dapat dipesan ulang.
     */
    public Reservasi batalkan(int reservasiId) throws AturanReservasiException {
        Reservasi reservasi = cariReservasiAtauLempar(reservasiId);

        if (Reservasi.STATUS_DIBATALKAN.equalsIgnoreCase(reservasi.getStatus())) {
            throw new AturanReservasiException("Reservasi ini sudah dibatalkan.");
        }
        if (Reservasi.STATUS_SELESAI.equalsIgnoreCase(reservasi.getStatus())) {
            throw new AturanReservasiException(
                    "Reservasi yang sudah selesai tidak dapat dibatalkan.");
        }

        reservasiDao.updateStatus(reservasiId, Reservasi.STATUS_DIBATALKAN);
        Reservasi diperbarui = reservasi.denganStatus(Reservasi.STATUS_DIBATALKAN);
        LOG.info(() -> "Reservasi #" + reservasiId + " dibatalkan; jadwal dilepaskan.");
        return diperbarui;
    }

    /**
     * Menyelesaikan reservasi yang berstatus "Dikonfirmasi" menjadi "Selesai".
     */
    public Reservasi selesaikan(int reservasiId) throws AturanReservasiException {
        Reservasi reservasi = cariReservasiAtauLempar(reservasiId);

        if (!Reservasi.STATUS_DIKONFIRMASI.equalsIgnoreCase(reservasi.getStatus())) {
            throw new AturanReservasiException(
                    "Hanya reservasi berstatus Dikonfirmasi yang dapat diselesaikan. "
                    + "Status saat ini: \"" + reservasi.getStatus() + "\".");
        }

        reservasiDao.updateStatus(reservasiId, Reservasi.STATUS_SELESAI);
        Reservasi diperbarui = reservasi.denganStatus(Reservasi.STATUS_SELESAI);
        LOG.info(() -> "Reservasi #" + reservasiId + " ditandai selesai.");
        return diperbarui;
    }

    /** Mengambil jadwal reservasi pada lapangan dan tanggal tertentu. */
    public List<Reservasi> jadwalLapangan(int lapanganId, LocalDate tanggal) {
        return reservasiDao.findByLapanganDanTanggal(lapanganId, tanggal);
    }

    /**
     * Menghitung total biaya berdasarkan durasi (dalam jam) dikalikan tarif per jam.
     * Hasil dibulatkan ke dua angka di belakang koma sesuai kolom DECIMAL(12,2).
     */
    public static double hitungTotalBiaya(double tarifPerJam, LocalTime jamMulai,
            LocalTime jamSelesai) throws AturanReservasiException {
        if (tarifPerJam <= 0) {
            throw new AturanReservasiException("Tarif per jam harus lebih dari 0.");
        }
        if (jamMulai == null || jamSelesai == null) {
            throw new AturanReservasiException("Jam mulai dan jam selesai wajib diisi.");
        }
        if (!jamSelesai.isAfter(jamMulai)) {
            throw new AturanReservasiException("Jam selesai harus lebih besar dari jam mulai.");
        }
        long durasiMenit = ChronoUnit.MINUTES.between(jamMulai, jamSelesai);
        double biaya = (durasiMenit / 60.0) * tarifPerJam;
        return Math.round(biaya * 100.0) / 100.0;
    }

    private Lapangan cariLapanganTersedia(int lapanganId) throws AturanReservasiException {
        Lapangan lapangan = lapanganDao.findById(lapanganId);
        if (lapangan == null) {
            throw new AturanReservasiException("Lapangan tidak ditemukan.");
        }
        if (!STATUS_LAPANGAN_TERSEDIA.equalsIgnoreCase(lapangan.getStatus())) {
            throw new AturanReservasiException(
                    "Lapangan \"" + lapangan.getNama() + "\" sedang tidak tersedia.");
        }
        return lapangan;
    }

    private Reservasi cariReservasiAtauLempar(int reservasiId) throws AturanReservasiException {
        Reservasi reservasi = reservasiDao.findById(reservasiId);
        if (reservasi == null) {
            throw new AturanReservasiException("Data reservasi tidak ditemukan.");
        }
        return reservasi;
    }

    private static void validasiJadwal(LocalDate tanggal, LocalTime jamMulai,
            LocalTime jamSelesai) throws AturanReservasiException {
        if (tanggal == null) {
            throw new AturanReservasiException("Tanggal reservasi wajib diisi.");
        }
        if (jamMulai == null || jamSelesai == null) {
            throw new AturanReservasiException("Jam mulai dan jam selesai wajib diisi.");
        }
        if (!jamSelesai.isAfter(jamMulai)) {
            throw new AturanReservasiException("Jam selesai harus lebih besar dari jam mulai.");
        }
        if (jamMulai.isBefore(JAM_BUKA) || jamSelesai.isAfter(JAM_TUTUP)) {
            throw new AturanReservasiException(
                    "Jam reservasi harus berada dalam jam operasional ("
                    + JAM_BUKA + " sampai " + JAM_TUTUP + ").");
        }
        long durasiMenit = ChronoUnit.MINUTES.between(jamMulai, jamSelesai);
        if (durasiMenit < MIN_DURASI_MENIT) {
            throw new AturanReservasiException(
                    "Durasi reservasi minimal " + MIN_DURASI_MENIT + " menit.");
        }
    }
}
