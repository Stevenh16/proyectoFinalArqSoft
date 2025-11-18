package presentacion;

import servicio.service.ReporteService;
import servicio.serviceImpl.ReporteServiceImpl;
import dto.ReporteDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

@WebServlet(name = "ReporteServlet", urlPatterns = {"/ReporteServlet"})
public class ReporteServlet extends HttpServlet {

    private final ReporteService reporteService;
    private final Gson gson;

    // Constructor
    public ReporteServlet() throws SQLException  {
        this.reporteService = new ReporteServiceImpl();
        // Configurar Gson con el adaptador para LocalDate
        this.gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .setDateFormat("yyyy-MM-dd")
            .create();
    }

    // Método para procesar las peticiones
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        System.out.println("Acción recibida: " + action);

        // Configurar respuesta como JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            if (null == action) {
                // Acción no reconocida
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Acción no reconocida: " + action));
            } else // Filtra las acciones según el parámetro "action"
            switch (action) {
                case "crear" -> crearReporte(request, response);
                case "listar" -> listarReportes(request, response);
                case "buscar" -> buscarReportePorId(request, response);
                case "actualizar" -> actualizarReporte(request, response);
                case "eliminar" -> eliminarReporte(request, response);
                default -> {
                    // Acción no reconocida
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().write(gson.toJson("Acción no reconocida: " + action));
                }
            }
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error interno del servidor: " + e.getMessage()));
        }
    }

    // Acción para crear un reporte
    private void crearReporte(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String fechaCreacion = request.getParameter("fechaCreacion");
        String campañaId = request.getParameter("campaña");
        String usuarioId = request.getParameter("usuario");
        String tipoReporte = request.getParameter("tipoReporte");
        String estado = request.getParameter("estado");
        String comentario = request.getParameter("comentario");

        try {
            // Validar parámetros requeridos
            if (titulo == null || titulo.isEmpty() || descripcion == null || descripcion.isEmpty() ||
                fechaCreacion == null || fechaCreacion.isEmpty() || tipoReporte == null || tipoReporte.isEmpty()) {
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Todos los campos son requeridos"));
                return;
            }

            // Convertir la fecha de String a LocalDate
            LocalDate fechaCreacionDate = LocalDate.parse(fechaCreacion);
            

            int campaña = Integer.parseInt(campañaId);
            int usuario = Integer.parseInt(usuarioId);

            // Crear el ReporteDto con los valores obtenidos
            ReporteDto reporteDto = new ReporteDto(0, titulo, descripcion, fechaCreacionDate, campaña, usuario, tipoReporte, estado, comentario);

            // Llamar al servicio para guardar el reporte
            reporteService.guardarReporte(reporteDto);

            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().write(gson.toJson("Reporte creado con éxito"));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al crear reporte: " + e.getMessage()));
        }
    }

    // Acción para listar todos los reportes
    private void listarReportes(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            List<ReporteDto> reportes = reporteService.listarTodosLosReportes();
            response.getWriter().write(gson.toJson(reportes));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al listar reportes: " + e.getMessage()));
        }
    }

    // Acción para buscar un reporte por ID
    private void buscarReportePorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro id es requerido"));
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            ReporteDto reporte = reporteService.buscarReportePorId(id);
            
            if (reporte != null) {
                response.getWriter().write(gson.toJson(reporte));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(gson.toJson("Reporte no encontrado"));
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de reporte inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al buscar reporte: " + e.getMessage()));
        }
    }

    // Acción para actualizar un reporte
    private void actualizarReporte(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String fechaCreacion = request.getParameter("fechaCreacion");
        String campañaId = request.getParameter("campaña");
        String usuarioId = request.getParameter("usuario");
        String tipoReporte = request.getParameter("tipoReporte");
        String estado = request.getParameter("estado");
        String comentario = request.getParameter("comentario");

        try {
            int id = Integer.parseInt(idStr);
            
            // Validar parámetros requeridos
            if (titulo == null || titulo.isEmpty() || descripcion == null || descripcion.isEmpty() ||
                fechaCreacion == null || fechaCreacion.isEmpty() || tipoReporte == null || tipoReporte.isEmpty()) {
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Todos los campos son requeridos"));
                return;
            }

            // Convertir la fecha de String a LocalDate
            LocalDate fechaCreacionDate = LocalDate.parse(fechaCreacion);

            // Crear los DTOs de campaña y usuario
            int campaña = Integer.parseInt(campañaId);
            int usuario = Integer.parseInt(usuarioId);

            // Crear el ReporteDto con los valores obtenidos
            ReporteDto reporteDto = new ReporteDto(id, titulo, descripcion, fechaCreacionDate, campaña, usuario, tipoReporte, estado, comentario);

            // Llamar al servicio para actualizar el reporte
            reporteService.actualizarReporte(id, reporteDto);

            response.getWriter().write(gson.toJson("Reporte actualizado con éxito"));
            
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de reporte inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al actualizar reporte: " + e.getMessage()));
        }
    }

    // Acción para eliminar un reporte
    private void eliminarReporte(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");

        try {
            int id = Integer.parseInt(idStr);
            reporteService.eliminarReporte(id);

            response.getWriter().write(gson.toJson("Reporte eliminado con éxito"));
            
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de reporte inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al eliminar reporte: " + e.getMessage()));
        }
    }
    // Acción para listar reportes por estado
    // Acción para listar reportes por fecha

    // Acción para listar reportes por campaña
    private void listarReportesPorCampaña(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String campañaId = request.getParameter("campaña");
        
        try {
            int campaña = Integer.parseInt(campañaId);
            List<ReporteDto> reportes = reporteService.buscarReportesPorCampaña(campaña);
            response.getWriter().write(gson.toJson(reportes));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al listar reportes por campaña: " + e.getMessage()));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}