package presentacion;
import dto.VerificacionDto;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import servicio.service.VerificacionService;
import servicio.serviceImpl.VerificacionServiceImpl;

@WebServlet(name = "VerificacionServlet", urlPatterns = {"/VerificacionServlet"})
public class VerificacionServlet extends HttpServlet {

    private final VerificacionService verificacionService;
    private final Gson gson;

    public VerificacionServlet() throws SQLException {
        this.verificacionService = new VerificacionServiceImpl("postgre");
        this.gson = new Gson();
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        System.out.println("Acción recibida: " + action);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            switch (action) {
                case "guardar" -> guardarVerificacion(request, response);
                case "listarTodos" -> listarTodasVerificaciones(request, response);
                case "buscarPorId" -> buscarPorId(request, response);
                case "buscarPorCampaña" -> buscarPorCampaña(request, response);
                case "actualizar" -> actualizarVerificacion(request, response);
                case "eliminar" -> eliminarVerificacion(request, response);

                default -> {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().write(gson.toJson("Acción no reconocida: " + action));
                }
            }
                    } catch (IOException e) {
            response.setStatus(500);
            response.getWriter().write(gson.toJson("Error interno: " + e.getMessage()));
        }
    }
    private void guardarVerificacion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String campañaIdStr = request.getParameter("campañaId");
        String usuarioIdStr = request.getParameter("usuarioId");
        String comentario = request.getParameter("comentario");
        if (campañaIdStr == null || usuarioIdStr == null) {
            response.setStatus(400);
            response.getWriter().write(gson.toJson("Los parámetros campañaId y usuarioId son requeridos"));
            return;
        }
        try {
            int campañaId = Integer.parseInt(campañaIdStr);
            int usuarioId = Integer.parseInt(usuarioIdStr);
            VerificacionDto dto = new VerificacionDto(
                0,
                campañaId,
                usuarioId,
                null,
                null,
                "ACTIVO",
                comentario
            );
            verificacionService.guardar(dto);
            response.setStatus(201);
            response.getWriter().write(gson.toJson("Verificación creada con éxito"));
        } catch (NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write(gson.toJson("ID inválido"));
        }
    }
    private void listarTodasVerificaciones(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<VerificacionDto> list = verificacionService.listarTodos();
        response.getWriter().write(gson.toJson(list));
    }
    private void buscarPorId(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        try {
            int id = Integer.parseInt(idStr);
            VerificacionDto dto = verificacionService.buscarPorId(id);
            if (dto != null)
                response.getWriter().write(gson.toJson(dto));
            else {
                response.setStatus(404);
                response.getWriter().write(gson.toJson("Verificación no encontrada"));
            }
        } catch (IOException | NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write("ID inválido");
        }
    }
    private void actualizarVerificacion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idStr = request.getParameter("id");
        String comentario = request.getParameter("comentario");
        try {
            int id = Integer.parseInt(idStr);
            VerificacionDto existente = verificacionService.buscarPorId(id);
            if (existente == null) {
                response.setStatus(404);
                response.getWriter().write(gson.toJson("Verificación no encontrada"));
                return;
            }
            VerificacionDto actualizado = new VerificacionDto(
                existente.id(),
                existente.campaña(),
                existente.usuario(),
                existente.fechaVerificacion(),
                new Date(),
                "EDITADO",
                comentario
            );
            boolean ok = verificacionService.actualizar(actualizado);
            if (ok)
                response.getWriter().write(gson.toJson("Verificación actualizada"));
            else {
                response.setStatus(500);
                response.getWriter().write(gson.toJson("No se pudo actualizar"));
            }
        } catch (IOException | NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write("ID inválido");
        }
    }
    private void eliminarVerificacion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean ok = verificacionService.eliminar(id);
            if (ok)
                response.getWriter().write(gson.toJson("Verificación eliminada"));
            else {
                response.setStatus(404);
                response.getWriter().write(gson.toJson("Verificación no encontrada"));
            }
        } catch (IOException | NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write("ID inválido");
        }
    }
    private void buscarPorCampaña(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int campañaId = Integer.parseInt(request.getParameter("campañaId"));
        response.getWriter().write(gson.toJson(verificacionService.buscarPorCampaña(campañaId)));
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
