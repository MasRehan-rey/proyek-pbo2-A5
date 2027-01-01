package id.ac.uniska.pbo2.proyek.pbo2.a5.view;

import id.ac.uniska.pbo2.proyek.pbo2.a5.controller.LapanganController;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import java.awt.Color;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class FormMasterLapangan extends javax.swing.JPanel {

    private final LapanganController controller;
    private DefaultTableModel tableModel;

    public FormMasterLapangan(LapanganController controller) {
        this.controller = controller;
        initComponents();
        aturKomponen();
        pasangEvent();
        tampilkanData();
    }

    private void aturKomponen() {
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(
            new String[]{"Tersedia", "Tidak Tersedia"}
        ));
        tableModel = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Nama Lapangan", "Jenis", "Tarif Per Jam", "Status"}
        ) {
            @Override public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        lapanganTable.setModel(tableModel);
        lapanganTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lapanganTable.setRowHeight(24);
        idField.setToolTipText("Masukkan ID unik lapangan");
        tarifField.setToolTipText("Masukkan tarif angka, contoh: 50000");
        daftarLabel.setText("Daftar Lapangan");
        JudulLabel.setText("MASTER DATA LAPANGAN OLAHRAGA");
        bersihkanForm();
    }

    private void pasangEvent() {
        tambahButton.addActionListener(e -> tambahData());
        ubahButton.addActionListener(e -> ubahData());
        hapusButton.addActionListener(e -> hapusData());
        bersihkanButton.addActionListener(e -> bersihkanForm());
        lapanganTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && lapanganTable.getSelectedRow() >= 0) {
                isiFormDariTabel(lapanganTable.getSelectedRow());
            }
        });
    }

    private void tampilkanData() {
        tableModel.setRowCount(0);
        for (Lapangan l : controller.tampilkanData()) {
            tableModel.addRow(new Object[]{
                l.getId(), l.getNama(), l.getJenis(),
                formatRupiah(l.getTarifPerJam()), l.getStatus()
            });
        }
    }

    private void tambahData() {
        try {
            Lapangan lapangan = ambilDataForm();
            controller.tambahLapangan(lapangan);
            tampilkanData();
            bersihkanForm();
            pesanSukses("Data lapangan berhasil ditambahkan.");
        } catch (IllegalArgumentException ex) {
            pesanError(ex.getMessage());
        } catch (Exception ex) {
            pesanError("Gagal menambahkan data: " + ex.getMessage());
        }
    }

    private void ubahData() {
        try {
            if (lapanganTable.getSelectedRow() < 0) {
                throw new IllegalArgumentException("Pilih data pada tabel yang ingin diubah.");
            }
            controller.ubahLapangan(ambilDataForm());
            tampilkanData();
            bersihkanForm();
            pesanSukses("Data lapangan berhasil diubah.");
        } catch (IllegalArgumentException ex) {
            pesanError(ex.getMessage());
        } catch (Exception ex) {
            pesanError("Gagal mengubah data: " + ex.getMessage());
        }
    }

    private void hapusData() {
        try {
            int row = lapanganTable.getSelectedRow();
            if (row < 0) throw new IllegalArgumentException("Pilih data pada tabel yang ingin dihapus.");
            int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data lapangan ID " + id + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (konfirmasi != JOptionPane.YES_OPTION) return;
            controller.hapusLapangan(id);
            tampilkanData();
            bersihkanForm();
            pesanSukses("Data lapangan berhasil dihapus.");
        } catch (IllegalArgumentException ex) {
            pesanError(ex.getMessage());
        } catch (Exception ex) {
            pesanError("Gagal menghapus data: " + ex.getMessage());
        }
    }

    private Lapangan ambilDataForm() {
        String idText = idField.getText().trim();
        String nama = namaField.getText().trim();
        String jenis = jenisField.getText().trim();
        String tarifText = tarifField.getText().trim().replace(".", "").replace(",", ".");
        if (idText.isEmpty() || nama.isEmpty() || jenis.isEmpty() || tarifText.isEmpty()) {
            throw new IllegalArgumentException("Semua kolom wajib diisi.");
        }
        int id;
        double tarif;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("ID harus berupa bilangan bulat.");
        }
        try {
            tarif = Double.parseDouble(tarifText);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Tarif harus berupa angka yang valid.");
        }
        return new Lapangan(id, nama, jenis, tarif, statusCombo.getSelectedItem().toString());
    }

    private void isiFormDariTabel(int row) {
        idField.setText(tableModel.getValueAt(row, 0).toString());
        namaField.setText(tableModel.getValueAt(row, 1).toString());
        jenisField.setText(tableModel.getValueAt(row, 2).toString());
        String tarif = tableModel.getValueAt(row, 3).toString()
            .replace("Rp", "").replace(" ", "").replace(".", "").replace(",", ".");
        tarifField.setText(tarif);
        statusCombo.setSelectedItem(tableModel.getValueAt(row, 4).toString());
    }

    private void bersihkanForm() {
        idField.setText("");
        namaField.setText("");
        jenisField.setText("");
        tarifField.setText("");
        statusCombo.setSelectedIndex(0);
        lapanganTable.clearSelection();
        idField.requestFocusInWindow();
    }

    private String formatRupiah(double nilai) {
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
        nf.setMaximumFractionDigits(2);
        nf.setMinimumFractionDigits(0);
        return "Rp " + nf.format(nilai);
    }

    private void pesanSukses(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pesanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE);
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
        formPanel = new javax.swing.JPanel();
        JudulLabel = new javax.swing.JLabel();
        idLabel = new javax.swing.JLabel();
        idField = new javax.swing.JTextField();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        jenisLabel = new javax.swing.JLabel();
        jenisField = new javax.swing.JTextField();
        tarifLabel = new javax.swing.JLabel();
        tarifField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        buttonPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton();
        ubahButton = new javax.swing.JButton();
        hapusButton = new javax.swing.JButton();
        bersihkanButton = new javax.swing.JButton();
        tabelPanel = new javax.swing.JPanel();
        daftarLabel = new javax.swing.JLabel();
        lapanganScoll = new javax.swing.JScrollPane();
        lapanganTable = new javax.swing.JTable();

        setToolTipText("MASTER DATA LAPANGAN");
        setLayout(new java.awt.BorderLayout());

        atasPanel.setLayout(new java.awt.BorderLayout());

        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        formPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        JudulLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        JudulLabel.setText("Form Data Lapangan");
        formPanel.add(JudulLabel);

        idLabel.setText("ID Lapangan");
        formPanel.add(idLabel);
        formPanel.add(idField);

        namaLabel.setText("Nama Lapangan");
        formPanel.add(namaLabel);
        formPanel.add(namaField);

        jenisLabel.setText("Jenis Lapangan");
        formPanel.add(jenisLabel);
        formPanel.add(jenisField);

        tarifLabel.setText("Tarif Per Jam");
        formPanel.add(tarifLabel);
        formPanel.add(tarifField);

        statusLabel.setText("Status Lapangan");
        formPanel.add(statusLabel);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        formPanel.add(statusCombo);

        atasPanel.add(formPanel, java.awt.BorderLayout.PAGE_START);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        tambahButton.setBackground(new java.awt.Color(0, 153, 204));
        tambahButton.setForeground(new java.awt.Color(255, 255, 255));
        tambahButton.setText("Tambah");
        buttonPanel.add(tambahButton);

        ubahButton.setBackground(new java.awt.Color(255, 255, 51));
        ubahButton.setForeground(new java.awt.Color(0, 0, 0));
        ubahButton.setText("Ubah");
        buttonPanel.add(ubahButton);

        hapusButton.setBackground(new java.awt.Color(255, 0, 0));
        hapusButton.setForeground(new java.awt.Color(255, 255, 255));
        hapusButton.setText("Hapus");
        buttonPanel.add(hapusButton);

        bersihkanButton.setText("Bersihkan");
        buttonPanel.add(bersihkanButton);

        atasPanel.add(buttonPanel, java.awt.BorderLayout.CENTER);

        add(atasPanel, java.awt.BorderLayout.PAGE_START);

        tabelPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        tabelPanel.setLayout(new java.awt.BorderLayout());

        daftarLabel.setText("Daftar Lapangan");
        tabelPanel.add(daftarLabel, java.awt.BorderLayout.PAGE_START);

        lapanganTable.setModel(new javax.swing.table.DefaultTableModel(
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
        lapanganScoll.setViewportView(lapanganTable);

        tabelPanel.add(lapanganScoll, java.awt.BorderLayout.CENTER);

        add(tabelPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JudulLabel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JButton bersihkanButton;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel daftarLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JButton hapusButton;
    private javax.swing.JTextField idField;
    private javax.swing.JLabel idLabel;
    private javax.swing.JTextField jenisField;
    private javax.swing.JLabel jenisLabel;
    private javax.swing.JScrollPane lapanganScoll;
    private javax.swing.JTable lapanganTable;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JPanel tabelPanel;
    private javax.swing.JButton tambahButton;
    private javax.swing.JTextField tarifField;
    private javax.swing.JLabel tarifLabel;
    private javax.swing.JButton ubahButton;
    // End of variables declaration//GEN-END:variables
}
