package id.ac.uniska.pbo2.proyek.pbo2.a5.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori.LapanganDaoMemori;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori.PelangganDaoMemori;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori.ReservasiDaoMemori;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Reservasi;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ReservasiServiceTest {

    private static final LocalDate TANGGAL = LocalDate.of(2026, 12, 20);

    private LapanganDaoMemori lapanganDao;
    private PelangganDaoMemori pelangganDao;
    private ReservasiDaoMemori reservasiDao;
    private ReservasiService service;

    private Lapangan futsalA;
    private Lapangan basketRusak;
    private Pelanggan andi;
    private Pelanggan budi;

    @BeforeEach
    void siapkanData() {
        lapanganDao = new LapanganDaoMemori();
        pelangganDao = new PelangganDaoMemori();
        reservasiDao = new ReservasiDaoMemori();
        service = new ReservasiService(lapanganDao, pelangganDao, reservasiDao);

        futsalA = new Lapangan(1, "Lapangan Futsal A", "Futsal", 150000.0, "Tersedia");
        basketRusak = new Lapangan(2, "Lapangan Basket", "Basket", 100000.0, "Tidak Tersedia");
        lapanganDao.insert(futsalA);
        lapanganDao.insert(basketRusak);

        andi = new Pelanggan(1, "Andi Saputra", "081234567801", "andi@example.com");
        budi = new Pelanggan(2, "Budi Santoso", "081234567802", "budi@example.com");
        pelangganDao.insert(andi);
        pelangganDao.insert(budi);
    }

    @Test
    @DisplayName("Reservasi berhasil: total biaya dihitung otomatis dan status awal Menunggu")
    void buatReservasiBerhasil() throws AturanReservasiException {
        Reservasi r = service.buatReservasi(
                futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(8, 0), LocalTime.of(10, 0));

        assertTrue(r.getId() > 0);
        assertEquals(300000.0, r.getTotalBiaya(), 0.01);
        assertEquals(Reservasi.STATUS_MENUNGGU, r.getStatus());
        assertEquals(1, reservasiDao.findAll().size());
    }

    @Test
    @DisplayName("Reservasi ditolak jika lapangan sedang Tidak Tersedia")
    void buatReservasiDitolakJikaLapanganTidakTersedia() {
        AturanReservasiException e = assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(basketRusak.getId(), andi.getId(), TANGGAL,
                        LocalTime.of(8, 0), LocalTime.of(9, 0)));
        assertTrue(e.getMessage().toLowerCase().contains("tidak tersedia"));
    }

    @Test
    @DisplayName("Reservasi ditolak jika lapangan atau pelanggan tidak ditemukan")
    void buatReservasiDitolakJikaMasterTidakDitemukan() {
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(99, andi.getId(), TANGGAL,
                        LocalTime.of(8, 0), LocalTime.of(9, 0)));
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), 99, TANGGAL,
                        LocalTime.of(8, 0), LocalTime.of(9, 0)));
    }

    @Test
    @DisplayName("Reservasi ditolak jika jam selesai tidak lebih besar dari jam mulai")
    void buatReservasiDitolakJikaRentangJamTidakValid() {
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                        LocalTime.of(10, 0), LocalTime.of(10, 0)));
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                        LocalTime.of(11, 0), LocalTime.of(9, 0)));
    }

    @Test
    @DisplayName("Reservasi ditolak jika di luar jam operasional atau kurang dari durasi minimal")
    void buatReservasiDitolakJikaDiLuarOperasionalAtauTerlaluSingkat() {
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                        LocalTime.of(5, 0), LocalTime.of(7, 0)));
        assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                        LocalTime.of(8, 0), LocalTime.of(8, 15)));
    }

    @Test
    @DisplayName("Reservasi ditolak jika jadwal bertumpang tindih pada lapangan dan tanggal sama")
    void buatReservasiDitolakJikaJadwalBentrok() throws AturanReservasiException {
        service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(9, 0), LocalTime.of(11, 0));

        assertFalse(service.cekKetersediaan(futsalA.getId(), TANGGAL,
                LocalTime.of(10, 0), LocalTime.of(12, 0)));

        AturanReservasiException e = assertThrows(AturanReservasiException.class,
                () -> service.buatReservasi(futsalA.getId(), budi.getId(), TANGGAL,
                        LocalTime.of(10, 0), LocalTime.of(12, 0)));
        assertTrue(e.getMessage().toLowerCase().contains("terisi"));
    }

    @Test
    @DisplayName("Reservasi diizinkan jika jadwal tepat bersebelahan tanpa tumpang tindih")
    void buatReservasiDiizinkanJikaBersebelahan() throws AturanReservasiException {
        service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(9, 0), LocalTime.of(11, 0));

        assertTrue(service.cekKetersediaan(futsalA.getId(), TANGGAL,
                LocalTime.of(11, 0), LocalTime.of(12, 0)));

        Reservasi kedua = service.buatReservasi(futsalA.getId(), budi.getId(), TANGGAL,
                LocalTime.of(11, 0), LocalTime.of(12, 0));
        assertEquals(150000.0, kedua.getTotalBiaya(), 0.01);
        assertEquals(2, reservasiDao.findByLapanganDanTanggal(futsalA.getId(), TANGGAL).size());
    }

    @Test
    @DisplayName("Konfirmasi mengubah status Menunggu menjadi Dikonfirmasi")
    void konfirmasiBerhasil() throws AturanReservasiException {
        Reservasi r = service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(8, 0), LocalTime.of(9, 0));

        Reservasi hasil = service.konfirmasi(r.getId());

        assertEquals(Reservasi.STATUS_DIKONFIRMASI, hasil.getStatus());
        assertEquals(Reservasi.STATUS_DIKONFIRMASI, reservasiDao.findById(r.getId()).getStatus());
    }

    @Test
    @DisplayName("Konfirmasi dua kali ditolak karena status sudah berubah")
    void konfirmasiDuaKaliDitolak() throws AturanReservasiException {
        Reservasi r = service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(8, 0), LocalTime.of(9, 0));
        service.konfirmasi(r.getId());

        assertThrows(AturanReservasiException.class, () -> service.konfirmasi(r.getId()));
    }

    @Test
    @DisplayName("Pembatalan melepaskan jadwal sehingga slot dapat dipesan kembali")
    void batalkanMelepaskanJadwal() throws AturanReservasiException {
        Reservasi r = service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(14, 0), LocalTime.of(16, 0));

        Reservasi dibatalkan = service.batalkan(r.getId());
        assertEquals(Reservasi.STATUS_DIBATALKAN, dibatalkan.getStatus());
        assertTrue(service.cekKetersediaan(futsalA.getId(), TANGGAL,
                LocalTime.of(14, 0), LocalTime.of(16, 0)));

        Reservasi pesanUlang = service.buatReservasi(futsalA.getId(), budi.getId(), TANGGAL,
                LocalTime.of(14, 0), LocalTime.of(16, 0));
        assertEquals(Reservasi.STATUS_MENUNGGU, pesanUlang.getStatus());
    }

    @Test
    @DisplayName("Reservasi yang sudah selesai tidak dapat dibatalkan")
    void selesaikanDanTolakPembatalanSetelahSelesai() throws AturanReservasiException {
        Reservasi r = service.buatReservasi(futsalA.getId(), andi.getId(), TANGGAL,
                LocalTime.of(16, 0), LocalTime.of(17, 0));

        // Belum dikonfirmasi tidak bisa langsung diselesaikan
        assertThrows(AturanReservasiException.class, () -> service.selesaikan(r.getId()));

        service.konfirmasi(r.getId());
        Reservasi selesai = service.selesaikan(r.getId());
        assertEquals(Reservasi.STATUS_SELESAI, selesai.getStatus());

        assertThrows(AturanReservasiException.class, () -> service.batalkan(r.getId()));
    }

    @ParameterizedTest(name = "tarif {0}, {1} sampai {2} -> total {3}")
    @CsvSource({
        "150000, 08:00, 09:00, 150000",
        "150000, 08:00, 09:30, 225000",
        "50000, 10:00, 12:00, 100000",
        "75000, 18:00, 21:00, 225000"
    })
    void hitungTotalBiayaSesuaiDurasiDanTarif(double tarif, String mulai,
            String selesai, double harapan) throws AturanReservasiException {
        double aktual = ReservasiService.hitungTotalBiaya(
                tarif, LocalTime.parse(mulai), LocalTime.parse(selesai));
        assertEquals(harapan, aktual, 0.01);
    }
}
