package mapper;

import modelo.Reporte;
import dto.ReporteDto;
import java.util.ArrayList;
import java.util.List;

public class ReporteMapper {

    // Mapper para convertir de Reporte a ReporteDto
    public static ReporteDto reporteToDto(Reporte reporte) {

        return new ReporteDto(
            reporte.getId(),
            reporte.getTitulo(),
            reporte.getDescripcion(),
            reporte.getFechaCreacion(),
            reporte.getCampaña(),
            reporte.getUsuarioM(),
            reporte.getTipoReporte(),
            reporte.getEstado(),
            reporte.getComentario()
        );
    }

    // Mapper para convertir de ReporteDto a Reporte (Entidad)
    public static Reporte dtoToReporte(ReporteDto reporteDto) {
        return new Reporte(
            reporteDto.id(),
            reporteDto.titulo(),
            reporteDto.descripcion(),
            reporteDto.fechaCreacion(),
            reporteDto.campaña(),
            reporteDto.usuarioM(),
            reporteDto.tipoReporte(),
            reporteDto.estado(),
            reporteDto.comentario()
        );
    }

    // Mapper para convertir de una lista de Reporte a una lista de ReporteDto
    public static List<ReporteDto> entityListToDtoList(List<Reporte> entityList) {
        List<ReporteDto> dtos = new ArrayList<>();
        for(Reporte r : entityList){
            dtos.add(reporteToDto(r));
        }
        return dtos;
    }

    // Mapper para convertir de una lista de ReporteDto a una lista de Reporte
    public static List<Reporte> dtoListToEntityList(List<ReporteDto> dtoList) {
        List<Reporte> dtos = new ArrayList<>();
        for(ReporteDto r : dtoList){
            dtos.add(dtoToReporte(r));
        }
        return dtos;
    }
}
