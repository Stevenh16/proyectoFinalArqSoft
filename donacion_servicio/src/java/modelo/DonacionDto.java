/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Steven
 */
public record DonacionDto(
    int id,
    int idCampaña,
    int idDonante,
    String tipo,
    String cantidad,
    Date fecha
){}
