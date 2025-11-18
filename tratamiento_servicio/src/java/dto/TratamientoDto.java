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
public record TratamientoDto(int idTratamiento,
                            String descripcion,
                            Date fechaInicio,
                            Date fechaFin,
                            String estado,
                            int entidadDeSalud,
                            int usuario,
                            String comentarios) {

}
