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
public interface CampañaDao {
    int save(Campaña c);
    int update(Campaña c, int id);
    int delete(int id);
    Campaña getById(int id);
    List<Campaña> getAll();
}
