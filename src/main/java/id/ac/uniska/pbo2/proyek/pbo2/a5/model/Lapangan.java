package id.ac.uniska.pbo2.proyek.pbo2.a5.model;
public class Lapangan {
 private int id; private String nama, jenis, status; private double tarifPerJam;
 public Lapangan(int id,String nama,String jenis,double tarifPerJam,String status) { this.id=id;this.nama=nama;this.jenis=jenis;this.tarifPerJam=tarifPerJam;this.status=status; }
 public int getId(){return id;} public String getNama(){return nama;} public String getJenis(){return jenis;} public double getTarifPerJam(){return tarifPerJam;} public String getStatus(){return status;}
 public void setNama(String v){nama=v;} public void setJenis(String v){jenis=v;} public void setTarifPerJam(double v){tarifPerJam=v;} public void setStatus(String v){status=v;}
}
