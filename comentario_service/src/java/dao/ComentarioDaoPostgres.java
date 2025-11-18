package dao;

import java.sql.*;

import dao.connection.DatabaseConnection;
import factory.DatabaseConnectionFactory;
import java.util.ArrayList;
import java.util.List;
import modelo.Comentario;

public class ComentarioDaoPostgres implements ComentarioDao {
    private final Connection conn;

    public ComentarioDaoPostgres(DatabaseConnection connection) throws SQLException {
        DatabaseConnection db = DatabaseConnectionFactory.connection("postgres");
        this.conn = db.getConnection();
    }
    
    @Override
    public void guardar(Comentario c) {
        String sql = """
            INSERT INTO comentarios (contenido, fecha_creacion, fecha_actualizacion, estado, campana)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getContenido());

            if (c.getFechaCreacion() != null)
                stmt.setTimestamp(2, new Timestamp(c.getFechaCreacion().getTime()));
            else
                stmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));

            if (c.getFechaActualizacion() != null)
                stmt.setTimestamp(3, new Timestamp(c.getFechaActualizacion().getTime()));
            else
                stmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));

            stmt.setString(4, c.getEstado());
            stmt.setInt(5, c.getCampaña());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error guardando comentario", e);
        }
    }
    
    @Override
    public Comentario buscarPorId(int id) {
        String sql = "SELECT * FROM comentarios WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Comentario c = new Comentario();
                c.setId(rs.getInt("id"));
                c.setContenido(rs.getString("contenido"));
                c.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                c.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                c.setEstado(rs.getString("estado"));
                c.setCampaña(rs.getInt("campana"));
                return c;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error buscando comentario", e);
        }

        return null;
    }

    @Override
    public List<Comentario> listarTodos() {
        List<Comentario> lista = new ArrayList<>();
        String sql = "SELECT * FROM comentarios ORDER BY id";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Comentario c = new Comentario();
                c.setId(rs.getInt("id"));
                c.setContenido(rs.getString("contenido"));
                c.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                c.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                c.setEstado(rs.getString("estado"));
                c.setCampaña(rs.getInt("campana"));

                lista.add(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error listando comentarios", e);
        }

        return lista;
    }

    @Override
    public boolean actualizar(Comentario c) {
        String sql = """
            UPDATE comentarios SET contenido = ?, fecha_actualizacion = ?, 
            estado = ?, campana = ? WHERE id = ?
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getContenido());
            stmt.setTimestamp(2, new Timestamp(System.currentTimeMillis())); // actualiza automáticamente
            stmt.setString(3, c.getEstado());
            stmt.setInt(4, c.getCampaña());
            stmt.setInt(5, c.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error actualizando comentario", e);
        }
    }

    
    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM comentarios WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error eliminando comentario", e);
        }
    }
    
    @Override
    public List<Comentario> buscarPorCampaña(int campanaId) {
        List<Comentario> lista = new ArrayList<>();
        String sql = "SELECT * FROM comentarios WHERE campana = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, campanaId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Comentario c = new Comentario();
                c.setId(rs.getInt("id"));
                c.setContenido(rs.getString("contenido"));
                c.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                c.setFechaActualizacion(rs.getTimestamp("fecha_actualizacion"));
                c.setEstado(rs.getString("estado"));
                c.setCampaña(rs.getInt("campana"));

                lista.add(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error buscando comentarios por campaña", e);
        }

        return lista;
    }
    
}
