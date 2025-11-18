/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.List;
import modelo.Donacion;
import modelo.DonacionDto;

/**
 *
 * @author Steven
 */
public interface DonacionServicio {
    boolean save(DonacionDto donacion);
    DonacionDto getById(int id);
    List<DonacionDto> getAll();
    List<DonacionDto> getAllByIdCampaña(int id);
    List<String> getAllTypes();
}
