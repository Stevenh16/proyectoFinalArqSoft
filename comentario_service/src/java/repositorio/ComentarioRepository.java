/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorio;

import dao.ComentarioDao;
import factory.ComentarioDaoFactory;
import java.sql.SQLException;
import java.util.List;
import modelo.Comentario;
/**
 *
 * @author Usuario
 */
public class ComentarioRepository {
    private final ComentarioDao comentarioDao;
    
    public ComentarioRepository() throws SQLException{
        comentarioDao= ComentarioDaoFactory.dao("postgres");
    }
    
    public void guardar(Comentario comentario){
        comentarioDao.guardar(comentario);
    }
    public Comentario buscarPorId(int id){
        return comentarioDao.buscarPorId(id);
    }
    public List<Comentario> listarTodos(){
        return comentarioDao.listarTodos();
    }
    public boolean actualizar(Comentario comentario){
        return comentarioDao.actualizar(comentario);
    }
    public boolean eliminar(int id){
        return comentarioDao.eliminar(id);
    }
    
    public List<Comentario> buscarPorCampaña(int campañaId){
        return comentarioDao.buscarPorCampaña(campañaId);
    }
    
}
