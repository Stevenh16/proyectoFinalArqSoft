/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio.service;

import dto.VerificacionDto;
import java.util.List;

/**
 *
 * @author Usuario
 */
public interface VerificacionService {
    void guardar(VerificacionDto verificacion);
    VerificacionDto buscarPorId(int id);
    VerificacionDto buscarPorCampaña(int campañaId);
    List<VerificacionDto> listarTodos();
    boolean actualizar(VerificacionDto verificacion);
    boolean eliminar(int id);
}
