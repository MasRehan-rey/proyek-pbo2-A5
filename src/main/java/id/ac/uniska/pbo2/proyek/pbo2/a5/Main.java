/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.ac.uniska.pbo2.proyek.pbo2.a5;

/**
 *
 * @author Raihan
 */
public class Main {

    public static void main(String[] args) {

        try {
            com.formdev.flatlaf.FlatLightLaf.setup();
        } catch (Exception e) {
            System.err.println("Gagal mengatur FlatLaf: " + e.getMessage());
        }

        java.awt.EventQueue.invokeLater(() -> {
            System.out.println("Aplikasi Reservasi Lapangan Olahraga");
            System.out.println("FlatLaf berhasil diinisialisasi!");
        });
    }
}
