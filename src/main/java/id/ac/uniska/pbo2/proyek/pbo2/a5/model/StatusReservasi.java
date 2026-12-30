/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.model;

/**
 *
 * @author user
 */
public enum StatusReservasi {
    SEMUA("Semua status"), MENUNGGU("Menunggu"), DIKONFIRMASI("Dikonfirmasi"), SELESAI("Selesai"), DIBATALKAN("Dibatalkan");
    private final String label;

    StatusReservasi(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }

    public String nilaiDatabase() {
        return switch (this) {
            case SEMUA ->
                null;
            case MENUNGGU ->
                "Menunggu";
            case DIKONFIRMASI ->
                "Dikonfirmasi";
            case SELESAI ->
                "Selesai";
            case DIBATALKAN ->
                "Dibatalkan";
        };
    }
}
