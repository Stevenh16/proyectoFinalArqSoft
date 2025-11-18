/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 *
 * @author Steven
 */
public interface DonacionDao {
    int save(Donacion c);
    int update(Donacion c, int id);
    int delete(int id);
    Donacion getById(int id);
    List<Donacion> getAll();
    List<String> getAllTypes();
}
