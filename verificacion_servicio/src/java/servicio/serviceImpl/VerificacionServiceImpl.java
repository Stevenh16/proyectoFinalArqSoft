/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio.serviceImpl;
import dto.VerificacionDto;
import mapper.VerificacionMapper;
import modelo.Verificacion;
import repositorio.VerificacionRepository;
import servicio.service.VerificacionService;

import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Usuario
 */

public class VerificacionServiceImpl implements VerificacionService {
    private final VerificacionRepository repo;
    public VerificacionServiceImpl(String tipoDb) throws SQLException {
        this.repo = new VerificacionRepository(tipoDb);
    }
    @Override
    public void guardar(VerificacionDto dto) {
        Verificacion entity = VerificacionMapper.dtoToVerificacion(dto);
        repo.guardar(entity);
    }
    @Override
    public VerificacionDto buscarPorId(int id) {
        Verificacion entity = repo.buscarPorId(id);
        if(entity==null) return null;
        return mapper.VerificacionMapper.verificacionToDto(entity);
    }
    @Override
    public List<VerificacionDto> listarTodos() {
        return VerificacionMapper.entityListToDtoList(repo.listarTodos());
    }
    @Override
    public boolean actualizar(VerificacionDto dto) {
        Verificacion entity = VerificacionMapper.dtoToVerificacion(dto);
        entity.setFechaActualizacion(dto.fechaVerificacion());
        return repo.actualizar(entity);
    }
    @Override
    public boolean eliminar(int id) {
        return repo.eliminar(id);
    }

    @Override
    public VerificacionDto buscarPorCampaña(int campañaId) {
        return mapper.VerificacionMapper.verificacionToDto(repo.buscarPorCampaña(campañaId));
    }
}


