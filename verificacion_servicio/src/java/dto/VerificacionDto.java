/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package dto;

import java.util.Date;


/**
 *
 * @author Usuario
 */
public record VerificacionDto(int id,
                            int campaña,
                            int usuario,
                            Date fechaVerificacion,
                            Date fechaActualizacion,
                            String estado,
                            String comentario) {

}
