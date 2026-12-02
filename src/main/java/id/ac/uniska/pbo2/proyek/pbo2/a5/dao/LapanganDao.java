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

    Lapangan findById(int id);

    void insert(Lapangan lapangan);

    void update(Lapangan lapangan);

    void delete(int id);
}
