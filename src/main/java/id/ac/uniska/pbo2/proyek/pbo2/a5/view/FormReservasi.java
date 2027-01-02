/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.view;

/**
 *
 * @author Raihan
 */

public class FormReservasi extends javax.swing.JPanel {

    // =========================================
    // INISIALISASI DAO DAN MODEL TABEL
    // =========================================

    private final id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.ReservasiDaoJdbc dao =
            new id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.ReservasiDaoJdbc();

    private final javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                    new Object[]{
                        "ID", "Lapangan", "Pelanggan",
                        "Tanggal", "Mulai", "Selesai",
                        "Biaya", "Status"
                    },
                    0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

<<<<<<< HEAD
=======
    private static final java.time.format.DateTimeFormatter FORMAT_TANGGAL =
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(java.time.format.ResolverStyle.STRICT);

>>>>>>> 10a9d53 (bagian ananda)
    // =========================================
    // CONSTRUCTOR
    // =========================================

    public FormReservasi() {
        initComponents();

        reservasiTabel.setModel(model);

        // Nilai awal form
        tanggalField.setText(
<<<<<<< HEAD
                java.time.LocalDate.now().toString()
=======
                java.time.LocalDate.now().format(FORMAT_TANGGAL)
>>>>>>> 10a9d53 (bagian ananda)
        );

        jamMulaiField.setText("08:00");
        jamSelesaiField.setText("09:00");

        // Menghubungkan tombol dengan fungsi
        cekButton.addActionListener(e -> cekJadwal());
        simpanButton.addActionListener(e -> simpan());

        konfirmasiButton.addActionListener(
                e -> ubahStatus("Dikonfirmasi")
        );

        batalkanButton.addActionListener(
                e -> ubahStatus("Dibatalkan")
        );

        selesaikanButton.addActionListener(
                e -> ubahStatus("Selesai")
        );

<<<<<<< HEAD
        // Memuat data awal
        muatPilihan();
        muatData();
=======
        // Tanggal pada tabel ditampilkan dengan format yang sama dengan input
        reservasiTabel.getColumnModel().getColumn(3).setCellRenderer(
                new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object v) {
                super.setValue(v instanceof java.sql.Date d
                        ? d.toLocalDate().format(FORMAT_TANGGAL) : v);
            }
        });

        // Memuat data awal
        muatPilihan();
        muatData();

        // Muat ulang saat halaman dibuka agar pelanggan/lapangan baru ikut muncul
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                muatPilihan();
                muatData();
            }
        });
>>>>>>> 10a9d53 (bagian ananda)
    }

    // =========================================
    // MEMUAT PILIHAN LAPANGAN DAN PELANGGAN
    // =========================================

    private void muatPilihan() {
        try {
<<<<<<< HEAD
=======
            Object lapanganLama = lapanganCombo.getSelectedItem();
            Object pelangganLama = pelangganCombo.getSelectedItem();

>>>>>>> 10a9d53 (bagian ananda)
            lapanganCombo.removeAllItems();

            for (var lapangan : dao.lapangan()) {
                lapanganCombo.addItem(lapangan.toString());
            }

            pelangganCombo.removeAllItems();

            for (var pelanggan : dao.pelanggan()) {
                pelangganCombo.addItem(pelanggan.toString());
            }

<<<<<<< HEAD
=======
            // Tidak ada pilihan otomatis, agar tidak salah memesan
            pilihUlang(lapanganCombo, lapanganLama);
            pilihUlang(pelangganCombo, pelangganLama);

>>>>>>> 10a9d53 (bagian ananda)
        } catch (RuntimeException e) {
            pesanError(
                    "Gagal memuat pilihan lapangan dan pelanggan:\n"
                    + e.getMessage()
            );
        }
    }

<<<<<<< HEAD
=======
    private void pilihUlang(javax.swing.JComboBox<String> combo, Object lama) {
        combo.setSelectedIndex(-1);
        combo.setSelectedItem(lama);
    }

>>>>>>> 10a9d53 (bagian ananda)
    // =========================================
    // VALIDASI TANGGAL
    // =========================================

    private java.time.LocalDate tanggal() {
        try {
            return java.time.LocalDate.parse(
<<<<<<< HEAD
                    tanggalField.getText().trim()
=======
                    tanggalField.getText().trim(), FORMAT_TANGGAL
>>>>>>> 10a9d53 (bagian ananda)
            );

        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException(
<<<<<<< HEAD
                    "Format tanggal harus YYYY-MM-DD.\n"
                    + "Contoh: 2027-01-05"
=======
                    "Format tanggal harus dd/MM/yyyy.\n"
                    + "Contoh: 05/01/2027"
>>>>>>> 10a9d53 (bagian ananda)
            );
        }
    }

    // =========================================
    // VALIDASI WAKTU
    // =========================================

    private java.time.LocalTime waktu(String nilai) {
        try {
            return java.time.LocalTime.parse(
                    nilai.trim()
            );

        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Format jam harus HH:mm.\n"
                    + "Contoh: 08:00"
            );
        }
    }

    // =========================================
    // MENGAMBIL ID DARI COMBOBOX
    // =========================================

    private int pilihan(javax.swing.JComboBox<String> combo) {
        Object item = combo.getSelectedItem();

        if (item == null) {
            throw new IllegalArgumentException(
                    "Pilih lapangan dan pelanggan terlebih dahulu."
            );
        }

        String nilai = item.toString();
        int posisi = nilai.lastIndexOf("#");

        if (posisi < 0) {
            throw new IllegalArgumentException(
                    "Format pilihan data tidak valid."
            );
        }

        try {
            return Integer.parseInt(
                    nilai.substring(
                            posisi + 1,
                            nilai.length() - 1
                    ).trim()
            );

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "ID pilihan tidak valid."
            );
        }
    }

    // =========================================
    // CEK KETERSEDIAAN JADWAL
    // =========================================

    private void cekJadwal() {
        try {
            int idLapangan = pilihan(lapanganCombo);

            java.time.LocalDate t = tanggal();

            java.time.LocalTime mulai =
                    waktu(jamMulaiField.getText());

            java.time.LocalTime selesai =
                    waktu(jamSelesaiField.getText());

            if (!selesai.isAfter(mulai)) {
                throw new IllegalArgumentException(
                        "Jam selesai harus setelah jam mulai."
                );
            }

            boolean tersedia = dao.tersedia(
                    idLapangan,
                    t,
                    mulai,
                    selesai
            );

            if (tersedia) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Jadwal lapangan tersedia.",
                        "Cek Ketersediaan",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Jadwal lapangan sudah terisi.\n"
                        + "Silakan pilih waktu lain.",
                        "Jadwal Tidak Tersedia",
                        javax.swing.JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (RuntimeException e) {
            pesanError(e.getMessage());
        }
    }

    // =========================================
    // SIMPAN RESERVASI
    // =========================================

    private void simpan() {
        try {
            int idLapangan = pilihan(lapanganCombo);
            int idPelanggan = pilihan(pelangganCombo);

            java.time.LocalDate t = tanggal();

            java.time.LocalTime mulai =
                    waktu(jamMulaiField.getText());

            java.time.LocalTime selesai =
                    waktu(jamSelesaiField.getText());

            if (!selesai.isAfter(mulai)) {
                throw new IllegalArgumentException(
                        "Jam selesai harus setelah jam mulai."
                );
            }

            // Simpan ke database
            dao.tambah(
                    idLapangan,
                    idPelanggan,
                    t,
                    mulai,
                    selesai
            );

            // Perbarui tabel
            muatData();

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Reservasi berhasil disimpan.",
                    "Berhasil",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

            // Reset input setelah berhasil
            bersihkanInput();

        } catch (RuntimeException e) {
            pesanError(e.getMessage());
        }
    }

    // =========================================
    // MEMUAT DATA RESERVASI
    // =========================================

    private void muatData() {
        try {
            model.setRowCount(0);

            for (Object[] data : dao.daftar()) {
                model.addRow(data);
            }

        } catch (RuntimeException e) {
            pesanError(
                    "Gagal memuat data reservasi:\n"
                    + e.getMessage()
            );
        }
    }

    // =========================================
    // MENGUBAH STATUS RESERVASI
    // =========================================

    private void ubahStatus(String status) {
        int baris = reservasiTabel.getSelectedRow();

        if (baris < 0) {
            pesanPeringatan(
                    "Pilih reservasi pada tabel terlebih dahulu."
            );
            return;
        }

        try {
            // Konversi indeks tampilan ke indeks model
            int barisModel =
                    reservasiTabel.convertRowIndexToModel(baris);

            int id = Integer.parseInt(
                    model.getValueAt(barisModel, 0).toString()
            );

            int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "Ubah status reservasi menjadi "
                    + status + "?",
                    "Konfirmasi Status",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            dao.status(id, status);

            muatData();

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Status reservasi berhasil diubah menjadi "
                    + status + ".",
                    "Berhasil",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

        } catch (RuntimeException e) {
            pesanError(e.getMessage());
        }
    }

    // =========================================
    // MEMBERSIHKAN INPUT
    // =========================================

    private void bersihkanInput() {
        tanggalField.setText(
<<<<<<< HEAD
                java.time.LocalDate.now().toString()
=======
                java.time.LocalDate.now().format(FORMAT_TANGGAL)
>>>>>>> 10a9d53 (bagian ananda)
        );

        jamMulaiField.setText("08:00");
        jamSelesaiField.setText("09:00");

        if (lapanganCombo.getItemCount() > 0) {
<<<<<<< HEAD
            lapanganCombo.setSelectedIndex(0);
        }

        if (pelangganCombo.getItemCount() > 0) {
            pelangganCombo.setSelectedIndex(0);
=======
            lapanganCombo.setSelectedIndex(-1);
        }

        if (pelangganCombo.getItemCount() > 0) {
            pelangganCombo.setSelectedIndex(-1);
>>>>>>> 10a9d53 (bagian ananda)
        }
    }

    // =========================================
    // PESAN INFORMASI DAN ERROR
    // =========================================

    private void pesanError(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                pesan,
                "Kesalahan",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }

    private void pesanPeringatan(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                pesan,
                "Peringatan",
                javax.swing.JOptionPane.WARNING_MESSAGE
        );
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
        lapanganLabel = new javax.swing.JLabel();
        pelangganLabel = new javax.swing.JLabel();
        lapanganCombo = new javax.swing.JComboBox<>();
        pelangganCombo = new javax.swing.JComboBox<>();
        tanggalLabel = new javax.swing.JLabel();
        jamMulaiLabel = new javax.swing.JLabel();
        tanggalField = new javax.swing.JTextField();
        jamMulaiField = new javax.swing.JTextField();
        jamSelesaiLabel = new javax.swing.JLabel();
        blankLabel = new javax.swing.JLabel();
        jamSelesaiField = new javax.swing.JTextField();
        buttonPanel = new javax.swing.JPanel();
        cekButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();
        tabelPanel = new javax.swing.JPanel();
        daftarLabel = new javax.swing.JLabel();
        reservasiScroll = new javax.swing.JScrollPane();
        reservasiTabel = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        konfirmasiButton = new javax.swing.JButton();
        batalkanButton = new javax.swing.JButton();
        selesaikanButton = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        atasPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        atasPanel.setLayout(new java.awt.BorderLayout());

        judulLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
<<<<<<< HEAD
        judulLabel.setText("Data Reservasi");
=======
        judulLabel.setText("Transaksi Reservasi Lapangan");
>>>>>>> 10a9d53 (bagian ananda)
        atasPanel.add(judulLabel, java.awt.BorderLayout.PAGE_START);

        formPanel.setLayout(new java.awt.GridLayout(0, 2, 0, 8));

        lapanganLabel.setText("Lapangan");
        formPanel.add(lapanganLabel);

        pelangganLabel.setText("Pelanggan");
        formPanel.add(pelangganLabel);

        lapanganCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        formPanel.add(lapanganCombo);

        pelangganCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        formPanel.add(pelangganCombo);

<<<<<<< HEAD
        tanggalLabel.setText("Tanggal");
        formPanel.add(tanggalLabel);

        jamMulaiLabel.setText("Jam Mulai");
=======
        tanggalLabel.setText("Tanggal (dd/MM/yyyy)");
        formPanel.add(tanggalLabel);

        jamMulaiLabel.setText("Jam Mulai (HH:mm)");
>>>>>>> 10a9d53 (bagian ananda)
        formPanel.add(jamMulaiLabel);

        tanggalField.setText("dd/MM/yyyy");
        formPanel.add(tanggalField);

        jamMulaiField.setText("HH:mm");
        formPanel.add(jamMulaiField);

<<<<<<< HEAD
        jamSelesaiLabel.setText("Jam Selesai");
=======
        jamSelesaiLabel.setText("Jam Selesai (HH:mm)");
>>>>>>> 10a9d53 (bagian ananda)
        formPanel.add(jamSelesaiLabel);
        formPanel.add(blankLabel);

        jamSelesaiField.setText("HH:mm");
        formPanel.add(jamSelesaiField);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        buttonPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 1, 1, 1));
        buttonPanel.setLayout(new java.awt.GridLayout());

        cekButton.setBackground(new java.awt.Color(0, 102, 204));
        cekButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cekButton.setForeground(new java.awt.Color(255, 255, 255));
        cekButton.setText("Cek Ketersediaan");
        buttonPanel.add(cekButton);

<<<<<<< HEAD
        simpanButton.setBackground(new java.awt.Color(0, 204, 51));
=======
        simpanButton.setBackground(new java.awt.Color(21, 128, 61));
>>>>>>> 10a9d53 (bagian ananda)
        simpanButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        simpanButton.setForeground(new java.awt.Color(255, 255, 255));
        simpanButton.setText("Simpan Reservasi");
        buttonPanel.add(simpanButton);

        atasPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        add(atasPanel, java.awt.BorderLayout.PAGE_START);

        tabelPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        tabelPanel.setLayout(new java.awt.BorderLayout(0, 8));

        daftarLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        daftarLabel.setText("Daftar Reservasi");
        tabelPanel.add(daftarLabel, java.awt.BorderLayout.PAGE_START);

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

        tabelPanel.add(reservasiScroll, java.awt.BorderLayout.CENTER);

        add(tabelPanel, java.awt.BorderLayout.CENTER);

        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        bawahPanel.setLayout(new java.awt.GridLayout());

        konfirmasiButton.setBackground(new java.awt.Color(0, 102, 204));
        konfirmasiButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        konfirmasiButton.setForeground(new java.awt.Color(255, 255, 255));
        konfirmasiButton.setText("Konfirmasi");
        bawahPanel.add(konfirmasiButton);

<<<<<<< HEAD
        batalkanButton.setBackground(new java.awt.Color(255, 0, 0));
=======
        batalkanButton.setBackground(new java.awt.Color(185, 28, 28));
>>>>>>> 10a9d53 (bagian ananda)
        batalkanButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        batalkanButton.setForeground(new java.awt.Color(255, 255, 255));
        batalkanButton.setText("Batalkan");
        bawahPanel.add(batalkanButton);

<<<<<<< HEAD
        selesaikanButton.setBackground(new java.awt.Color(0, 204, 0));
=======
        selesaikanButton.setBackground(new java.awt.Color(21, 128, 61));
>>>>>>> 10a9d53 (bagian ananda)
        selesaikanButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        selesaikanButton.setForeground(new java.awt.Color(255, 255, 255));
        selesaikanButton.setText("Selesaikan");
        bawahPanel.add(selesaikanButton);

        add(bawahPanel, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel atasPanel;
    private javax.swing.JButton batalkanButton;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel blankLabel;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton cekButton;
    private javax.swing.JLabel daftarLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField jamMulaiField;
    private javax.swing.JLabel jamMulaiLabel;
    private javax.swing.JTextField jamSelesaiField;
    private javax.swing.JLabel jamSelesaiLabel;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JButton konfirmasiButton;
    private javax.swing.JComboBox<String> lapanganCombo;
    private javax.swing.JLabel lapanganLabel;
    private javax.swing.JComboBox<String> pelangganCombo;
    private javax.swing.JLabel pelangganLabel;
    private javax.swing.JScrollPane reservasiScroll;
    private javax.swing.JTable reservasiTabel;
    private javax.swing.JButton selesaikanButton;
    private javax.swing.JButton simpanButton;
    private javax.swing.JPanel tabelPanel;
    private javax.swing.JTextField tanggalField;
    private javax.swing.JLabel tanggalLabel;
    // End of variables declaration//GEN-END:variables
}
