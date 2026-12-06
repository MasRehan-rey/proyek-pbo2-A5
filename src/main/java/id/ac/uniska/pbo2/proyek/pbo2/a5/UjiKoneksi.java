
package id.ac.uniska.pbo2.proyek.pbo2.a5;

import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

public class UjiKoneksi {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     PENGUJIAN KONEKSI DATABASE");
        System.out.println("================================");

        try (Connection connection = Database.getConnection()) {

            DatabaseMetaData metadata = connection.getMetaData();

            System.out.println("Status       : BERHASIL");
            System.out.println("Database     : " + connection.getCatalog());
            System.out.println("URL          : " + metadata.getURL());
            System.out.println("Driver       : " + metadata.getDriverName());
            System.out.println("Versi Driver : " + metadata.getDriverVersion());

        } catch (SQLException e) {

            System.out.println("Status : GAGAL");
            System.out.println("Pesan  : " + e.getMessage());

            e.printStackTrace();
        }

        System.out.println("================================");
    }
}
