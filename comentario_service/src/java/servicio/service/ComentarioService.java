package servicio.service;

import dto.ComentarioDto;
import java.util.List;

public interface ComentarioService {

    void guardar(ComentarioDto comentarioDto);

    ComentarioDto buscarPorId(int id);

    List<ComentarioDto> listarTodos();

    boolean actualizar(ComentarioDto comentarioDto);

    boolean eliminar(int id);

    List<ComentarioDto> buscarPorCampaña(int campañaId);
}
