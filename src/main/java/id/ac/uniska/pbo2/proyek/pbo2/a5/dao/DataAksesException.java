package id.ac.uniska.pbo2.proyek.pbo2.a5.dao;

/**
 * Exception unchecked untuk kegagalan akses data (misalnya koneksi MySQL mati atau query gagal).
 * Sesuai kontrak Checkpoint 3 Kelompok A5 agar seluruh DAO JDBC dapat dikompilasi dan berjalan.
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
