package id.ac.uniska.pbo2.proyek.pbo2.a5;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database;
import id.ac.uniska.pbo2.proyek.pbo2.a5.controller.LapanganController;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.LapanganDaoJdbc;
import id.ac.uniska.pbo2.proyek.pbo2.a5.view.FormMasterLapangan;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        try {
            FlatLightLaf.setup();
        } catch (Exception e) {
            System.err.println("FlatLaf gagal dimuat: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            try {
                Database.testConnection();
                LapanganController controller = new LapanganController(new LapanganDaoJdbc());
                FormMasterLapangan form = new FormMasterLapangan(controller);
                JFrame frame = new JFrame("Aplikasi Reservasi Lapangan Olahraga - Kelompok A5");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setContentPane(form);
                frame.setSize(900, 650);
                frame.setMinimumSize(new java.awt.Dimension(760, 540));
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Aplikasi tidak dapat terhubung ke database.\n\n"
                    + "Pastikan MariaDB/MySQL aktif dan database 'reservasi_lapangan' sudah diimpor.\n"
                    + "Periksa pengaturan koneksi pada config/Database.java.\n\nDetail: "
                    + e.getMessage(),
                    "Koneksi Database Gagal", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
