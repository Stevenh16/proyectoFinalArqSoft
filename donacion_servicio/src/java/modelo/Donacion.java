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
public class Donacion {
    private final int id;
    private int idCampaña;
    private int idDonante;
    private String tipo;
    private String cantidad;
    private Date fecha;

    public Donacion(int id, String tipo, String cantidad, Date fecha, int campaña, int donante) {
        this.id = id;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.idCampaña = campaña;
        this.idDonante = donante;
    }

    public Donacion(int id, String tipo, String cantidad, Date fecha, int donante) {
        this.id = id;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.idDonante = donante;
    }

    @Override
    public String toString() {
        return "Donacion{" + "id=" + id + ", tipo=" + tipo + ", cantidad=" + cantidad + ", fecha=" + fecha + ", campa\u00f1a=" + idCampaña + ", donante=" + idDonante + '}';
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @return the tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * @return the cantidad
     */
    public String getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad the cantidad to set
     */
    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * @return the fecha
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the campaña
     */
    public int getCampaña() {
        return idCampaña;
    }

    /**
     * @param campaña the campaña to set
     */
    public void setCampaña(int campaña) {
        this.idCampaña = campaña;
    }

    public int getDonante() {
        return idDonante;
    }

    public void setDonante(int donante) {
        this.idDonante = donante;
    }
    
    
}
