/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorio;

import dao.VerificacionDao;
import factory.VerificacionDaoFactory;
import java.sql.SQLException;
import java.util.List;
import modelo.Verificacion;

/**
 *
 * @author Usuario
 */
public class VerificacionRepository {
    private final VerificacionDao verificacionDao;
    
    public VerificacionRepository(String tipo) throws SQLException{
        this.verificacionDao= VerificacionDaoFactory.dao(tipo);
    }
        // CRUD básico
    public void guardar(Verificacion verificacion){
        verificacionDao.guardar(verificacion);
    }
    public Verificacion buscarPorId(int id){
        return verificacionDao.buscarPorId(id);
    }
    public Verificacion buscarPorCampaña(int id){
        return verificacionDao.buscarPorCampaña(id);
    }
    public List<Verificacion> listarTodos(){
        return verificacionDao.listarTodos();
    }
    public boolean actualizar(Verificacion verificacion){
        return verificacionDao.actualizar(verificacion);
    }
    public boolean eliminar(int id){
        return verificacionDao.eliminar(id);
    }
    
}
