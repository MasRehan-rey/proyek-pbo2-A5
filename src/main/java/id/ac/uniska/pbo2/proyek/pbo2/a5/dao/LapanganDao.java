/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao;

import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Lapangan;
import java.util.List;

/**
 *
 * @author user
 */
public interface LapanganDao {

    List<Lapangan> findAll();

    List<Lapangan> search(String keyword);

    Lapangan findById(int id);

    boolean existsByNama(String nama, int excludeId);

    void insert(Lapangan lapangan);

    void update(Lapangan lapangan);

    void delete(int id);
}
