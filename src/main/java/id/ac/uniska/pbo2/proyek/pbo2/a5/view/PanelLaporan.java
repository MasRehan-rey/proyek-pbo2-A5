/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.view;

/**
 *
 * @author Raihan
 */
public class PanelLaporan extends javax.swing.JPanel {

    /**
     * Creates new form PanelLaporan
     */
    
private final id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.ReservasiDaoJdbc dao =
        new id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.ReservasiDaoJdbc();

private final javax.swing.table.DefaultTableModel laporanModel =
        new javax.swing.table.DefaultTableModel(
                new Object[]{
                    "ID", "Lapangan", "Pelanggan", "Tanggal",
                    "Mulai", "Selesai", "Biaya", "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

private final javax.swing.table.DefaultTableModel rekapModel =
        new javax.swing.table.DefaultTableModel(
                new Object[]{
                    "Lapangan", "Jenis",
                    "Jumlah Reservasi", "Total Pendapatan"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

// =========================================
// CONSTRUCTOR
// =========================================

public PanelLaporan() {
    initComponents();

    reservasiTabel.setModel(laporanModel);
    rekapTabel.setModel(rekapModel);

    statusCombo.setModel(
            new javax.swing.DefaultComboBoxModel<>(
                    new String[]{
                        "Semua",
                        "Menunggu",
                        "Dikonfirmasi",
                        "Selesai",
                        "Dibatalkan"
                    }
            )
    );

    // Default: seluruh bulan berjalan
    java.time.LocalDate sekarang = java.time.LocalDate.now();

    tglDariField.setText(
            sekarang.withDayOfMonth(1).toString()
    );

    tglSampaiField.setText(
            sekarang.withDayOfMonth(
                    sekarang.lengthOfMonth()
            ).toString()
    );

    jButton1.addActionListener(e -> muatLaporan());
    jButton2.addActionListener(e -> eksporCsv());
    jButton3.addActionListener(e -> cetak());

    // Muat ulang sesuai tab yang dibuka
    laporanTab.addChangeListener(e -> {
        if (laporanTab.getSelectedIndex() == 0) {
            muatLaporan();
        } else if (laporanTab.getSelectedIndex() == 1) {
            muatRekap();
        }
    });

    // Tampilkan laporan dan rekap awal
    muatLaporan();
    muatRekap();
}

// =========================================
// MEMUAT LAPORAN RESERVASI
// =========================================

private void muatLaporan() {
    try {
        java.time.LocalDate dari =
                java.time.LocalDate.parse(
                        tglDariField.getText().trim()
                );

        java.time.LocalDate sampai =
                java.time.LocalDate.parse(
                        tglSampaiField.getText().trim()
                );

        if (sampai.isBefore(dari)) {
            throw new IllegalArgumentException(
                    "Tanggal sampai tidak boleh sebelum tanggal dari."
            );
        }

        String status = statusCombo.getSelectedItem().toString();

        laporanModel.setRowCount(0);

        var rows = dao.laporan(dari, sampai, status);

        java.math.BigDecimal total = java.math.BigDecimal.ZERO;

        for (Object[] r : rows) {
            laporanModel.addRow(r);

            if (r[6] != null) {
                total = total.add(
                        new java.math.BigDecimal(r[6].toString())
                );
            }
        }

        java.text.NumberFormat rupiah =
                java.text.NumberFormat.getCurrencyInstance(
                        new java.util.Locale("id", "ID")
                );

        ringkasanLabel.setText(
                "Jumlah reservasi: " + rows.size()
                + " | Total nilai reservasi: "
                + rupiah.format(total)
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Gagal memuat laporan:\n" + e.getMessage(),
                "Laporan",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

// =========================================
// MEMUAT REKAP LAPANGAN
// =========================================

private void muatRekap() {
    try {
        rekapModel.setRowCount(0);

        var rows = dao.rekapLapangan();

        java.math.BigDecimal totalPendapatan =
                java.math.BigDecimal.ZERO;

        int totalReservasi = 0;

        for (Object[] r : rows) {
            rekapModel.addRow(r);

            totalReservasi += Integer.parseInt(
                    r[2].toString()
            );

            if (r[3] != null) {
                totalPendapatan = totalPendapatan.add(
                        new java.math.BigDecimal(r[3].toString())
                );
            }
        }

        java.text.NumberFormat rupiah =
                java.text.NumberFormat.getCurrencyInstance(
                        new java.util.Locale("id", "ID")
                );

        ringkasanLabel.setText(
                "Total reservasi: " + totalReservasi
                + " | Total pendapatan: "
                + rupiah.format(totalPendapatan)
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Gagal memuat rekap lapangan:\n" + e.getMessage(),
                "Rekap Lapangan",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

// =========================================
// EKSPOR CSV
// =========================================

private void eksporCsv() {
    javax.swing.JTable tabelAktif =
            laporanTab.getSelectedIndex() == 1
                    ? rekapTabel
                    : reservasiTabel;

    javax.swing.table.TableModel data =
            tabelAktif.getModel();

    javax.swing.JFileChooser fc =
            new javax.swing.JFileChooser();

    fc.setSelectedFile(
            new java.io.File(
                    laporanTab.getSelectedIndex() == 1
                            ? "rekap-lapangan.csv"
                            : "laporan-reservasi.csv"
            )
    );

    if (fc.showSaveDialog(this)
            != javax.swing.JFileChooser.APPROVE_OPTION) {
        return;
    }

    try (
        java.io.PrintWriter w =
                new java.io.PrintWriter(
                        fc.getSelectedFile(),
                        java.nio.charset.StandardCharsets.UTF_8
                )
    ) {
        // Header
        for (int c = 0; c < data.getColumnCount(); c++) {
            if (c > 0) {
                w.print(';');
            }

            w.print(data.getColumnName(c));
        }

        w.println();

        // Isi tabel
        for (int r = 0; r < data.getRowCount(); r++) {
            for (int c = 0; c < data.getColumnCount(); c++) {
                if (c > 0) {
                    w.print(';');
                }

                String nilai = String.valueOf(
                        data.getValueAt(r, c)
                );

                w.print(
                        "\"" + nilai.replace("\"", "\"\"") + "\""
                );
            }

            w.println();
        }

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Data berhasil diekspor ke CSV."
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Gagal mengekspor CSV:\n" + e.getMessage(),
                "Ekspor CSV",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

// =========================================
// CETAK LAPORAN
// =========================================

private void cetak() {
    try {
        javax.swing.JTable tabelAktif =
                laporanTab.getSelectedIndex() == 1
                        ? rekapTabel
                        : reservasiTabel;

        boolean berhasil = tabelAktif.print();

        if (!berhasil) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Proses cetak dibatalkan."
            );
        }

    } catch (java.awt.print.PrinterException e) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Gagal mencetak laporan:\n" + e.getMessage(),
                "Cetak",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        atasPanel = new javax.swing.JPanel();
        judulLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        tglDariLabel = new javax.swing.JLabel();
        tglDariField = new javax.swing.JTextField();
        tglSampaiLabel = new javax.swing.JLabel();
        tglSampaiField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        buttonPanel = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        tabPanel = new javax.swing.JPanel();
        laporanLabel = new javax.swing.JLabel();
        laporanTab = new javax.swing.JTabbedPane();
        reservasiScroll = new javax.swing.JScrollPane();
        reservasiTabel = new javax.swing.JTable();
        rekapScroll = new javax.swing.JScrollPane();
        rekapTabel = new javax.swing.JTable();
        ringkasanLabel = new javax.swing.JLabel();

        setLayout(new java.awt.BorderLayout());

        atasPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());

        judulLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        judulLabel.setText("Filter Laporan");
        atasPanel.add(judulLabel, java.awt.BorderLayout.PAGE_START);

        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 1, 1, 1));
        formPanel.setLayout(new java.awt.GridLayout(0, 2, 0, 8));

        tglDariLabel.setText("Tanggal Dari");
        formPanel.add(tglDariLabel);

        tglDariField.setText("dd/MM/yyyy");
        formPanel.add(tglDariField);

        tglSampaiLabel.setText("Tanggal Sampai");
        formPanel.add(tglSampaiLabel);

        tglSampaiField.setText("dd/MM/yyyy");
        formPanel.add(tglSampaiField);

        statusLabel.setText("Status Reservasi");
        formPanel.add(statusLabel);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        formPanel.add(statusCombo);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        buttonPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 1, 1, 1));
        buttonPanel.setLayout(new java.awt.GridLayout());

        jButton1.setBackground(new java.awt.Color(0, 102, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setText("Tampilkan");
        buttonPanel.add(jButton1);

        jButton2.setBackground(new java.awt.Color(0, 204, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setText("Ekspor CSV");
        buttonPanel.add(jButton2);

        jButton3.setBackground(new java.awt.Color(0, 204, 204));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setText("Cetak");
        jButton3.addActionListener(this::jButton3ActionPerformed);
        buttonPanel.add(jButton3);

        atasPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        add(atasPanel, java.awt.BorderLayout.PAGE_START);

        tabPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        tabPanel.setLayout(new java.awt.BorderLayout(0, 8));

        laporanLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        laporanLabel.setText("Hasil Laporan");
        tabPanel.add(laporanLabel, java.awt.BorderLayout.PAGE_START);

        reservasiTabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        reservasiScroll.setViewportView(reservasiTabel);

        laporanTab.addTab("Daftar Reservasi", reservasiScroll);

        rekapTabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        rekapScroll.setViewportView(rekapTabel);

        laporanTab.addTab("Rekap Lapangan", rekapScroll);

        tabPanel.add(laporanTab, java.awt.BorderLayout.CENTER);
        tabPanel.add(ringkasanLabel, java.awt.BorderLayout.PAGE_END);

        add(tabPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JLabel laporanLabel;
    private javax.swing.JTabbedPane laporanTab;
    private javax.swing.JScrollPane rekapScroll;
    private javax.swing.JTable rekapTabel;
    private javax.swing.JScrollPane reservasiScroll;
    private javax.swing.JTable reservasiTabel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JPanel tabPanel;
    private javax.swing.JTextField tglDariField;
    private javax.swing.JLabel tglDariLabel;
    private javax.swing.JTextField tglSampaiField;
    private javax.swing.JLabel tglSampaiLabel;
    // End of variables declaration//GEN-END:variables
}
