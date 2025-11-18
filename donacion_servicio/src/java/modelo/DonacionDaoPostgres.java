/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.*;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import repositorio.DonacionRepositorio;

/**
 *
 * @author Steven
 */
public class DonacionDaoPostgres implements DonacionDao {

    public Connection conectarBaseDeDatos() throws ClassNotFoundException, SQLException{
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/donaciones","postgres","1605");
    }

    @Override
    public int save(Donacion d) {
        try{
            int rowsAffected;
            int idTipo = obtenerIdtipoPorNombre(d.getTipo());
            if(idTipo > 0){
                try (Connection c = conectarBaseDeDatos()) {
                    try (PreparedStatement st = c.prepareStatement("INSERT INTO donaciones (id_campaña,id_tipo,id_donante,cantidad,fecha) VALUES(?,?,?,?,?)")) {
                        st.setInt(1, d.getCampaña());
                        st.setInt(2, idTipo);
                        st.setInt(3, d.getDonante());
                        st.setString(4, d.getCantidad());
                        st.setDate(5, new java.sql.Date(d.getFecha().getTime()));
                        rowsAffected = st.executeUpdate();
                    }
                    System.out.println(rowsAffected + " row(s) inserted.");
                }
                return rowsAffected;
            }
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(DonacionDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0;
    }

    @Override
    public int update(Donacion c, int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Donacion getById(int id) {
        try (Connection c = conectarBaseDeDatos()) {
            PreparedStatement ps = c.prepareStatement(
                    "SELECT "
                      + "d.id, "
                      + "d.id_campaña, "
                      + "d.id_donante, "
                      + "d.cantidad, "
                      + "d.fecha, "
                      + "t.nombre AS tipo "
                      + "FROM donaciones AS d "
                      + "JOIN tipo_donaciones AS t ON d.id_tipo = t.id "
                      + "WHERE d.id = ? "
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Donacion(
                        rs.getInt("id"), 
                        rs.getString("tipo"),
                        rs.getString("cantidad"),
                        rs.getDate("fecha"),
                        rs.getInt("id_campaña"),
                        rs.getInt("id_donante")
                );
            }
        } catch (SQLException | ClassNotFoundException ex){
            Logger.getLogger(DonacionDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List<Donacion> getAll() {
        List<Donacion> list = new SortedList<>(Comparator.comparing(Donacion::getFecha),2);
        try (Connection c = conectarBaseDeDatos(); Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT id FROM donaciones");
            while(rs.next()){
                list.add(getById(rs.getInt("id")));
            }
        } catch (SQLException | ClassNotFoundException ex){
            Logger.getLogger(DonacionDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
    
   public int obtenerIdtipoPorNombre(String tipo) {
        try (Connection c = conectarBaseDeDatos(); Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT id FROM tipo_donaciones WHERE nombre = '"+tipo+"'");
            if(rs.next()){
                return rs.getInt("id");
            }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DonacionRepositorio.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0;
    }

    @Override
    public List<String> getAllTypes() {
        List<String> list = new SortedList<String>(Comparator.naturalOrder(),2);
        try (Connection c = conectarBaseDeDatos(); Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT nombre FROM tipo_donaciones");
            while(rs.next()){
                list.add(rs.getString("nombre"));
            }
        } catch (SQLException | ClassNotFoundException ex){
            Logger.getLogger(DonacionDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
   
}
