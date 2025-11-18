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
public class Campaña {
    private final int id;
    private int idDonatario;
    private String titulo;
    private String descripcion;
    private String estado;
    private Date fechaInicio;
    private Date fechaFin;

    public Campaña(int id, int idDonatario, String titulo, String descripcion, String estado, Date fechaInicio) {
        this.id = id;
        this.idDonatario = idDonatario;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
    }

    public Campaña(int id, int idDonatario, String titulo, String descripcion, String estado, Date fechaInicio, Date fechaFin) {
        this.id = id;
        this.idDonatario = idDonatario;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Campaña(int id) {
        this.id = id;
    }
    
    @Override
    public String toString() {
        return "Campa\u00f1a{" + "id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion + ", estado=" + estado + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + '}';
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @return the titulo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * @param titulo the titulo to set
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * @return the descripcion
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion the descripcion to set
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdDonatario() {
        return idDonatario;
    }

    public void setIdDonatario(int idDonatario) {
        this.idDonatario = idDonatario;
    }

}
