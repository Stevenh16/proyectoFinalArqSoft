package presentacion;

import servicio.service.TratamientoService;
import servicio.serviceImpl.TratamientoServiceImpl;
import dto.TratamientoDto;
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
import java.util.Date;

@WebServlet(name = "TratamientoServlet", urlPatterns = {"/TratamientoServlet"})
public class TratamientoServlet extends HttpServlet {

    private final TratamientoService tratamientoService;
    private final Gson gson;

    // Constructor  
    public TratamientoServlet() throws SQLException {
        this.tratamientoService = new TratamientoServiceImpl("postgre");
        this.gson = new Gson();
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
                case "crear" -> crearTratamiento(request, response);
                case "listar" -> listarTratamientos(request, response);
                case "buscar" -> buscarTratamientoPorId(request, response);
                case "actualizar" -> actualizarTratamiento(request, response);
                case "eliminar" -> eliminarTratamiento(request, response);
                case "listarPorFecha" -> listarTratamientosPorFecha(request, response);
                case "listarPorEstado" -> listarTratamientosPorEstado(request, response);
                case "buscarPorNombre" -> buscarTratamientoPorNombre(request, response);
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

    // Acción para crear un tratamiento
    private void crearTratamiento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String descripcion = request.getParameter("descripcion");
        String estado = request.getParameter("estado");
        String idEntidadDeSalud = request.getParameter("idEntidadDeSalud");
        String usuario = request.getParameter("usuario");
        String comentarios = request.getParameter("comentarios");

        try {
            // Validar parámetros requeridos
            if (descripcion == null || descripcion.isEmpty() || 
                estado == null || estado.isEmpty() ||
                //fechaInicio == null || fechaInicio.isEmpty() ||
                idEntidadDeSalud == null || idEntidadDeSalud.isEmpty()) {
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Todos los campos requeridos: descripcion, estado, fechaInicio, idEntidadDeSalud"));
                return;
            }

            // Convertir fechas
            //LocalDate fechaInicioDate = LocalDate.parse(fechaInicio);
            //LocalDate fechaFinDate = fechaFin != null && !fechaFin.isEmpty() ? LocalDate.parse(fechaFin) : null;
            
            int idEntidad = Integer.parseInt(idEntidadDeSalud);
            int idUsuario = Integer.parseInt(usuario);
            TratamientoDto tratamientoDto = new TratamientoDto(0, descripcion, new Date(), new Date(), estado, idEntidad, idUsuario, comentarios);
            
            // Guardar tratamiento
            tratamientoService.guardar(tratamientoDto);
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().write(gson.toJson("Tratamiento creado con éxito"));
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de entidad de salud inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al crear tratamiento: " + e.getMessage()));
        }
    }

    // Acción para listar todos los tratamientos
    private void listarTratamientos(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            List<TratamientoDto> tratamientos = tratamientoService.listarTodosLosTratamientos();
            response.getWriter().write(gson.toJson(tratamientos));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al listar tratamientos: " + e.getMessage()));
        }
    }

    // Acción para listar tratamientos por fecha
    private void listarTratamientosPorFecha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String fechaParam = request.getParameter("fecha");
        
        if (fechaParam == null || fechaParam.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro fecha es requerido"));
            return;
        }
        
        try {
            LocalDate fecha = LocalDate.parse(fechaParam);
            List<TratamientoDto> tratamientos = tratamientoService.buscarTratamientosPorFecha(fecha);
            response.getWriter().write(gson.toJson(tratamientos));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("Error al procesar la fecha: " + e.getMessage()));
        }
    }

    // Acción para listar tratamientos por estado
    private void listarTratamientosPorEstado(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String estado = request.getParameter("estado");
        
        if (estado == null || estado.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro estado es requerido"));
            return;
        }
        
        try {
            List<TratamientoDto> tratamientos = tratamientoService.buscarTratamientosPorEstado(estado);
            response.getWriter().write(gson.toJson(tratamientos));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al listar tratamientos por estado: " + e.getMessage()));
        }
    }

    // Acción para buscar un tratamiento por ID
    private void buscarTratamientoPorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro id es requerido"));
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            TratamientoDto tratamiento = tratamientoService.buscarTratamientoPorId(id);
            
            if (tratamiento != null) {
                response.getWriter().write(gson.toJson(tratamiento));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(gson.toJson("Tratamiento no encontrado"));
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de tratamiento inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al buscar tratamiento: " + e.getMessage()));
        }
    }

    // Acción para actualizar un tratamiento
    private void actualizarTratamiento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        String descripcion = request.getParameter("descripcion");
        String estado = request.getParameter("estado");
        String fechaInicio = request.getParameter("fechaInicio");
        String comentarios = request.getParameter("comentarios");
        String idEntidadDeSalud = request.getParameter("idEntidadDeSalud");
        String usuario = request.getParameter("usuario");

        try {
            int id = Integer.parseInt(idStr);
            
            // Validar parámetros requeridos
            if (descripcion == null || descripcion.isEmpty() || 
                estado == null || estado.isEmpty() ||
                fechaInicio == null || fechaInicio.isEmpty()) {
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Todos los campos requeridos: descripcion, estado, fechaInicio"));
                return;
            }
            int idEntidad = Integer.parseInt(idEntidadDeSalud);
            int idUsuario = Integer.parseInt(usuario);
            TratamientoDto tratamientoDto = new TratamientoDto(id, descripcion, new Date(), new Date(), estado, idEntidad, idUsuario, comentarios);
            tratamientoService.actualizarTratamiento(id, tratamientoDto);

            response.getWriter().write(gson.toJson("Tratamiento actualizado con éxito"));
            
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de tratamiento inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al actualizar tratamiento: " + e.getMessage()));
        }
    }

    // Acción para eliminar un tratamiento
    private void eliminarTratamiento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");

        try {
            int id = Integer.parseInt(idStr);
            tratamientoService.eliminarTratamiento(id);

            response.getWriter().write(gson.toJson("Tratamiento eliminado con éxito"));
            
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de tratamiento inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al eliminar tratamiento: " + e.getMessage()));
        }
    }

    // Acción para buscar un tratamiento por nombre
    private void buscarTratamientoPorNombre(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nombre = request.getParameter("nombre");
        
        if (nombre == null || nombre.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro nombre es requerido"));
            return;
        }
        
        try {
            List<TratamientoDto> tratamientos = tratamientoService.buscarTratamientoPorNombre(nombre);
            response.getWriter().write(gson.toJson(tratamientos));
            
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al buscar tratamientos por nombre: " + e.getMessage()));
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