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
import modelo.CampañaDto;
import servicio.CampañaServicio;
import servicio.implementacion.CampañaServicioImplementacion;

/**
 *
 * @author Steven
 */
@WebServlet(name = "CampañaServlet", urlPatterns = {"/campanias"})
public class CampañaServlet extends HttpServlet {
    private final CampañaServicio servicio = new CampañaServicioImplementacion();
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
            out.println("<title>Servlet CampañaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CampañaServlet at " + request.getContextPath() + "</h1>");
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
            case "listar" -> listarCampañas(request, response);
            case "ver" -> verCampaña(request, response);
            default -> listarCampañas(request, response);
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
        if (action == null){
            action = "";
        }

        switch (action.trim()) {
            case "crear" -> crearCampaña(request, response);
            case "finalizar" -> finalizarCampaña(request, response);
            default -> response.sendRedirect("CampañaServlet?action=listar");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Campaña Servlet";
    }// </editor-fold>

    
    private void listarCampañas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<CampañaDto> campañas = servicio.getAll();
        String json = new Gson().toJson(campañas);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(json);
    }

    private void verCampaña(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        CampañaDto campaña = servicio.getById(id);
        if (campaña != null) {
            String json = new Gson().toJson(campaña);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(json);
        } else {
            response.sendRedirect("CampañaServlet?action=listar");
        }
    }

    private void crearCampaña(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        int idDonatario = Integer.parseInt(request.getParameter("idUsuario"));
        Date fechaInicio = new Date();

        CampañaDto nuevaCampaña = new CampañaDto(0, idDonatario, titulo, descripcion, "ACTIVADA", fechaInicio,null);
        boolean creada = servicio.save(nuevaCampaña);

        if (creada) {
            request.setAttribute("mensaje", "Campaña creada exitosamente");
        } else {
            request.setAttribute("error", "No se pudo crear la campaña");
        }

        listarCampañas(request, response);
    }

    private void finalizarCampaña(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        boolean finalizada = servicio.finish(id);

        if (finalizada) {
            request.setAttribute("mensaje", "Campaña finalizada correctamente");
        } else {
            request.setAttribute("error", "No se pudo finalizar la campaña");
        }

        listarCampañas(request, response);
    }
}
