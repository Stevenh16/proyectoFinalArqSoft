/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import modelo.Verificacion;

/**
 *
 * @author Usuario
 */
public interface VerificacionDao {

    void guardar(Verificacion verificacion);
    Verificacion buscarPorId(int id);
    Verificacion buscarPorCampaña(int campañaId);
    List<Verificacion> listarTodos();
    boolean actualizar(Verificacion verificacion);
    boolean eliminar(int id);
}
