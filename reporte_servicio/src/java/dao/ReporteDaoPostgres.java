package dao;

import dao.connection.DataBaseConnection;
import factory.DataBaseConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Reporte;

public class ReporteDaoPostgres implements ReporteDao {
    private final Connection conn;

    public ReporteDaoPostgres(DataBaseConnection connection) throws SQLException {
        DataBaseConnection db = DataBaseConnectionFactory.connection("postgres");
        this.conn = db.getConnection();
    }

    @Override
    public Reporte buscarReportePorId(int id) {
        String sql = "SELECT * FROM reportes WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearReporte(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ---------------------------------------------------------
    //   VERIFICAR SI EXISTE REPORTE POR ID
    // ---------------------------------------------------------
    @Override
    public boolean verificarSiElReporteExiste(int id) {
        String sql = "SELECT 1 FROM reportes WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Si hay fila → existe
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------------------------------------------------
    //   GUARDAR NUEVO REPORTE
    // ---------------------------------------------------------
    @Override
    public void guardar(Reporte r) {
        String sql = """
            INSERT INTO reportes 
            (titulo, descripcion, fecha_creacion, campaña, usuario_m, tipo_reporte, estado, comentario)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, r.getTitulo());
            stmt.setString(2, r.getDescripcion());
            stmt.setDate(3, Date.valueOf(r.getFechaCreacion()));
            stmt.setInt(4, r.getCampaña());
            stmt.setInt(5, r.getUsuarioM());
            stmt.setString(6, r.getTipoReporte());
            stmt.setString(7, r.getEstado());
            stmt.setString(8, r.getComentario());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    //   LISTAR TODOS LOS REPORTES
    // ---------------------------------------------------------
    @Override
    public List<Reporte> listarTodosLosReportes() {
        List<Reporte> lista = new ArrayList<>();
        String sql = "SELECT * FROM reportes ORDER BY id";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearReporte(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ---------------------------------------------------------
    //   ACTUALIZAR REPORTE
    // ---------------------------------------------------------
    @Override
    public void actualizarReporte(int id, Reporte r) {
        String sql = """
            UPDATE reportes SET 
                titulo = ?, 
                descripcion = ?, 
                fecha_creacion = ?, 
                campaña = ?, 
                usuario_m = ?, 
                tipo_reporte = ?, 
                estado = ?, 
                comentario = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, r.getTitulo());
            stmt.setString(2, r.getDescripcion());
            stmt.setDate(3, Date.valueOf(r.getFechaCreacion()));
            stmt.setInt(4, r.getCampaña());
            stmt.setInt(5, r.getUsuarioM());
            stmt.setString(6, r.getTipoReporte());
            stmt.setString(7, r.getEstado());
            stmt.setString(8, r.getComentario());
            stmt.setInt(9, id);

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    //   ELIMINAR REPORTE
    // ---------------------------------------------------------
    @Override
    public void eliminarReporte(int id) {
        String sql = "DELETE FROM reportes WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    //    BUSCAR POR CAMPAÑA
    // ---------------------------------------------------------
    @Override
    public List<Reporte> buscarReportesPorCampaña(int campaña) {
        List<Reporte> lista = new ArrayList<>();
        String sql = "SELECT * FROM reportes WHERE campaña = ? ORDER BY fecha_creacion";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, campaña);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearReporte(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ---------------------------------------------------------
    //   MÉTODO AUXILIAR → convierte ResultSet en Reporte
    // ---------------------------------------------------------
    private Reporte mapearReporte(ResultSet rs) throws SQLException {
        Reporte r = new Reporte();

        r.setId(rs.getInt("id"));
        r.setTitulo(rs.getString("titulo"));
        r.setDescripcion(rs.getString("descripcion"));
        r.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());
        r.setCampaña(rs.getInt("campaña"));
        r.setUsuarioM(rs.getInt("usuario_m"));
        r.setTipoReporte(rs.getString("tipo_reporte"));
        r.setEstado(rs.getString("estado"));
        r.setComentario(rs.getString("comentario"));

        return r;
    }
    
}