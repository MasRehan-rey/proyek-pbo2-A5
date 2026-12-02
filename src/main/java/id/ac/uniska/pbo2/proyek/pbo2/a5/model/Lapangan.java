/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.model;

/**
 *
 * @author user
 */
public class Lapangan {

    private int id;
    private String nama;
    private String jenis;
    private double tarifPerJam;
    private String status;

    public Lapangan(int id, String nama, String jenis, double tarifPerJam, String status) {
        this.id = id;
        this.nama = nama;
        this.jenis = jenis;
        this.tarifPerJam = tarifPerJam;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public double getTarifPerJam() {
        return tarifPerJam;
    }

    public void setTarifPerJam(double tarifPerJam) {
        this.tarifPerJam = tarifPerJam;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
