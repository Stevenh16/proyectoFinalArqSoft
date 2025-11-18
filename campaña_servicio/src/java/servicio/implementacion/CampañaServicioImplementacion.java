/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio.implementacion;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import mapper.CampañaMapper;
import mapper.CampañaMapperImplementacion;
import modelo.Campaña;
import modelo.CampañaDto;
import modelo.FabricCampañaDao;
import modelo.SortedList;
import repositorio.CampañaRepositorio;
import servicio.CampañaServicio;

/**
 *
 * @author Steven
 */
public class CampañaServicioImplementacion implements CampañaServicio{
    private final CampañaRepositorio repo;
    private final CampañaMapper mapper;
    
    public CampañaServicioImplementacion(){
        FabricCampañaDao fabric = new FabricCampañaDao();
        repo = new CampañaRepositorio(fabric.buildCampañaDao("POSTGRES"));
        mapper = new CampañaMapperImplementacion();
    }

    @Override
    public boolean save(CampañaDto campaña) {
        Campaña cam = mapper.toModel(campaña);
        return repo.save(cam) > 0;
    }

    @Override
    public CampañaDto getById(int id) {
        Campaña cam = repo.getById(id);
        if(cam!=null){
            return mapper.toDto(cam);
        }
        return null;
    }

    @Override
    public boolean update(int id, CampañaDto campaña) {
        Campaña cam = mapper.toModel(campaña);
        return repo.update(cam, id) > 0 ;
    }

    @Override
    public List<CampañaDto> getAll() {
        return mapper.toListDto(repo.getAll());
    }

    @Override
    public List<CampañaDto> getAllByIdDonatario(int idDonatario) {
        List<CampañaDto> listId = new SortedList<>(Comparator.comparing(CampañaDto::fechaInicio),2);
        List<CampañaDto> all = getAll();
        for(CampañaDto dto: all){
            if(idDonatario==dto.idDonatario()){
                listId.add(dto);
            }
        }
        return listId;
    }

    @Override
    public boolean finish(int id) {
        CampañaDto dto = getById(id);
        if(dto!=null){
            Campaña cam = mapper.toModel(dto);
            Date date = new Date();
            cam.setFechaFin(date);
            return repo.update(cam, id) > 0;
        }
        return false;
    }

}
