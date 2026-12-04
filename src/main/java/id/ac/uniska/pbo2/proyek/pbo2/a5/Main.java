
package id.ac.uniska.pbo2.proyek.pbo2.a5;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.proyek.pbo2.a5.controller.LapanganController;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori.LapanganDaoMemori;
import id.ac.uniska.pbo2.proyek.pbo2.a5.view.FormMasterLapangan;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        try {
            FlatLightLaf.setup();
        } catch (Exception e) {
            System.err.println("FlatLaf gagal: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            LapanganDaoMemori dao = new LapanganDaoMemori();
            LapanganController controller = new LapanganController(dao);
            FormMasterLapangan form = new FormMasterLapangan(controller);

            JFrame frame = new JFrame("Aplikasi Reservasi Lapangan Olahraga");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(form);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
