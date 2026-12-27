package id.ac.uniska.pbo2.proyek.pbo2.a5.service;

/**
 * Exception checked untuk pelanggaran aturan bisnis transaksi reservasi lapangan,
 * misalnya lapangan tidak tersedia, jadwal bertumpang tindih, atau perubahan status tidak sah.
 */
public class AturanReservasiException extends Exception {

    public AturanReservasiException(String pesan) {
        super(pesan);
    }
}
