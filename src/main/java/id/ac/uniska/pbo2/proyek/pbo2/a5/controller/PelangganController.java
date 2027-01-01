package id.ac.uniska.pbo2.proyek.pbo2.a5.controller;
import java.util.List;
import id.ac.uniska.pbo2.proyek.pbo2.a5.dao.PelangganDao;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
public class PelangganController {
 private final PelangganDao dao;
 public PelangganController(PelangganDao dao){this.dao=dao;}
 public List<Pelanggan> semua(){return dao.findAll();}
 public void tambah(Pelanggan p){cek(p);dao.insert(p);}
 public void ubah(Pelanggan p){cek(p);dao.update(p);}
 public void hapus(int id){dao.delete(id);}
 private void cek(Pelanggan p){
  if(p.getNama().isBlank())throw new IllegalArgumentException("Nama pelanggan wajib diisi.");
  if(p.getNoTelepon().isBlank())throw new IllegalArgumentException("Nomor telepon wajib diisi.");
  if(!p.getNoTelepon().matches("[0-9+ -]{8,20}"))throw new IllegalArgumentException("Nomor telepon tidak valid.");
  if(!p.getEmail().isBlank()&&!p.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))throw new IllegalArgumentException("Email tidak valid.");
 }
}
