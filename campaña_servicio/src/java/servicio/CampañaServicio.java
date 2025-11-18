/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.List;
import modelo.CampañaDto;

/**
 *
 * @author Steven
 */
public interface CampañaServicio {
    boolean save(CampañaDto campaña);
    CampañaDto getById(int id);
    boolean update(int id, CampañaDto campaña);
    List<CampañaDto> getAll();
    List<CampañaDto> getAllByIdDonatario(int idDonatario);
    boolean finish(int id);
}
