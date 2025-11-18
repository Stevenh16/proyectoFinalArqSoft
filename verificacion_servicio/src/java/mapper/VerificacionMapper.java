package mapper;

import java.util.List;
import java.util.stream.Collectors;
import modelo.Verificacion;
import dto.VerificacionDto;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class VerificacionMapper {
        public static VerificacionDto verificacionToDto(Verificacion verificacion) {
        return new VerificacionDto(
            verificacion.getId(),
            verificacion.getCampaña(),
            verificacion.getUsuario(),
            verificacion.getFechaVerificacion(),
            verificacion.getFechaActualizacion(),
            verificacion.getEstado(),
            verificacion.getComentario()
            
        );
    }

    // Mapper para convertir de VerificacionDto a Verificacion (Entidad)
    public static Verificacion dtoToVerificacion(VerificacionDto dto) {
        return new Verificacion(
            dto.id(),
            dto.campaña(),
            dto.usuario(),
            dto.fechaVerificacion(),
            dto.fechaActualizacion(),
            dto.estado(),
            dto.comentario()
        );
    }

    // Mapper para convertir de una lista de Reporte a una lista de ReporteDto
    public static List<VerificacionDto> entityListToDtoList(List<Verificacion> entityList) {
        return entityList.stream()
            .map(VerificacionMapper::verificacionToDto)
            .collect(Collectors.toList());
    }

    // Mapper para convertir de una lista de ReporteDto a una lista de Reporte
    public static List<Verificacion> dtoListToEntityList(List<VerificacionDto> dtoList) {
        return dtoList.stream()
            .map(VerificacionMapper::dtoToVerificacion)
            .collect(Collectors.toList());
    }
}
