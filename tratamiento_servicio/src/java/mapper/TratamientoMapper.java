package mapper;

import modelo.Tratamiento;
import dto.TratamientoDto;
import java.util.List;
import java.util.stream.Collectors;

public class TratamientoMapper {

    // Mapper para convertir de Tratamiento a TratamientoDto
    public static TratamientoDto tratamientoToDto(Tratamiento tratamiento) {
        return new TratamientoDto(
            tratamiento.getIdTratamiento(),
            tratamiento.getDescripcion(),
            tratamiento.getFechaInicio(),
            tratamiento.getFechaFin(),
            tratamiento.getEstado(),
            tratamiento.getEntidadDeSalud(),
            tratamiento.getUsuario(),
            tratamiento.getComentarios()
        );
    }

    // Mapper para convertir de TratamientoDto a Tratamiento (Entity)
    public static Tratamiento dtoToTratamiento(TratamientoDto dto) {

        return new Tratamiento(
            dto.idTratamiento(),
            dto.descripcion(),
            dto.fechaInicio(),
            dto.fechaFin(),
            dto.estado(),
            dto.entidadDeSalud(),
            dto.usuario(),
            dto.comentarios()
        );
    }

    // Mapper para convertir de una lista de TratamientoDto a una lista de Tratamiento
    public static List<Tratamiento> dtoListToEntityList(List<TratamientoDto> dtoList) {
        return dtoList.stream()
            .map(TratamientoMapper::dtoToTratamiento)
            .collect(Collectors.toList());
    }

    // Mapper para convertir de una lista de Tratamiento a una lista de TratamientoDto
    public static List<TratamientoDto> entityListToDtoList(List<Tratamiento> entityList) {
        return entityList.stream()
            .map(TratamientoMapper::tratamientoToDto)
            .collect(Collectors.toList());
    }
}
