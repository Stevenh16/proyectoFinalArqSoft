/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Usuario
 */
public class Verificacion {
    private int id;
    private int campaña;
    private int usuario;
    private Date fechaVerificacion;
    private Date fechaActualizacion;
    private String estado;
    private String comentario;

    public Verificacion() {
    }

    @Override
    public String toString() {
        return "Verificacion{" + "id=" + getId() + ", campa\u00f1a=" + getCampaña() + ", usuario=" + getUsuario() + ", fechaVerificacion=" + getFechaVerificacion() + ", fechaActualizacion=" + getFechaActualizacion() + ", estado=" + getEstado() + ", comentario=" + getComentario() + '}';
    }

    public Verificacion(int id, int campaña, int usuario, Date fechaVerificacion, Date fechaActualizacion, String estado, String comentario) {
        this.id = id;
        this.campaña = campaña;
        this.usuario = usuario;
        this.fechaVerificacion = fechaVerificacion;
        this.fechaActualizacion = fechaActualizacion;
        this.estado = estado;
        this.comentario = comentario;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the campaña
     */
    public int getCampaña() {
        return campaña;
    }

    /**
     * @param campaña the campaña to set
     */
    public void setCampaña(int campaña) {
        this.campaña = campaña;
    }

    /**
     * @return the usuario
     */
    public int getUsuario() {
        return usuario;
    }

    /**
     * @param usuario the usuario to set
     */
    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }

    /**
     * @return the fechaVerificacion
     */
    public Date getFechaVerificacion() {
        return fechaVerificacion;
    }

    /**
     * @param fechaVerificacion the fechaVerificacion to set
     */
    public void setFechaVerificacion(Date fechaVerificacion) {
        this.fechaVerificacion = fechaVerificacion;
    }

    /**
     * @return the fechaActualizacion
     */
    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    /**
     * @param fechaActualizacion the fechaActualizacion to set
     */
    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    /**
     * @return the estado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado the estado to set
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return the comentario
     */
    public String getComentario() {
        return comentario;
    }

    /**
     * @param comentario the comentario to set
     */
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
    
}
