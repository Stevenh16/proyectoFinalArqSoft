/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Steven
 */
public class CampañaDaoPostgres implements CampañaDao{

    public Connection conectarBaseDeDatos() throws ClassNotFoundException, SQLException{
        Class.forName("org.postgresql.Driver");
        System.out.println("Intentando conectar con:");
        System.out.println("jdbc:postgresql://localhost:5432/campanias");
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/campanas","postgres","1605");
    }
    
    @Override
    public int save(Campaña cam) {
        int idEstado = obtenerIdEstadoPorNombre(cam.getEstado());
        try{
            int rowsAffected;
            try (Connection c = conectarBaseDeDatos()) {
                try (PreparedStatement st = c.prepareStatement("INSERT INTO campanas (id_estado,id_donatario,titulo,descripcion,fecha_inicio) VALUES(?,?,?,?,?)")) {
                    st.setInt(1, idEstado);
                    st.setInt(2, cam.getIdDonatario());
                    st.setString(3, cam.getTitulo());
                    st.setString(4, cam.getDescripcion());
                    st.setDate(5, new java.sql.Date(cam.getFechaInicio().getTime()));
                    rowsAffected = st.executeUpdate();
                }
                System.out.println(rowsAffected + " row(s) inserted.");
            }
            return rowsAffected;
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(CampañaDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0;
    }

    public int obtenerIdEstadoPorNombre(String estado) {
        try (Connection c = conectarBaseDeDatos(); Statement st = c.createStatement()) {
                ResultSet rs = st.executeQuery("SELECT id FROM estado_campana WHERE nombre = '"+estado+"'");
                if(rs.next()){
                    return rs.getInt("id");
                }
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(CampañaDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0;
    }
    
    @Override
    public int update(Campaña cam, int id) {
        String sql = "UPDATE campanas SET fecha_fin = ?, id_estado = 2 WHERE id = ?";
        try (Connection c = conectarBaseDeDatos(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(cam.getFechaFin().getTime()));
            ps.setInt(2, id);

            int filas = ps.executeUpdate();
            return filas;
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(CampañaDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 0; 
    }

    @Override
    public int delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Campaña getById(int id) {
        try{
            try (Connection c = conectarBaseDeDatos()) {
                PreparedStatement ps = c.prepareStatement(
                    "SELECT "
                    + "c.id, "
                    + "c.id_donatario, "
                    + "c.titulo, "
                    + "c.descripcion, "
                    + "c.fecha_inicio, "
                    + "c.fecha_fin, "
                    + "e.nombre AS estado "
                    + "FROM campanas AS c "
                    + "JOIN estado_campana AS e ON e.id = c.id_estado "
                    + "WHERE c.id = ?"
                );
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return new Campaña(
                        rs.getInt("id"),
                        rs.getInt("id_donatario"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getString("estado"),
                        rs.getDate("fecha_inicio"),
                        rs.getDate("fecha_fin") != null ? rs.getDate("fecha_fin") : null
                    );
                }
            }
        } catch (SQLException | ClassNotFoundException ex){
            Logger.getLogger(CampañaDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List<Campaña> getAll() {
        List<Campaña> campañas = new SortedList<>(Comparator.comparing(Campaña::getFechaInicio),2);
        try{
            System.out.println("TRY");
            Connection c = conectarBaseDeDatos();
            System.out.println("CONEXIÓN OK");
            Statement st = c.createStatement();
            System.out.println("STATEMENT OK");
            ResultSet rs = st.executeQuery("SELECT * FROM campanas");
            System.out.println("QUERY OK");
            while (rs.next()) {
                System.out.println("Leyendo fila");
                System.out.println("Id campaña:  "+rs.getInt("id"));
                Campaña campaña = getById(rs.getInt("id"));
                System.out.println(campaña.toString());
                campañas.add(campaña);
            }
        } catch (SQLException | ClassNotFoundException ex){
            System.out.println("ERROR EN DAO:");
            ex.printStackTrace();
            Logger.getLogger(CampañaDaoPostgres.class.getName()).log(Level.SEVERE, null, ex);
        }
        System.out.println(campañas.toString());
        return campañas;
    }
    
}
