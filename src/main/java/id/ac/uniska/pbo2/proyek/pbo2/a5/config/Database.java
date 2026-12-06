
package id.ac.uniska.pbo2.proyek.pbo2.a5.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Database {

    private static final String CONFIG_FILE = "config.properties";

    private Database() {
    }

    private static Properties loadConfig() {
        Properties properties = new Properties();

        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException(
                "Gagal membaca file " + CONFIG_FILE
                + ". Pastikan file berada di folder utama project.", e
            );
        }

        return properties;
    }

    public static Connection getConnection() throws SQLException {
        Properties config = loadConfig();

        String url = config.getProperty("db.url");
        String username = config.getProperty("db.username");
        String password = config.getProperty("db.password", "");

        if (url == null || username == null) {
            throw new IllegalStateException(
                "Konfigurasi db.url atau db.username belum tersedia."
            );
        }

        return DriverManager.getConnection(url, username, password);
    }

    public static void testConnection() throws SQLException {
        try (Connection connection = getConnection()) {
            System.out.println("Koneksi database berhasil!");
        }
    }
}
