package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.EntidadDeSalud;
import dao.conexion.DatabaseConnection;
import factory.DatabaseConnectionFactory;

public class EntidadDeSaludDaoPostgres implements EntidadDeSaludDao {

    private final Connection conn;

    public EntidadDeSaludDaoPostgres(DatabaseConnection connection) throws SQLException {
        DatabaseConnection db = DatabaseConnectionFactory.connection("postgres");
        this.conn = db.getConnection();
    }

    @Override
    public EntidadDeSalud buscarEntidadDeSaludPorId(int id) {
        String sql = "SELECT * FROM entidades_de_salud WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapEntidad(rs);
            }
        } catch (SQLException e) {
        }
        return null;
    }

    @Override
    public boolean verificarSiEntidadDeSaludExiste(int id) {
        String sql = "SELECT id FROM entidades_de_salud WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Si hay fila → existe
        } catch (SQLException e) {
        }
        return false;
    }

    @Override
    public void guardar(EntidadDeSalud entidad, String tipo) {
        String sql = """
                INSERT INTO entidades_de_salud (nombre, pais, ciudad, tipo, usuario_gerente)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, entidad.getNombre());
            stmt.setString(2, entidad.getPais());
            stmt.setString(3, entidad.getCiudad());
            stmt.setString(4, tipo); // Usa el tipo recibido
            stmt.setInt(5, entidad.getUsuarioGerente());
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public List<EntidadDeSalud> buscarEntidadDeSaludPorNombre(String nombre) {
        List<EntidadDeSalud> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades_de_salud WHERE LOWER(nombre) LIKE LOWER(?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nombre + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapEntidad(rs));
            }
        } catch (SQLException e) {
        }
        return lista;
    }

    @Override
    public List<EntidadDeSalud> listarTodasLasEntidadDeSalud() {
        List<EntidadDeSalud> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades_de_salud";

        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                lista.add(mapEntidad(rs));
            }
        } catch (SQLException e) {
        }
        return lista;
    }

    @Override
    public void actualizarEntidadDeSalud(int id, EntidadDeSalud entidad, String tipo) {
        String sql = """
                UPDATE entidades_de_salud
                SET nombre = ?, pais = ?, ciudad = ?, tipo = ?, usuario_gerente = ?
                WHERE id = ?
                """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, entidad.getNombre());
            stmt.setString(2, entidad.getPais());
            stmt.setString(3, entidad.getCiudad());
            stmt.setString(4, tipo);
            stmt.setInt(5, entidad.getUsuarioGerente());
            stmt.setInt(6, id);

            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public void eliminarEntidadDeSalud(int id) {
        String sql = "DELETE FROM entidades_de_salud WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public List<EntidadDeSalud> buscarEntidadDeSaludPorDireccion(String ciudad) {
        List<EntidadDeSalud> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades_de_salud WHERE LOWER(ciudad) LIKE LOWER(?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + ciudad + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapEntidad(rs));
            }
        } catch (SQLException e) {
        }
        return lista;
    }

    @Override
    public List<EntidadDeSalud> buscarEntidadDeSaludPorGerente(int idGerente) {
        List<EntidadDeSalud> lista = new ArrayList<>();
        String sql = "SELECT * FROM entidades_de_salud WHERE usuario_gerente = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idGerente);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapEntidad(rs));
            }
        } catch (SQLException e) {
        }
        return lista;
    }
    
    private EntidadDeSalud mapEntidad(ResultSet rs) throws SQLException {
        EntidadDeSalud e = new EntidadDeSalud();
        e.setId(rs.getInt("id"));
        e.setNombre(rs.getString("nombre"));
        e.setPais(rs.getString("pais"));
        e.setCiudad(rs.getString("ciudad"));
        e.setTipo(rs.getString("tipo"));
        e.setUsuarioGerente(rs.getInt("usuario_gerente"));
        return e;
    }
}