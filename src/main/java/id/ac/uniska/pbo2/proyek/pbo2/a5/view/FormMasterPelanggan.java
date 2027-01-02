/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.view;

/**
 *
 * @author Iyat
 */
public class FormMasterPelanggan extends javax.swing.JPanel {
    
    private final javax.swing.table.DefaultTableModel model =
    new javax.swing.table.DefaultTableModel(
        new Object[]{"ID", "Nama", "No. Telepon", "Email"}, 0) {

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }
};

    /**
     * Creates new form FormMasterPelanggan
     */
   
public FormMasterPelanggan() {
    this(new id.ac.uniska.pbo2.proyek.pbo2.a5.dao.jdbc.PelangganDaoJdbc());
}

public FormMasterPelanggan(
        id.ac.uniska.pbo2.proyek.pbo2.a5.dao.PelangganDao dao) {

    initComponents();

    // Mengatur model tabel
    tblPelanggan.setModel(model);

    // Inisialisasi controller
    final id.ac.uniska.pbo2.proyek.pbo2.a5.controller.PelangganController controller =
            new id.ac.uniska.pbo2.proyek.pbo2.a5.controller.PelangganController(dao);

<<<<<<< HEAD
    // Menentukan ID pelanggan berikutnya
    final int[] nextId = {
        controller.semua().stream()
                .mapToInt(p -> p.getId())
                .max()
                .orElse(0) + 1
    };

=======
>>>>>>> 10a9d53 (bagian ananda)
    // Fungsi refresh tabel
    java.util.function.Consumer<Void> refresh =
            ignored -> tampilkanData(controller.semua());

    // =====================================
    // TOMBOL TAMBAH
    // =====================================
    btnTambah.addActionListener(e -> {
        try {
<<<<<<< HEAD
            controller.tambah(ambilInput(nextId[0]));

            nextId[0] = controller.semua().stream()
                    .mapToInt(p -> p.getId())
                    .max()
                    .orElse(0) + 1;

            refresh.accept(null);
            kosongkanForm();
=======
            // ID dibuat otomatis oleh database
            controller.tambah(ambilInput(0));

            refresh.accept(null);
            kosongkanForm();
            javax.swing.JOptionPane.showMessageDialog(this, "Pelanggan berhasil ditambahkan.");
>>>>>>> 10a9d53 (bagian ananda)

        } catch (RuntimeException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validasi",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }
    });

    // =====================================
    // TOMBOL UBAH
    // =====================================
    btnUbah.addActionListener(e -> {
        try {
            var pelanggan = ambilInputTerpilih();

            if (pelanggan == null) {
                throw new IllegalArgumentException(
                        "Pilih pelanggan pada tabel terlebih dahulu."
                );
            }

            controller.ubah(pelanggan);

            refresh.accept(null);
            kosongkanForm();
<<<<<<< HEAD
=======
            javax.swing.JOptionPane.showMessageDialog(this, "Data pelanggan berhasil diubah.");
>>>>>>> 10a9d53 (bagian ananda)

        } catch (RuntimeException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Validasi",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
        }
    });

    // =====================================
    // TOMBOL HAPUS
    // =====================================
    btnHapus.addActionListener(e -> {
        int row = tblPelanggan.getSelectedRow();

        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Pilih pelanggan pada tabel terlebih dahulu."
            );
            return;
        }

        int modelRow = tblPelanggan.convertRowIndexToModel(row);

        int id = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus pelanggan ini?",
                "Konfirmasi Hapus",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
            try {
                controller.hapus(id);
                refresh.accept(null);
                kosongkanForm();
<<<<<<< HEAD
=======
                javax.swing.JOptionPane.showMessageDialog(this, "Pelanggan berhasil dihapus.");
>>>>>>> 10a9d53 (bagian ananda)

            } catch (RuntimeException ex) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Database Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        }
    });

    // =====================================
    // TOMBOL CARI
    // =====================================
    btnCari.addActionListener(e -> {
        String keyword = txtCari.getText()
                .trim()
                .toLowerCase();

        model.setRowCount(0);

        for (var pelanggan : controller.semua()) {
            String nama = pelanggan.getNama() == null
                    ? ""
                    : pelanggan.getNama().toLowerCase();

            String telepon = pelanggan.getNoTelepon() == null
                    ? ""
                    : pelanggan.getNoTelepon().toLowerCase();

            String email = pelanggan.getEmail() == null
                    ? ""
                    : pelanggan.getEmail().toLowerCase();

            if (nama.contains(keyword)
                    || telepon.contains(keyword)
                    || email.contains(keyword)) {

                model.addRow(new Object[]{
                    pelanggan.getId(),
                    pelanggan.getNama(),
                    pelanggan.getNoTelepon(),
                    pelanggan.getEmail()
                });
            }
        }
    });

<<<<<<< HEAD
=======
    // Enter pada kotak pencarian sama dengan menekan tombol Cari
    txtCari.addActionListener(e -> btnCari.doClick());
    tblPelanggan.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    tblPelanggan.setRowHeight(24);

    // Muat ulang saat halaman dibuka
    addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentShown(java.awt.event.ComponentEvent e) {
            try {
                refresh.accept(null);
            } catch (RuntimeException ex) {
                javax.swing.JOptionPane.showMessageDialog(
                        FormMasterPelanggan.this, ex.getMessage(),
                        "Database Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    });

>>>>>>> 10a9d53 (bagian ananda)
    // =====================================
    // OTOMATIS MEMUAT DATA SAAT FORM DIBUKA
    // =====================================
    try {
        refresh.accept(null);

    } catch (RuntimeException ex) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Gagal memuat data pelanggan:\n"
                + ex.getMessage(),
                "Database Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}

    
    public javax.swing.JButton getBtnTambah() {
    return btnTambah;
}

public javax.swing.JButton getBtnUbah() {
    return btnUbah;
}

public javax.swing.JButton getBtnHapus() {
    return btnHapus;
}

public javax.swing.JButton getBtnCari() {
    return btnCari;
}

public javax.swing.JTextField getTxtCari() {
    return txtCari;
}

public void tampilkanData(
    java.util.List<id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan> data) {

    model.setRowCount(0);

    for (var p : data) {
        model.addRow(new Object[]{
            p.getId(),
            p.getNama(),
            p.getNoTelepon(),
            p.getEmail()
        });
    }
}

public id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan ambilInput(int id) {

    return new id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan(
        id,
        txtNama.getText().trim(),
        txtNoTelepon.getText().trim(),
        txtEmail.getText().trim()
    );
}

public id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan ambilInputTerpilih() {

    int row = tblPelanggan.getSelectedRow();

    if (row < 0) {
        return null;
    }

    int modelRow = tblPelanggan.convertRowIndexToModel(row);

    int id = Integer.parseInt(
        model.getValueAt(modelRow, 0).toString()
    );

    return new id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan(
        id,
        txtNama.getText().trim(),
        txtNoTelepon.getText().trim(),
        txtEmail.getText().trim()
    );
}

public void kosongkanForm() {

    txtNama.setText("");
    txtNoTelepon.setText("");
    txtEmail.setText("");

    tblPelanggan.clearSelection();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

<<<<<<< HEAD
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        pelangganLabel = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
=======
        atasPanel = new javax.swing.JPanel();
        judulPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
>>>>>>> 10a9d53 (bagian ananda)
        namaLabel = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        teleponLabel = new javax.swing.JLabel();
        txtNoTelepon = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
<<<<<<< HEAD
=======
        buttonPanel = new javax.swing.JPanel();
>>>>>>> 10a9d53 (bagian ananda)
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
<<<<<<< HEAD
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPelanggan = new javax.swing.JTable();

        jLabel1.setText("MASTER DATA PELANGGAN");

        jLabel2.setText("Kelola data pelanggan yang terdaftar");

        pelangganLabel.setText("Cari Pelanggan");

        btnCari.setText("Cari");

        namaLabel.setText("Nama Pelanggan");

        teleponLabel.setText("Nomor Telepon");

        emailLabel.setText("Email");

        btnTambah.setText("Tambah");

        btnUbah.setText("Ubah");

        btnHapus.setText("Hapus");

        btnBersih.setText("Bersihkan");
        btnBersih.addActionListener(this::btnBersihActionPerformed);

        tblPelanggan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
=======
        tabelPanel = new javax.swing.JPanel();
        cariPanel = new javax.swing.JPanel();
        pelangganLabel = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPelanggan = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout(0, 0));
        atasPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        atasPanel.setLayout(new java.awt.BorderLayout(0, 0));
        judulPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 4));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Master Data Pelanggan");
        judulPanel.add(jLabel1);
        jLabel2.setText("Kelola data pelanggan yang terdaftar");
        judulPanel.add(jLabel2);
        atasPanel.add(judulPanel, java.awt.BorderLayout.PAGE_START);
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        formPanel.setLayout(new java.awt.GridLayout(0, 2, 8, 8));
        namaLabel.setText("Nama Pelanggan");
        formPanel.add(namaLabel);
        formPanel.add(txtNama);
        teleponLabel.setText("Nomor Telepon");
        formPanel.add(teleponLabel);
        formPanel.add(txtNoTelepon);
        emailLabel.setText("Email (boleh kosong)");
        formPanel.add(emailLabel);
        formPanel.add(txtEmail);
        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);
        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        btnTambah.setText("Tambah");
        buttonPanel.add(btnTambah);
        btnUbah.setText("Ubah");
        buttonPanel.add(btnUbah);
        btnHapus.setText("Hapus");
        buttonPanel.add(btnHapus);
        btnBersih.setText("Bersihkan");
        btnBersih.addActionListener(this::btnBersihActionPerformed);
        buttonPanel.add(btnBersih);
        atasPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);
        add(atasPanel, java.awt.BorderLayout.PAGE_START);
        tabelPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        tabelPanel.setLayout(new java.awt.BorderLayout(0, 8));
        cariPanel.setLayout(new java.awt.BorderLayout(8, 0));
        pelangganLabel.setText("Cari Pelanggan");
        cariPanel.add(pelangganLabel, java.awt.BorderLayout.LINE_START);
        cariPanel.add(txtCari, java.awt.BorderLayout.CENTER);
        btnCari.setText("Cari");
        cariPanel.add(btnCari, java.awt.BorderLayout.LINE_END);
        tabelPanel.add(cariPanel, java.awt.BorderLayout.PAGE_START);
        tblPelanggan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Nama", "No. Telepon", "Email"}
>>>>>>> 10a9d53 (bagian ananda)
        ));
        tblPelanggan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPelangganMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPelanggan);
<<<<<<< HEAD

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTambah)
                .addGap(18, 18, 18)
                .addComponent(btnUbah)
                .addGap(18, 18, 18)
                .addComponent(btnHapus)
                .addGap(18, 18, 18)
                .addComponent(btnBersih)
                .addGap(25, 25, 25))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pelangganLabel)
                        .addGap(18, 18, 18)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(namaLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(teleponLabel)
                                    .addComponent(emailLabel))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNoTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(77, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pelangganLabel)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(namaLabel)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(teleponLabel)
                    .addComponent(txtNoTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailLabel)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
=======
        tabelPanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        add(tabelPanel, java.awt.BorderLayout.CENTER);
>>>>>>> 10a9d53 (bagian ananda)
    }// </editor-fold>//GEN-END:initComponents

    private void tblPelangganMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPelangganMouseClicked
        int row = tblPelanggan.getSelectedRow();

    if (row < 0) {
        return;
    }

    int r = tblPelanggan.convertRowIndexToModel(row);

    txtNama.setText(
        String.valueOf(model.getValueAt(r, 1))
    );

    Object tel = model.getValueAt(r, 2);
    Object email = model.getValueAt(r, 3);

    txtNoTelepon.setText(
        tel == null ? "" : tel.toString()
    );

    txtEmail.setText(
        email == null ? "" : email.toString()
    );
    }//GEN-LAST:event_tblPelangganMouseClicked

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        kosongkanForm();
    }//GEN-LAST:event_btnBersihActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
<<<<<<< HEAD
=======
    private javax.swing.JPanel atasPanel;
>>>>>>> 10a9d53 (bagian ananda)
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
<<<<<<< HEAD
    private javax.swing.JLabel emailLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JLabel pelangganLabel;
=======
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JPanel cariPanel;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel judulPanel;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JLabel pelangganLabel;
    private javax.swing.JPanel tabelPanel;
>>>>>>> 10a9d53 (bagian ananda)
    private javax.swing.JTable tblPelanggan;
    private javax.swing.JLabel teleponLabel;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNoTelepon;
    // End of variables declaration//GEN-END:variables
}
