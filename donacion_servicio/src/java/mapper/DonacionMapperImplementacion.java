/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mapper;

import java.util.Comparator;
import java.util.List;
import modelo.Donacion;
import modelo.DonacionDto;
import modelo.SortedList;

/**
 *
 * @author Steven
 */
public class DonacionMapperImplementacion implements DonacionMapper{

    @Override
    public Donacion toModel(DonacionDto dto) {
        if(dto!=null){
            return new Donacion(
                    dto.id(), 
                    dto.tipo(), 
                    dto.cantidad(), 
                    dto.fecha(), 
                    dto.idCampaña(), 
                    dto.idDonante()
            );
        }
        return null;
    }

    @Override
    public DonacionDto toDto(Donacion d) {
        if(d!=null){    
            return new DonacionDto(
                    d.getId(), 
                    d.getCampaña(), 
                    d.getDonante(), 
                    d.getTipo(), 
                    d.getCantidad(), 
                    d.getFecha()
            );
        }
        return null;
    }

    @Override
    public List<Donacion> toListModel(List<DonacionDto> listDto) {
        List<Donacion> listD = new SortedList<>(Comparator.comparing(Donacion::getFecha),2);
        for(DonacionDto d : listDto){
            listD.add(toModel(d));
        }
        return listD;
    }

    @Override
    public List<DonacionDto> toListDto(List<Donacion> listD) {
        List<DonacionDto> listDto = new SortedList<>(Comparator.comparing(DonacionDto::fecha),2);
        for(Donacion d: listD){
            listDto.add(toDto(d));
        }
        return listDto;
    }
    
}
