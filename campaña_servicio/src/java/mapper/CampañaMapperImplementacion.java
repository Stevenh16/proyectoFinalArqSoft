/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import java.util.Comparator;
import java.util.List;
import modelo.Campaña;
import modelo.CampañaDto;
import modelo.SortedList;

/**
 *
 * @author Steven
 */
public class CampañaMapperImplementacion implements CampañaMapper{

    @Override
    public Campaña toModel(CampañaDto dto) {
        return new Campaña(
                dto.id(),
                dto.idDonatario(),
                dto.titulo(),
                dto.descripcion(),
                dto.estado(),
                dto.fechaInicio(),
                dto.fechaFin()
        );
    }

    @Override
    public CampañaDto toDto(Campaña cam) {
        return new CampañaDto(
                cam.getId(), 
                cam.getIdDonatario(), 
                cam.getTitulo(), 
                cam.getDescripcion(), 
                cam.getEstado(), 
                cam.getFechaInicio(), 
                cam.getFechaFin()
        );
    }

    @Override
    public List<Campaña> toListModel(List<CampañaDto> listDto) {
        List<Campaña> listCam = new SortedList<>(Comparator.comparing(Campaña::getFechaInicio),2);
        for(CampañaDto dto: listDto){
            listCam.add(toModel(dto));
        }
        return listCam;
    }

    @Override
    public List<CampañaDto> toListDto(List<Campaña> listCam) {
        List<CampañaDto> listDto = new SortedList<>(Comparator.comparing(CampañaDto::fechaInicio),2);
        for(Campaña cam: listCam){
            listDto.add(toDto(cam));
        }
        return listDto;
    }
    
}
