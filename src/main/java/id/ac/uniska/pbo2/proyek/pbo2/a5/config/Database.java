package id.ac.uniska.pbo2.proyek.pbo2.a5.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Central MySQL connection provider. Reads config.properties from project root or classpath. */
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
    private static final Properties P = new Properties();
    static {
        try (InputStream in = Database.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) P.load(in);
            else try (InputStream file = new java.io.FileInputStream("config.properties")) { P.load(file); }
        } catch (IOException ignored) { }
    }
    private Database() {}
    public static Connection getConnection() throws SQLException {
        String url=P.getProperty("db.url", "jdbc:mysql://localhost:3306/reservasi_lapangan?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true");
        String user=P.getProperty("db.username", "root");
        String pass=P.getProperty("db.password", "");
        return DriverManager.getConnection(url,user,pass);
    }
    public static boolean testConnection() { try (Connection c=getConnection()) { return c.isValid(3); } catch(SQLException e) { return false; } }
}
    
public static void testConnection() throws SQLException {
    try (Connection ignored = getConnection()) {
        // koneksi berhasil; try-with-resources menutup koneksi
        }
    }
}