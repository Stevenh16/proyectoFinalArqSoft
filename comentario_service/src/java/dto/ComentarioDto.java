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
public record ComentarioDto(int id,
                            String contenido,
                            Date fechaCreacion,
                            Date fechaActualizacion,
                            String estado, 
                            int campaña) {

}
