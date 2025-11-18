package dao;

import dao.conexion.DatabaseConnection;
import factory.DatabaseConnectionFactory;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Tratamiento;

public class TratamientoDaoPostgre implements TratamientoDao {
    private final Connection conn;

    // Constructor que recibe el tipo de base de datos
    public TratamientoDaoPostgre(String tipoDb) throws SQLException {
        DatabaseConnection dbConnection = DatabaseConnectionFactory.connection(tipoDb);
        this.conn = dbConnection.getConection();
    }

    // Método para buscar un tratamiento por ID
    @Override
    public Tratamiento buscarTratamientoPorId(int id) {
        String sql = "SELECT * FROM tratamientos WHERE id_tratamiento = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Tratamiento(
                    rs.getInt("id_tratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("estado"),
                    rs.getInt("id_entidad"),
                    rs.getInt("id_usuario"), 
                    rs.getString("comentarios")
                );
            }
        } catch (SQLException e) {
        }
        return null; // Retorna null si no se encuentra el tratamiento
    }

    // Verificar si un tratamiento existe por ID
    @Override
    public boolean verificarSiElTratamientoExiste(int id) {
        String sql = "SELECT COUNT(*) FROM tratamientos WHERE id_tratamiento = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    // Guardar un tratamiento
    @Override
    public void guardar(Tratamiento tratamiento) {
        String sql = "INSERT INTO tratamientos (descripcion, fecha_inicio, fecha_fin, estado, id_entidad, id_usuario, comentarios) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tratamiento.getDescripcion()); // Descripción del tratamiento (puedes personalizar este campo)
            ps.setDate(2, Date.valueOf(LocalDate.now())); // Fecha de inicio, asumiendo que es hoy
            ps.setDate(3, Date.valueOf(LocalDate.now().plusMonths(1))); // Fecha de fin (puedes modificarlo según sea necesario)
            ps.setString(4, "Activo"); // Estado inicial
            ps.setInt(5, tratamiento.getEntidadDeSalud()); // Relación con la entidad de salud
            ps.setInt(6, tratamiento.getUsuario()); // Relación con la entidad de salud
            ps.setString(7, "Tratamiento en progreso"); // Comentarios iniciales
            ps.executeUpdate();
        } catch (SQLException e) {
        }
    }

    // Buscar tratamientos por nombre (esto asumo que buscas tratamientos relacionados a una descripción)
    @Override
    public List<Tratamiento> buscarTratamientoPorSuNombre(String tipo) {
        String sql = "SELECT * FROM tratamientos WHERE descripcion LIKE ?";
        List<Tratamiento> tratamientos = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + tipo + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tratamientos.add(new Tratamiento(
                    rs.getInt("id_tratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("estado"),
                    rs.getInt("id_entidad"),
                    rs.getInt("id_usuario"), 
                    rs.getString("comentarios")
                ));
            }
        } catch (SQLException e) {
        }
        return tratamientos;
    }

    // Listar todos los tratamientos
    @Override
    public List<Tratamiento> listarTodosLosTratamietnos() {
        String sql = "SELECT * FROM tratamientos";
        List<Tratamiento> tratamientos = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tratamientos.add(new Tratamiento(
                    rs.getInt("id_tratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("estado"),
                    rs.getInt("id_entidad"),
                    rs.getInt("id_usuario"),    
                    rs.getString("comentarios")
                ));
            }
        } catch (SQLException e) {
        }
        return tratamientos;
    }

    // Actualizar un tratamiento
    @Override
    public void actualizarTratamiento(int id, Tratamiento tratamiento) {
        String sql = "UPDATE tratamientos SET descripcion = ?, fecha_inicio = ?, fecha_fin = ?, estado = ?, id_entidad = ?, id_usuario = ?, comentarios = ? WHERE id_tratamiento = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tratamiento.getDescripcion());
            ps.setDate(2, new java.sql.Date(tratamiento.getFechaInicio().getTime()));
            ps.setDate(3, new java.sql.Date(tratamiento.getFechaFin().getTime()));
            ps.setString(4, tratamiento.getEstado());
            ps.setInt(5, tratamiento.getEntidadDeSalud());
            ps.setInt(6, tratamiento.getUsuario());
            ps.setString(7, tratamiento.getComentarios());
            ps.setInt(8, id);
            ps.executeUpdate();
        } catch (SQLException e) {
        }
    }

    // Eliminar un tratamiento
    @Override
    public void eliminarTratamiento(int id) {
        String sql = "DELETE FROM tratamientos WHERE id_tratamiento = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
        }
    }

    // Buscar tratamientos por fecha
    @Override
    public List<Tratamiento> buscarTratamientosPorFecha(LocalDate fecha) {
        String sql = "SELECT * FROM tratamientos WHERE fecha_inicio = ?";
        List<Tratamiento> tratamientos = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fecha));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tratamientos.add(new Tratamiento(
                    rs.getInt("id_tratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("estado"),
                    rs.getInt("id_entidad"),
                    rs.getInt("id_usuario"),
                    rs.getString("comentarios")
                ));
            }
        } catch (SQLException e) {
        }
        return tratamientos;
    }

    // Buscar tratamientos por estado
    @Override
    public List<Tratamiento> buscarTratamientosPorEstado(String estado) {
        String sql = "SELECT * FROM tratamientos WHERE estado = ?";
        List<Tratamiento> tratamientos = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tratamientos.add(new Tratamiento(
                    rs.getInt("id_tratamiento"),
                    rs.getString("descripcion"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_fin"),
                    rs.getString("estado"),
                    rs.getInt("id_entidad"),
                    rs.getInt("id_usuario"), 
                    rs.getString("comentarios")
                ));
            }
        } catch (SQLException e) {
        }
        return tratamientos;
    }
}
