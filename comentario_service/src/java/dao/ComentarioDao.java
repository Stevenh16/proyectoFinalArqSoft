// src/java/dao/ComentarioDao.java
package dao;

import modelo.Comentario;
import java.util.List;

public interface ComentarioDao {
    void guardar(Comentario comentario);
    Comentario buscarPorId(int id);
    List<Comentario> listarTodos();
    boolean actualizar(Comentario comentario);
    boolean eliminar(int id);
    List<Comentario> buscarPorCampaña(int campañaId);
}