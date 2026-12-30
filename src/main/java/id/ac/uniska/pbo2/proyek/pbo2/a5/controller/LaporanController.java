/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.controller;

import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.DataAksesException;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.LaporanDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.StatusReservasi;
import id.ac.uniska.pbo2.proyek.pbo2.a5.util.EksporCsv;
import id.ac.uniska.pbo2.proyek.pbo2.a5.util.Format;
import id.ac.uniska.pbo2.proyek.pbo2.a5.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.table.TableModel;

/**
 *
 * @author user
 */
public class LaporanController {

    private final LaporanDao dao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;
        LocalDate sekarang = LocalDate.now();
        view.setRentang(Format.tanggal(sekarang.withDayOfMonth(1)), Format.tanggal(sekarang));
        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> ekspor());
        view.getCetakButton().addActionListener(e -> cetak());
    }

    public void segarkan() {
        try {
            LocalDate dari = Format.parseTanggal(view.getDari());
            LocalDate sampai = Format.parseTanggal(view.getSampai());
            if (dari.isAfter(sampai)) {
                view.tampilkanPeringatan("Tanggal awal tidak boleh setelah tanggal akhir.");
                return;
            }
            StatusReservasi status = view.getStatus();
            var daftar = dao.daftar(dari, sampai, status);
            var rekap = dao.rekap(dari, sampai);
            view.tampilkanLaporan(daftar, rekap);
            double total = daftar.stream().mapToDouble(x -> x.totalBiaya()).sum();
            view.tampilkanRingkasan(daftar.size() + " reservasi, total nilai " + Format.rupiah(total));
        } catch (DateTimeParseException ex) {
            view.tampilkanPeringatan("Tanggal harus berformat dd/MM/yyyy dan merupakan tanggal kalender yang valid.");
        } catch (DataAksesException ex) {
            view.tampilkanKesalahan(ex.getMessage());
        }
    }

    private void ekspor() {
        Path tujuan = view.pilihFileCsv("laporan_reservasi.csv");
        if (tujuan == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getModelAktif(), tujuan);
            view.tampilkanInfo("CSV berhasil disimpan: " + tujuan.getFileName());
        } catch (IOException | RuntimeException ex) {
            view.tampilkanKesalahan("CSV gagal disimpan: " + ex.getMessage());
        }
    }

    private void cetak() {
        try {
            boolean selesai = view.cetakTabelAktif("Laporan Reservasi A5");
            if (!selesai) {
                view.tampilkanInfo("Pencetakan dibatalkan.");
            }
        } catch (PrinterException ex) {
            view.tampilkanKesalahan("Tabel gagal dicetak: " + ex.getMessage());
        }
    }
}   
