package servicio.serviceImpl;

import dto.TratamientoDto;
import mapper.TratamientoMapper;
import repositorio.TratamientoRepository;
import servicio.service.TratamientoService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import modelo.Tratamiento;

public class TratamientoServiceImpl implements TratamientoService {

    private final TratamientoRepository tratamientoRepository;

    // Constructor que recibe el tipo de base de datos
    public TratamientoServiceImpl(String tipoDb) throws SQLException {
        this.tratamientoRepository = new TratamientoRepository(tipoDb);
    }

    @Override
    public TratamientoDto buscarTratamientoPorId(int id) {
        return TratamientoMapper.tratamientoToDto(tratamientoRepository.buscarTratamientoPorId(id));
    }

    @Override
    public boolean verificarSiElTratamientoExiste(int id) {
        return tratamientoRepository.verificarSiElTratamientoExiste(id);
    }

    @Override
    public List<TratamientoDto> buscarTratamientoPorNombre(String tipo) {
        return TratamientoMapper.entityListToDtoList(tratamientoRepository.buscarTratamientosPorNombre(tipo));
    }

    @Override
    public List<TratamientoDto> listarTodosLosTratamientos() {
        return TratamientoMapper.entityListToDtoList(tratamientoRepository.listarTodosLosTratamientos());
    }
    @Override
    public List<TratamientoDto> buscarTratamientosPorFecha(LocalDate fecha) {
        return TratamientoMapper.entityListToDtoList(tratamientoRepository.buscarTratamientosPorFecha(fecha));
    }

    @Override
    public List<TratamientoDto> buscarTratamientosPorEstado(String estado) {
        return TratamientoMapper.entityListToDtoList(tratamientoRepository.buscarTratamientosPorEstado(estado));
    }

    @Override
    public void guardar(TratamientoDto dto) {
        tratamientoRepository.guardarTratamiento(TratamientoMapper.dtoToTratamiento(dto));
    }

    @Override
    public void actualizarTratamiento(int id, TratamientoDto tratamiento) {
        tratamientoRepository.actualizarTratamiento(id, TratamientoMapper.dtoToTratamiento(tratamiento));
    }

    @Override
    public void eliminarTratamiento(int id) {
        tratamientoRepository.eliminarTratamiento(id);
    }
}
