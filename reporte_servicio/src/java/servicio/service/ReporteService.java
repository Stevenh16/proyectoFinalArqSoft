package servicio.service;

import java.util.List;
import dto.ReporteDto;

public interface ReporteService {

    // Buscar un reporte por ID
    ReporteDto buscarReportePorId(int id);

    // Verificar si el reporte existe por ID
    boolean verificarSiElReporteExiste(int id);

    // Guardar un reporte tras verificar campaña y usuario
    void guardarReporte(ReporteDto reporte);

    // Listar todos los reportes
    List<ReporteDto> listarTodosLosReportes();

    // Actualizar un reporte tras verificar campaña y usuario
    void actualizarReporte(int id, ReporteDto reporte);

    // Eliminar un reporte
    void eliminarReporte(int id);

    // Buscar reportes por campaña
    List<ReporteDto> buscarReportesPorCampaña(int campaña);
}
