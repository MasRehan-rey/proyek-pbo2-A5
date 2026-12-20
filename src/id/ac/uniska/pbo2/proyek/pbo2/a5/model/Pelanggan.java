/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.model;

/**
 *
 * @author Iyat
 */
public class Pelanggan {

    private int id;
    private String nama;
    private String noTelepon;
    private String email;

    public Pelanggan(int id, String nama, String noTelepon, String email) {
        this.id = id;
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getEmail() {
        return email;
    }
}
