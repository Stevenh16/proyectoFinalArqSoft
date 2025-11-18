    package mapper;

import dto.EntidadDeSaludDto;
import java.util.ArrayList;
import modelo.EntidadDeSalud;
import java.util.List;
import java.util.stream.Collectors;

public class EntidadDeSaludMapper {

    // Convertir de Modelo a DTO
    public EntidadDeSaludDto toDto(EntidadDeSalud entity) {
        if (entity == null) {
            return null;
        }
        
        // Crear y devolver el DTO de EntidadDeSalud
        return new EntidadDeSaludDto(
                entity.getId(),
                entity.getNombre(),
                entity.getPais(),
                entity.getCiudad(),
                entity.getTipo(),
                entity.getUsuarioGerente()
        );
    }

    // Convertir de DTO a Modelo
    public EntidadDeSalud toModel(EntidadDeSaludDto dto) {
        if (dto == null) {
            return null;
        }
        return new EntidadDeSalud(
                dto.id(),
                dto.nombre(),
                dto.pais(),
                dto.ciudad(),
                dto.tipo(),
                dto.usuarioGerente()
        );
    }

    // Convertir lista de Modelos a lista de DTOs
    public List<EntidadDeSaludDto> toDtoList(List<EntidadDeSalud> entities) {
        if (entities == null || entities.isEmpty()) {
            return null;
        }
        List<EntidadDeSaludDto> dto = new ArrayList<>();
        for(EntidadDeSalud entidad : entities){
            dto.add(toDto(entidad));
        }
        return dto;
    }

    // Convertir lista de DTOs a lista de Modelos
    public List<EntidadDeSalud> toModelList(List<EntidadDeSaludDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return null;
        }
        List<EntidadDeSalud> entities = new ArrayList<>();
        for(EntidadDeSaludDto dto : dtos){
            entities.add(toModel(dto));
        }
        return entities;
    }
}
