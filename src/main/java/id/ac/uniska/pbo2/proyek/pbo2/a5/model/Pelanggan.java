package id.ac.uniska.pbo2.proyek.pbo2.a5.model;
public class Pelanggan { private int id; private String nama,noTelepon,email;
 public Pelanggan(int id,String nama,String noTelepon,String email){this.id=id;this.nama=nama;this.noTelepon=noTelepon;this.email=email;}
 public int getId(){return id;} public String getNama(){return nama;} public String getNoTelepon(){return noTelepon;} public String getEmail(){return email;}
}
