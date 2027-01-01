package id.ac.uniska.pbo2.proyek.pbo2.a5.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Central MySQL connection provider. Reads config.properties from project root or classpath. */
public final class Database {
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
