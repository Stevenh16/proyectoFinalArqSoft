/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio.implementacion;

import java.util.Comparator;
import java.util.List;
import mapper.DonacionMapper;
import mapper.DonacionMapperImplementacion;
import modelo.Donacion;
import modelo.DonacionDto;
import modelo.FabricDonacionDao;
import modelo.SortedList;
import repositorio.DonacionRepositorio;
import servicio.DonacionServicio;

/**
 *
 * @author Steven
 */
public class DonacionServicioImplementacion implements DonacionServicio{
    private final DonacionRepositorio repo;
    private final DonacionMapper mapper;
    
    public DonacionServicioImplementacion(){
        FabricDonacionDao fabric = new FabricDonacionDao();
        this.repo = new DonacionRepositorio(fabric.buildCampañaDao("POSTGRES"));
        this.mapper = new DonacionMapperImplementacion();
    }
    
    @Override
    public boolean save(DonacionDto donacion) {
        Donacion d = mapper.toModel(donacion);
        if(d != null) return repo.save(d) > 0;
        return false;
    }

    @Override
    public DonacionDto getById(int id) {
        if(id <= 0) return null;
        Donacion d = repo.getById(id);
        return mapper.toDto(d);
    }

    @Override
    public List<DonacionDto> getAll() {
        return mapper.toListDto(repo.getAll());
    }

    @Override
    public List<DonacionDto> getAllByIdCampaña(int id) {
        List<DonacionDto> listDto = new SortedList<>(Comparator.comparing(DonacionDto::fecha),2);
        List<DonacionDto> listAll = getAll();
        for(DonacionDto d : listAll){
            if(d.idCampaña() == id){
                listDto.add(d);
            }
        }
        return listDto;
    }

    @Override
    public List<String> getAllTypes() {
        return repo.getAllTypes();
    }
    
}
