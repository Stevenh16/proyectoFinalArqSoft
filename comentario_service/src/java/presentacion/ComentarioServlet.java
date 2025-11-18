package presentacion;

import servicio.service.ComentarioService;
import servicio.serviceImpl.ComentarioServiceImpl;
import dto.ComentarioDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.time.LocalDate;
import java.util.Date;

@WebServlet(name = "ComentarioServlet", urlPatterns = {"/ComentarioServlet"})
public class ComentarioServlet extends HttpServlet {

    private final ComentarioService comentarioService;
    private final Gson gson;

    // Constructor
    public ComentarioServlet() throws SQLException {
        this.comentarioService = new ComentarioServiceImpl();
        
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
                case "guardar" -> guardarComentario(request, response);
                case "listarTodos" -> listarTodosComentarios(request, response);
                case "buscarPorId" -> buscarComentarioPorId(request, response);
                case "actualizar" -> actualizarComentario(request, response);
                case "eliminar" -> eliminarComentario(request, response);
                case "buscarPorCampaña" -> buscarComentariosPorCampaña(request, response);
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

    // Acción para guardar un comentario
    private void guardarComentario(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String contenido = request.getParameter("contenido");
        String campañaIdStr = request.getParameter("campañaId");
        String usuarioIdStr = request.getParameter("usuarioId");

        try {
            // Validar parámetros requeridos
            if (contenido == null || contenido.isEmpty() || 
                campañaIdStr == null || campañaIdStr.isEmpty() || 
                usuarioIdStr == null || usuarioIdStr.isEmpty()) {
                
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("Todos los campos son requeridos"));
                return;
            }

            int campañaId = Integer.parseInt(campañaIdStr);
            int usuarioId = Integer.parseInt(usuarioIdStr);
            
            ComentarioDto comentarioDto = new ComentarioDto(
                0,
                contenido,
                new Date(),
                null,
                "ACTIVO", // estado actualizado
                campañaId
            );            

            comentarioService.guardar(comentarioDto);
            
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().write(gson.toJson("Comentario creado con éxito"));
            
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de campaña o usuario inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al guardar comentario: " + e.getMessage()));
        }
    }

    // Acción para listar todos los comentarios
    private void listarTodosComentarios(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            List<ComentarioDto> comentarios = comentarioService.listarTodos();
            response.getWriter().write(gson.toJson(comentarios));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al listar comentarios: " + e.getMessage()));
        }
    }

    // Acción para buscar comentario por ID
    private void buscarComentarioPorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro id es requerido"));
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            ComentarioDto comentario = comentarioService.buscarPorId(id);
            
            if (comentario != null) {
                response.getWriter().write(gson.toJson(comentario));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(gson.toJson("Comentario no encontrado"));
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de comentario inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al buscar comentario: " + e.getMessage()));
        }
    }

    // Acción para actualizar un comentario
    private void actualizarComentario(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        String contenido = request.getParameter("contenido");

        try {
            int id = Integer.parseInt(idStr);
            
            if (contenido == null || contenido.isEmpty()) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(gson.toJson("El contenido es requerido"));
                return;
            }

            ComentarioDto comentarioExistente = comentarioService.buscarPorId(id);
            if (comentarioExistente == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(gson.toJson("Comentario no encontrado"));
                return;
            }

            // Crear nuevo DTO con los datos actualizados (los records son inmutables)
            ComentarioDto comentarioActualizado = new ComentarioDto(
                comentarioExistente.id(),
                contenido,
                comentarioExistente.fechaCreacion(),
                new Date(), // fechaActualizacion actualizada
                "EDITADO", // estado actualizado
                comentarioExistente.campaña()
            );

            boolean actualizado = comentarioService.actualizar(comentarioActualizado);
            
            if (actualizado) {
                response.getWriter().write(gson.toJson("Comentario actualizado con éxito"));
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write(gson.toJson("Error al actualizar comentario"));
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de comentario inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al actualizar comentario: " + e.getMessage()));
        }
    }

    // Acción para eliminar un comentario
    private void eliminarComentario(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");

        try {
            int id = Integer.parseInt(idStr);
            boolean eliminado = comentarioService.eliminar(id);
            
            if (eliminado) {
                response.getWriter().write(gson.toJson("Comentario eliminado con éxito"));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write(gson.toJson("Comentario no encontrado"));
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de comentario inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al eliminar comentario: " + e.getMessage()));
        }
    }

    // Acción para buscar comentarios por campaña
    private void buscarComentariosPorCampaña(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String campañaIdStr = request.getParameter("campañaId");
        
        if (campañaIdStr == null || campañaIdStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("El parámetro campañaId es requerido"));
            return;
        }
        
        try {
            int campañaId = Integer.parseInt(campañaIdStr);
            List<ComentarioDto> comentarios = comentarioService.buscarPorCampaña(campañaId);
            response.getWriter().write(gson.toJson(comentarios));
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(gson.toJson("ID de campaña inválido"));
        } catch (IOException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write(gson.toJson("Error al buscar comentarios por campaña: " + e.getMessage()));
        }
    }
    // Acción para buscar comentarios por usuario

    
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