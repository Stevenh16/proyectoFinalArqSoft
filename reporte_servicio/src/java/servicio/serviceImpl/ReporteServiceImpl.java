package servicio.serviceImpl;

import dto.ReporteDto;
import mapper.ReporteMapper;
import repositorio.ReporteRepository;
import servicio.service.ReporteService;
import java.sql.SQLException;
import modelo.Reporte;

import java.time.LocalDate;
import java.util.List;

public class ReporteServiceImpl implements ReporteService {

    private final ReporteRepository reporteRepository;

    // Constructor
    public ReporteServiceImpl() throws SQLException {
        this.reporteRepository = new ReporteRepository();
    }

    @Override
    public ReporteDto buscarReportePorId(int id) {
        Reporte reporte = reporteRepository.buscarReportePorId(id);
        return ReporteMapper.reporteToDto(reporte);
    }

    @Override
    public boolean verificarSiElReporteExiste(int id) {
        return reporteRepository.verificarSiElReporteExiste(id);
    }

    @Override
    public void guardarReporte(ReporteDto reporteDto) {

        // Convertir ReporteDto a Reporte
        Reporte reporte = ReporteMapper.dtoToReporte(reporteDto);

        // Guardar el reporte
        reporteRepository.guardarReporte(reporte);
    }

    @Override
    public List<ReporteDto> listarTodosLosReportes() {
        List<Reporte> reportes = reporteRepository.listarTodosLosReportes();
        return ReporteMapper.entityListToDtoList(reportes);
    }

    @Override
    public void actualizarReporte(int id, ReporteDto reporteDto) {
        // Convertir ReporteDto a Reporte
        Reporte reporte = ReporteMapper.dtoToReporte(reporteDto);

        // Actualizar el reporte
        reporteRepository.actualizarReporte(id, reporte);
    }

    @Override
    public void eliminarReporte(int id) {
        reporteRepository.eliminarReporte(id);
    }

    @Override
    public List<ReporteDto> buscarReportesPorCampaña(int campaña) {
        List<Reporte> reportes = reporteRepository.buscarReportesPorCampaña(campaña);
        return ReporteMapper.entityListToDtoList(reportes);
    }
}
