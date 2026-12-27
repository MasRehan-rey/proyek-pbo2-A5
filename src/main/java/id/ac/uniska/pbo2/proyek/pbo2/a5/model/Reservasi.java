package id.ac.uniska.pbo2.proyek.pbo2.a5.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Model transaksi reservasi lapangan olahraga.
 * Sesuai struktur tabel reservasi pada database reservasi_lapangan.
 */
public class Reservasi {

    public static final String STATUS_MENUNGGU = "Menunggu";
    public static final String STATUS_DIKONFIRMASI = "Dikonfirmasi";
    public static final String STATUS_SELESAI = "Selesai";
    public static final String STATUS_DIBATALKAN = "Dibatalkan";

    private int id;
    private int lapanganId;
    private int pelangganId;
    private LocalDate tanggal;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    private double totalBiaya;
    private String status;

    public Reservasi(int id, int lapanganId, int pelangganId, LocalDate tanggal,
            LocalTime jamMulai, LocalTime jamSelesai, double totalBiaya, String status) {
        this.id = id;
        this.lapanganId = lapanganId;
        this.pelangganId = pelangganId;
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.totalBiaya = totalBiaya;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLapanganId() {
        return lapanganId;
    }

    public void setLapanganId(int lapanganId) {
        this.lapanganId = lapanganId;
    }

    public int getPelangganId() {
        return pelangganId;
    }

    public void setPelangganId(int pelangganId) {
        this.pelangganId = pelangganId;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public LocalTime getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(LocalTime jamMulai) {
        this.jamMulai = jamMulai;
    }

    public LocalTime getJamSelesai() {
        return jamSelesai;
    }

    public void setJamSelesai(LocalTime jamSelesai) {
        this.jamSelesai = jamSelesai;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(double totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /** Membuat salinan objek Reservasi dengan ID baru (misalnya dari auto-increment). */
    public Reservasi denganId(int idBaru) {
        return new Reservasi(idBaru, lapanganId, pelangganId, tanggal,
                jamMulai, jamSelesai, totalBiaya, status);
    }

    /** Membuat salinan objek Reservasi dengan status baru. */
    public Reservasi denganStatus(String statusBaru) {
        return new Reservasi(id, lapanganId, pelangganId, tanggal,
                jamMulai, jamSelesai, totalBiaya, statusBaru);
    }

    /** Bernilai true selama reservasi belum dibatalkan sehingga slot jadwal masih ditahan. */
    public boolean menahanJadwal() {
        return !STATUS_DIBATALKAN.equalsIgnoreCase(status);
    }
}
