
package id.ac.uniska.pbo2.proyek.pbo2.a5.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Database {
    private static final Path FILE = Path.of("config.properties");

    private Database() {}

    public static Connection getConnection() throws SQLException {
        if (!Files.exists(FILE)) {
            throw new SQLException(
                "config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.");
        }

        Properties p = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            p.load(reader);
        } catch (IOException e) {
            throw new SQLException("Gagal membaca config.properties.", e);
        }

        String url = p.getProperty("db.url");
        String user = p.getProperty("db.username");
        String password = p.getProperty("db.password", "");

        if (url == null || user == null) {
            throw new SQLException("Konfigurasi db.url atau db.username belum diisi.");
        }
        return DriverManager.getConnection(url, user, password);
}
    
public static void testConnection() throws SQLException {
    try (Connection ignored = getConnection()) {
        // koneksi berhasil; try-with-resources menutup koneksi
        }
    }
}