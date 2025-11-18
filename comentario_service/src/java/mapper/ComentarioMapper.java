package mapper;

import modelo.Comentario;

import dto.ComentarioDto;
import java.util.ArrayList;
import java.util.List;

public class ComentarioMapper {
    public ComentarioDto comentarioToDto(Comentario comentario) {
        return new ComentarioDto(
            comentario.getId(),
            comentario.getContenido(),
            comentario.getFechaCreacion(),
            comentario.getFechaActualizacion(),
            comentario.getEstado(),
            comentario.getCampaña()
            
        );
    }

    // Mapper para convertir de ComentarioDto a Comentario (Entidad)
    public Comentario dtoToComentario(ComentarioDto comentarioDto) {
        return new Comentario(
            comentarioDto.id(),
            comentarioDto.contenido(),
            comentarioDto.fechaCreacion(),
            comentarioDto.fechaActualizacion(),
            comentarioDto.estado(),
            comentarioDto.campaña()
        );
    }

    // Mapper para convertir de una lista de Reporte a una lista de ReporteDto
    public List<ComentarioDto> entityListToDtoList(List<Comentario> entityList) {
        List<ComentarioDto> dtos = new ArrayList<>();
        for(Comentario comentario: entityList){
            dtos.add(comentarioToDto(comentario));
        }
        return dtos;
    }

    // Mapper para convertir de una lista de ReporteDto a una lista de Reporte
    public List<Comentario> dtoListToEntityList(List<ComentarioDto> dtoList) {
        List<Comentario> dtos = new ArrayList<>();
        for(ComentarioDto comentario: dtoList){
            dtos.add(dtoToComentario(comentario));
        }
        return dtos;
    }

}
