/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import java.util.List;
import modelo.Donacion;
import modelo.DonacionDto;

/**
 *
 * @author Steven
 */
public interface DonacionMapper {
    Donacion toModel(DonacionDto dto);
    DonacionDto toDto(Donacion d);
    List<Donacion> toListModel(List<DonacionDto> listDto);
    List<DonacionDto> toListDto(List<Donacion> listD);
}
