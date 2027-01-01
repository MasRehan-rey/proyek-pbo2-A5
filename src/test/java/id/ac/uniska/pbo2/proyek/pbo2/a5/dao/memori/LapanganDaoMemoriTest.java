package id.ac.uniska.pbo2.proyek.pbo2.a5.dao.memori;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
class LapanganDaoMemoriTest {
 @Test void insertFindUpdateDelete(){
  var dao=new LapanganDaoMemori(); var l=new Lapangan(1,"Futsal A","Futsal",100000,"Tersedia");
  dao.insert(l); assertEquals("Futsal A",dao.findById(1).orElseThrow().getNama());
  dao.update(new Lapangan(1,"Futsal B","Futsal",120000,"Tersedia"));
  assertEquals("Futsal B",dao.findById(1).orElseThrow().getNama()); dao.delete(1); assertTrue(dao.findAll().isEmpty());
 }
 @Test void duplicateIdRejected(){var dao=new LapanganDaoMemori();dao.insert(new Lapangan(1,"A","Futsal",1,"Tersedia"));assertThrows(IllegalArgumentException.class,()->dao.insert(new Lapangan(1,"B","Futsal",2,"Tersedia")));}
}
