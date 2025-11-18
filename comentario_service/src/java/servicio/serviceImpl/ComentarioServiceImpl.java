package servicio.serviceImpl;

import dto.ComentarioDto;
import java.sql.SQLException;
import mapper.ComentarioMapper;
import modelo.Comentario;
import repositorio.ComentarioRepository;
import java.util.List;
import java.util.stream.Collectors;
import servicio.service.ComentarioService;

public class ComentarioServiceImpl implements ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final ComentarioMapper mapper;

    public ComentarioServiceImpl() throws SQLException {
        this.comentarioRepository= new ComentarioRepository();
        this.mapper = new ComentarioMapper();
    }

    @Override
    public void guardar(ComentarioDto comentarioDto) {
        Comentario comentario = mapper.dtoToComentario(comentarioDto);
        if(comentario !=null){
            comentarioRepository.guardar(comentario);
        }
    }

    @Override
    public ComentarioDto buscarPorId(int id) {
        return mapper.comentarioToDto(comentarioRepository.buscarPorId(id));
    }

    @Override
    public List<ComentarioDto> listarTodos() {
        return comentarioRepository.listarTodos()
                .stream()
                .map(mapper::comentarioToDto)
                .collect(Collectors.toList());
    }

    @Override
    public boolean actualizar(ComentarioDto comentarioDto) {
        if(comentarioDto !=null){
            Comentario comentario = mapper.dtoToComentario(comentarioDto);
            return comentarioRepository.actualizar(comentario);
        }else {
            return false;
        }
        
    }

    @Override
    public boolean eliminar(int id) {
        if(id>0){
            return comentarioRepository.eliminar(id);
        } else {
            return false;
        }
        
    }

    @Override
    public List<ComentarioDto> buscarPorCampaña(int campañaId) {
        if(campañaId >0){
            return comentarioRepository.buscarPorCampaña(campañaId)
                .stream()
                .map(mapper::comentarioToDto)
                .collect(Collectors.toList());
        }else {
            return null;
        }
        
    }

}
