/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import java.util.List;
import modelo.Campaña;
import modelo.CampañaDto;

/**
 *
 * @author Steven
 */
public interface CampañaMapper {
    Campaña toModel(CampañaDto dto);
    CampañaDto toDto(Campaña cam);
    List<Campaña> toListModel(List<CampañaDto> listDto);
    List<CampañaDto> toListDto(List<Campaña> listCam);
}
