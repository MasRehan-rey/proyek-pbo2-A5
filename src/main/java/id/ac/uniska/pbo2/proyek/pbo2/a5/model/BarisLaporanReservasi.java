/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Satu baris laporan reservasi hasil JOIN reservasi, pelanggan, dan lapangan.
 */
public record BarisLaporanReservasi(int id, String namaLapangan, String namaPelanggan, LocalDate tanggal, LocalTime jamMulai, LocalTime jamSelesai, double totalBiaya, String status) {

}
