/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class EntidadDeSalud{
    private int id;
    private String nombre;
    private String pais;
    private String ciudad;
    private String tipo;
    private int usuarioGerente;

    public EntidadDeSalud(int id, String nombre, String pais, String ciudad, String tipo, int usuarioGerente) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.ciudad = ciudad;
        this.tipo = tipo;
        this.usuarioGerente = usuarioGerente;
    }

    public EntidadDeSalud() {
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
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the pais
     */
    public String getPais() {
        return pais;
    }

    /**
     * @param pais the pais to set
     */
    public void setPais(String pais) {
        this.pais = pais;
    }

    /**
     * @return the ciudad
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     * @param ciudad the ciudad to set
     */
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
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
     * @return the usuarioGerente
     */
    public int getUsuarioGerente() {
        return usuarioGerente;
    }

    /**
     * @param usuarioGerente the usuarioGerente to set
     */
    public void setUsuarioGerente(int usuarioGerente) {
        this.usuarioGerente = usuarioGerente;
    }
   
    
}
