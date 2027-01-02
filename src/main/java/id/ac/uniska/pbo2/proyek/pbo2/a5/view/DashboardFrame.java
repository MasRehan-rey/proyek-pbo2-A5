/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.view;

import com.formdev.flatlaf.FlatLightLaf;

/**
 *
 * @author Raihan
 */
public class DashboardFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DashboardFrame.class.getName());

    /**
     * Creates new form DashboardFrame
     */
    
public DashboardFrame() {
    initComponents();

    setTitle("Aplikasi Reservasi Lapangan Olahraga - Admin");
    setSize(1150, 750);
    setMinimumSize(new java.awt.Dimension(950, 600));
    setLocationRelativeTo(null);

    // Konfigurasi halaman
    final java.awt.CardLayout cards = new java.awt.CardLayout();
    cardPanel.removeAll();
    cardPanel.setLayout(cards);

    // =====================================
    // MEMBUAT DASHBOARD STATISTIK
    // =====================================

    dashboardPanel.setLayout(new java.awt.BorderLayout(15, 20));
    dashboardPanel.setBorder(
        javax.swing.BorderFactory.createEmptyBorder(25, 25, 25, 25)
    );

    dashboardLabel.setText("Dashboard");
    dashboardLabel.setFont(
        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26)
    );

    javax.swing.JLabel subJudul = new javax.swing.JLabel(
        "Ringkasan aktivitas aplikasi reservasi lapangan"
    );
    subJudul.setFont(new java.awt.Font("Segoe UI", 0, 14));

    javax.swing.JPanel header = new javax.swing.JPanel(
        new java.awt.BorderLayout(0, 5)
    );
    header.setOpaque(false);
    header.add(dashboardLabel, java.awt.BorderLayout.NORTH);
    header.add(subJudul, java.awt.BorderLayout.CENTER);

    // Panel statistik
    javax.swing.JPanel statistikPanel = new javax.swing.JPanel(
        new java.awt.GridLayout(2, 2, 20, 20)
    );
    statistikPanel.setOpaque(false);

    // Mengatur tampilan kartu
    aturKartu(
        lapanganPanel,
        lapanganJudulLabel,
        lapanganPesanLabel,
        "LAPANGAN",
        "0",
        new java.awt.Color(59, 130, 246)
    );

    aturKartu(
        pelangganPanel,
        pelangganJudulLabel,
        pelangganPesanLabel,
        "PELANGGAN",
        "0",
        new java.awt.Color(16, 185, 129)
    );

    aturKartu(
        reservasiPanel,
        reservasiJudulLabel,
        reservasiPesanLabel,
        "RESERVASI",
        "0",
        new java.awt.Color(245, 158, 11)
    );

    aturKartu(
        pendapatanPanel,
        pendapatanJudulLabel,
        pendapatanPesanLabel,
        "PENDAPATAN",
        "Rp0",
        new java.awt.Color(139, 92, 246)
    );

    statistikPanel.add(lapanganPanel);
    statistikPanel.add(pelangganPanel);
    statistikPanel.add(reservasiPanel);
    statistikPanel.add(pendapatanPanel);

    // Informasi aplikasi
    informasiPanel.setOpaque(false);
    informasiPanel.setBorder(
        javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(
                new java.awt.Color(220, 220, 220)
            ),
            javax.swing.BorderFactory.createEmptyBorder(
                15, 15, 15, 15
            )
        )
    );

    informasiJudulLabel.setText("Informasi Aplikasi");
    informasiJudulLabel.setFont(
        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18)
    );

    jLabel10.setText(
        "Aplikasi Reservasi Lapangan Olahraga | Admin Panel"
    );

    dashboardPanel.removeAll();
    dashboardPanel.add(header, java.awt.BorderLayout.NORTH);
    dashboardPanel.add(statistikPanel, java.awt.BorderLayout.CENTER);
    dashboardPanel.add(informasiPanel, java.awt.BorderLayout.SOUTH);

    // =====================================
    // NAVIGASI HALAMAN
    // =====================================

    cardPanel.add(dashboardPanel, "dashboard");

    id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.LapanganDaoJdbc lapDao =
        new id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.LapanganDaoJdbc();

    id.ac.uniska.pbo2.proyek.pbo2.a5.controller.LapanganController lapCtrl =
        new id.ac.uniska.pbo2.proyek.pbo2.a5.controller.LapanganController(lapDao);

    cardPanel.add(new FormMasterLapangan(lapCtrl), "lapangan");

    cardPanel.add(
        new FormMasterPelanggan(
            new id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.PelangganDaoJdbc()
        ),
        "pelanggan"
    );

    cardPanel.add(new FormReservasi(), "reservasi");
    cardPanel.add(new PanelLaporan(), "laporan");

    dashboardButton.addActionListener(e -> {
        refreshDashboardStats();
        cards.show(cardPanel, "dashboard");
    });

    lapanganButton.addActionListener(
        e -> cards.show(cardPanel, "lapangan")
    );

    pelangganButton.addActionListener(
        e -> cards.show(cardPanel, "pelanggan")
    );

    transaksiButton.addActionListener(
        e -> cards.show(cardPanel, "reservasi")
    );

    laporanButton.addActionListener(
        e -> cards.show(cardPanel, "laporan")
    );

    logoutButton.addActionListener(e -> {
        dispose();
        new DialogLogin(null, true).setVisible(true);
    });

    // Tampilkan dashboard sebagai halaman awal
    getContentPane().remove(dashboardPanel);
    getContentPane().add(cardPanel, java.awt.BorderLayout.CENTER);

    refreshDashboardStats();

    revalidate();
    repaint();
}


private void aturKartu(
    javax.swing.JPanel panel,
    javax.swing.JLabel judul,
    javax.swing.JLabel nilai,
    String teksJudul,
    String teksNilai,
    java.awt.Color aksen
) {
    panel.removeAll();

    panel.setLayout(new java.awt.BorderLayout(10, 15));
    panel.setBackground(java.awt.Color.WHITE);
    panel.setOpaque(true);

    panel.setBorder(
        javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(
                new java.awt.Color(225, 230, 238)
            ),
            javax.swing.BorderFactory.createEmptyBorder(
                22, 22, 22, 22
            )
        )
    );

    judul.setText(teksJudul);
    judul.setFont(
        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15)
    );
    judul.setForeground(new java.awt.Color(90, 100, 115));

    nilai.setText(teksNilai);
    nilai.setFont(
        new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 30)
    );
    nilai.setForeground(aksen);

    javax.swing.JPanel isi = new javax.swing.JPanel(
        new java.awt.BorderLayout(0, 15)
    );
    isi.setOpaque(false);

    isi.add(judul, java.awt.BorderLayout.NORTH);
    isi.add(nilai, java.awt.BorderLayout.CENTER);

    panel.add(isi, java.awt.BorderLayout.CENTER);
}


private void refreshDashboardStats() {
    String sqlLapangan =
        "SELECT COUNT(*) FROM lapangan";

    String sqlPelanggan =
        "SELECT COUNT(*) FROM pelanggan";

    String sqlReservasi =
        "SELECT COUNT(*) FROM reservasi";

    String sqlPendapatan =
        "SELECT COALESCE(SUM(total_biaya), 0) "
        + "FROM reservasi WHERE status = 'Selesai'";

    try (
        java.sql.Connection conn =
            id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database.getConnection()
    ) {
        int jumlahLapangan = hitung(conn, sqlLapangan);
        int jumlahPelanggan = hitung(conn, sqlPelanggan);
        int jumlahReservasi = hitung(conn, sqlReservasi);

        java.math.BigDecimal pendapatan =
            ambilPendapatan(conn, sqlPendapatan);

        lapanganPesanLabel.setText(
            String.valueOf(jumlahLapangan)
        );

        pelangganPesanLabel.setText(
            String.valueOf(jumlahPelanggan)
        );

        reservasiPesanLabel.setText(
            String.valueOf(jumlahReservasi)
        );

        java.text.NumberFormat rupiah =
            java.text.NumberFormat.getCurrencyInstance(
                new java.util.Locale("id", "ID")
            );

        pendapatanPesanLabel.setText(
            rupiah.format(pendapatan)
        );

    } catch (java.sql.SQLException ex) {
        lapanganPesanLabel.setText("-");
        pelangganPesanLabel.setText("-");
        reservasiPesanLabel.setText("-");
        pendapatanPesanLabel.setText("-");

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Gagal mengambil statistik dashboard:\n"
            + ex.getMessage(),
            "Database Error",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

private int hitung(
    java.sql.Connection conn,
    String sql
) throws java.sql.SQLException {

    try (
        java.sql.PreparedStatement ps =
            conn.prepareStatement(sql);

        java.sql.ResultSet rs = ps.executeQuery()
    ) {
        if (rs.next()) {
            return rs.getInt(1);
        }

        return 0;
    }
}

private java.math.BigDecimal ambilPendapatan(
    java.sql.Connection conn,
    String sql
) throws java.sql.SQLException {

    try (
        java.sql.PreparedStatement ps =
            conn.prepareStatement(sql);

        java.sql.ResultSet rs = ps.executeQuery()
    ) {
        if (rs.next()) {
            return rs.getBigDecimal(1);
        }

        return java.math.BigDecimal.ZERO;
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
        reservasiLabel = new javax.swing.JLabel();
        adminLabel = new javax.swing.JLabel();
        sidebarPanel = new javax.swing.JPanel();
        menuLabel = new javax.swing.JLabel();
        dashboardButton = new javax.swing.JButton();
        lapanganButton = new javax.swing.JButton();
        pelangganButton = new javax.swing.JButton();
        transaksiButton = new javax.swing.JButton();
        laporanButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        dashboardPanel = new javax.swing.JPanel();
        dashboardLabel = new javax.swing.JLabel();
        cardPanel = new javax.swing.JPanel();
        lapanganPanel = new javax.swing.JPanel();
        lapanganJudulLabel = new javax.swing.JLabel();
        lapanganPesanLabel = new javax.swing.JLabel();
        pelangganPanel = new javax.swing.JPanel();
        pelangganJudulLabel = new javax.swing.JLabel();
        pelangganPesanLabel = new javax.swing.JLabel();
        reservasiPanel = new javax.swing.JPanel();
        reservasiJudulLabel = new javax.swing.JLabel();
        reservasiPesanLabel = new javax.swing.JLabel();
        pendapatanPanel = new javax.swing.JPanel();
        pendapatanJudulLabel = new javax.swing.JLabel();
        pendapatanPesanLabel = new javax.swing.JLabel();
        informasiPanel = new javax.swing.JPanel();
        informasiJudulLabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        atasPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        atasPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        reservasiLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        reservasiLabel.setText("RESERVASI LAPANGAN");
        atasPanel.add(reservasiLabel);

        adminLabel.setText("Dashboard Admin");
        atasPanel.add(adminLabel);

        getContentPane().add(atasPanel, java.awt.BorderLayout.PAGE_START);

        sidebarPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        sidebarPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 5));

        menuLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        menuLabel.setText("MENU UTAMA");
        sidebarPanel.add(menuLabel);

        dashboardButton.setText("Dashboard");
        sidebarPanel.add(dashboardButton);

        lapanganButton.setText("Data Lapangan");
        sidebarPanel.add(lapanganButton);

        pelangganButton.setText("Data Pelanggan");
        sidebarPanel.add(pelangganButton);

        transaksiButton.setText("Transaksi Reservasi");
        sidebarPanel.add(transaksiButton);

        laporanButton.setText("Laporan");
        sidebarPanel.add(laporanButton);

        logoutButton.setText("Logout");
        sidebarPanel.add(logoutButton);

        getContentPane().add(sidebarPanel, java.awt.BorderLayout.LINE_START);

        dashboardPanel.setLayout(new java.awt.BorderLayout());

        dashboardLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        dashboardLabel.setText("Dashboard");
        dashboardPanel.add(dashboardLabel, java.awt.BorderLayout.PAGE_START);

        cardPanel.setLayout(new java.awt.GridLayout(0, 2));

        lapanganPanel.setForeground(new java.awt.Color(204, 204, 0));
        lapanganPanel.setLayout(new java.awt.GridLayout(0, 1));

        lapanganJudulLabel.setText("Lapangan");
        lapanganPanel.add(lapanganJudulLabel);
        lapanganPanel.add(lapanganPesanLabel);

        cardPanel.add(lapanganPanel);

        pelangganPanel.setLayout(new java.awt.GridLayout(0, 1));

        pelangganJudulLabel.setText("Pelanggan");
        pelangganPanel.add(pelangganJudulLabel);
        pelangganPanel.add(pelangganPesanLabel);

        cardPanel.add(pelangganPanel);

        reservasiPanel.setLayout(new java.awt.GridLayout(0, 1));

        reservasiJudulLabel.setText("Reservasi");
        reservasiPanel.add(reservasiJudulLabel);
        reservasiPanel.add(reservasiPesanLabel);

        cardPanel.add(reservasiPanel);

        pendapatanPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 5));

        pendapatanJudulLabel.setText("Pendapatan");
        pendapatanPanel.add(pendapatanJudulLabel);
        pendapatanPanel.add(pendapatanPesanLabel);

        cardPanel.add(pendapatanPanel);

        dashboardPanel.add(cardPanel, java.awt.BorderLayout.CENTER);

        informasiPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 5));

        informasiJudulLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        informasiJudulLabel.setText("Informasi Aplikasi");
        informasiPanel.add(informasiJudulLabel);
        informasiPanel.add(jLabel10);

        dashboardPanel.add(informasiPanel, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(dashboardPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        FlatLightLaf.setup();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DashboardFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adminLabel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JButton dashboardButton;
    private javax.swing.JLabel dashboardLabel;
    private javax.swing.JPanel dashboardPanel;
    private javax.swing.JLabel informasiJudulLabel;
    private javax.swing.JPanel informasiPanel;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JButton lapanganButton;
    private javax.swing.JLabel lapanganJudulLabel;
    private javax.swing.JPanel lapanganPanel;
    private javax.swing.JLabel lapanganPesanLabel;
    private javax.swing.JButton laporanButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JLabel menuLabel;
    private javax.swing.JButton pelangganButton;
    private javax.swing.JLabel pelangganJudulLabel;
    private javax.swing.JPanel pelangganPanel;
    private javax.swing.JLabel pelangganPesanLabel;
    private javax.swing.JLabel pendapatanJudulLabel;
    private javax.swing.JPanel pendapatanPanel;
    private javax.swing.JLabel pendapatanPesanLabel;
    private javax.swing.JLabel reservasiJudulLabel;
    private javax.swing.JLabel reservasiLabel;
    private javax.swing.JPanel reservasiPanel;
    private javax.swing.JLabel reservasiPesanLabel;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JButton transaksiButton;
    // End of variables declaration//GEN-END:variables
}
