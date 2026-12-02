/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.proyek.pbo2.a5.dao;

import id.ac.uniska.pbo2.proyek.pbo2.a5.model.Pelanggan;
import java.util.List;

/**
 *
 * @author user
 */
public interface PelangganDao {
    List<Pelanggan> findAll();
    Pelanggan findById(int id);
    void insert(Pelanggan pelanggan);
    void update(Pelanggan pelanggan);
    void delete(int id);
}
