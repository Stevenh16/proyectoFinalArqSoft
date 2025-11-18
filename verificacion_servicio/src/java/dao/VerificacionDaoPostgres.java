package dao;

import modelo.Verificacion;

import java.sql.*;
import java.util.List;

import dao.connection.DatabaseConnection;
import factory.DataBaseConnectionFactory;
import java.time.Instant;
import java.util.ArrayList;

public class VerificacionDaoPostgres implements VerificacionDao {
    private final Connection conn;
    public VerificacionDaoPostgres(String tipoDb) throws SQLException {
        DatabaseConnection dbConnection = DataBaseConnectionFactory.connection(tipoDb);
        this.conn = dbConnection.getConection();
    }

    @Override
    public void guardar(Verificacion v) {
        String sql = """
            INSERT INTO verificaciones (campana, usuario, fecha_verificacion, fecha_actualizacion, estado, comentario)
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, v.getCampaña());
            stmt.setInt(2, v.getUsuario());
            if (v.getFechaVerificacion()!= null) {
                stmt.setTimestamp(3, new Timestamp(v.getFechaVerificacion().getTime()));
            } else {
                stmt.setTimestamp(3, Timestamp.from(Instant.now()));
            }
            
            if (v.getFechaActualizacion() != null) {
                stmt.setTimestamp(4, new Timestamp(v.getFechaActualizacion().getTime()));
            } else {
                stmt.setNull(4, Types.TIMESTAMP);
            }
            stmt.setString(5, v.getEstado());
            stmt.setString(6, v.getComentario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error insertando verificación", e);
        }
    }

    @Override
    public Verificacion buscarPorId(int id) {
        String sql = "SELECT * FROM verificaciones WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapVerificacion(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error insertando verificación", e);
        }
        
        return null;
    }

    @Override
    public Verificacion buscarPorCampaña(int campañaId) {
        String sql = "SELECT * FROM verificaciones WHERE campana = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, campañaId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapVerificacion(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Verificacion> listarTodos() {
        List<Verificacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM verificaciones ORDER BY id";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapVerificacion(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public boolean actualizar(Verificacion v) {
        String sql = """
            UPDATE verificaciones
            SET campana = ?, usuario = ?, fecha_verificacion = ?, fecha_actualizacion = ?, estado = ?, comentario = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, v.getCampaña());
            stmt.setInt(2, v.getUsuario());
            stmt.setTimestamp(3, new Timestamp(v.getFechaVerificacion().getTime()));

            if (v.getFechaActualizacion() != null) {
                stmt.setTimestamp(4, new Timestamp(v.getFechaActualizacion().getTime()));
            } else {
                stmt.setNull(4, Types.TIMESTAMP);
            }

            stmt.setString(5, v.getEstado());
            stmt.setString(6, v.getComentario());
            stmt.setInt(7, v.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM verificaciones WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    private Verificacion mapVerificacion(ResultSet rs) throws SQLException {
        Verificacion v = new Verificacion();

        v.setId(rs.getInt("id"));
        v.setCampaña(rs.getInt("campana"));
        v.setUsuario(rs.getInt("usuario"));
        v.setFechaVerificacion(rs.getTimestamp("fecha_verificacion"));
        v.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
        v.setEstado(rs.getString("estado"));
        v.setComentario(rs.getString("comentario"));

        return v;
    }
    
}

