/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import modelo.DonacionDto;
import servicio.DonacionServicio;
import servicio.implementacion.DonacionServicioImplementacion;

/**
 *
 * @author Steven
 */
@WebServlet(name = "DonacionServlet", urlPatterns = {"/DonacionServlet"})
public class DonacionServlet extends HttpServlet {
    private final DonacionServicio donacionServicio = new DonacionServicioImplementacion();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet DonacionServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet DonacionServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "listar";

        switch (action) {
            case "listar" -> listarDonaciones(request, response);
            case "ver" -> verDonacion(request, response);
            case "listarPorCampaña" -> listarPorCampaña(request, response);
            default -> response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "crear" -> crearDonacion(request, response);
            default -> response.sendRedirect("DonacionServlet?action=listar");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Donacion Servlet";
    }// </editor-fold>

    private void listarDonaciones(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<DonacionDto> donaciones = donacionServicio.getAll();
        String json = new Gson().toJson(donaciones);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(json);
    }

    private void listarPorCampaña(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int idCampaña = Integer.parseInt(request.getParameter("idCampaña"));
            List<DonacionDto> donaciones = donacionServicio.getAllByIdCampaña(idCampaña);
            String json = new Gson().toJson(donaciones);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(json);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "El parámetro idCampaña es inválido o falta.");
        }
    }

    private void verDonacion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            DonacionDto donacion = donacionServicio.getById(id);

            if (donacion != null) {
                String json = new Gson().toJson(donacion);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write(json);
            } else {
                response.sendRedirect("DonacionServlet?action=listar");
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de donación inválido.");
        }
    }

    private void crearDonacion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");
        String cantidad = request.getParameter("cantidad");
        int idCampaña = Integer.parseInt(request.getParameter("idCampaña"));
        int idUsuario = Integer.parseInt(request.getParameter("idDonante"));
        Date date = new Date();

        getServletContext().log("ID CAMPAÑA: " + idCampaña);
        getServletContext().log("ID USUARIO: " + idUsuario);
        

        DonacionDto donacion = new DonacionDto(
                0,
                idCampaña,
                idUsuario,
                tipo,
                cantidad,
                date 
        );

        boolean creada = donacionServicio.save(donacion);

        if (creada) {
            request.setAttribute("mensaje", "Donación registrada correctamente.");
        } else {
            request.setAttribute("error", "No se pudo registrar la donación.");
        }

        listarDonaciones(request, response);
    }
}
