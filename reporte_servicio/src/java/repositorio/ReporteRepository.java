package repositorio;

import java.sql.SQLException;
import java.util.List;
import dao.ReporteDao;
import factory.ReporteDaoFactory;
import modelo.Reporte;

/**
 *
 * @author Usuario
 */
public class ReporteRepository {
    private final ReporteDao reporteDao;

    // Constructor que inicializa el Dao dependiendo del tipo de base de datos
    public ReporteRepository() throws SQLException {
        reporteDao = ReporteDaoFactory.dao("postgres");
    }

    // Buscar un reporte por ID
    public Reporte buscarReportePorId(int id) {
        return reporteDao.buscarReportePorId(id);
    }

    // Verificar si un reporte existe por ID
    public boolean verificarSiElReporteExiste(int id) {
        return reporteDao.verificarSiElReporteExiste(id);
    }

    // Guardar un reporte en la base de datos
    public void guardarReporte(Reporte reporte) {
        reporteDao.guardar(reporte);
    }

    // Listar todos los reportes
    public List<Reporte> listarTodosLosReportes() {
        return reporteDao.listarTodosLosReportes();
    }

    // Actualizar un reporte en la base de datos
    public void actualizarReporte(int id, Reporte reporte) {
        reporteDao.actualizarReporte(id, reporte);
    }

    // Eliminar un reporte de la base de datos
    public void eliminarReporte(int id) {
        reporteDao.eliminarReporte(id);
    }

    // Buscar reportes por campaña
    public List<Reporte> buscarReportesPorCampaña(int campaña) {
        return reporteDao.buscarReportesPorCampaña(campaña);
    }
}
