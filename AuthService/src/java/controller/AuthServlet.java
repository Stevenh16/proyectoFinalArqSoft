/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import service.implement.AuthServiceImpl;
import com.google.gson.Gson;
import service.dto.JsonResponseDTO;
import service.dto.UserDTOout;


/**
 *
 * @author lion
 */

public class AuthServlet extends HttpServlet {
    private final AuthServiceImpl authService = new AuthServiceImpl();
    private final Gson gson = new Gson();
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        JsonResponseDTO json = new JsonResponseDTO(false, "Use POST to access this endpoint.");
        response.getWriter().write(gson.toJson(json));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            if ("register".equals(action)) {
                String rol = request.getParameter("rol");
                System.out.println(rol);
                UserDTOout userRes = authService.register(username, password, rol);
                boolean success = userRes != null;
                
                JsonResponseDTO json;
                json = new JsonResponseDTO(success,
                        success ? "Usuario registrado correctamente. " + userRes.toString()
                                : "El usuario ya existe.");

                response.getWriter().write(gson.toJson(json));
                return;
            }

            if ("login".equals(action)) {
                boolean success = authService.authenticate(username, password);
                JsonResponseDTO json = new JsonResponseDTO(success,
                        success ? "Bienvenido, " + username : "Credenciales incorrectas.");

                response.getWriter().write(gson.toJson(json));
                return;
            }
            
            if ("updatePassword".equals(action)) {
                String oldPassword = request.getParameter("oldPassword");
                String newPassword = request.getParameter("newPassword");

                boolean success = authService.updatePassword(username, oldPassword, newPassword);

                JsonResponseDTO json = new JsonResponseDTO(
                        success,
                        success ? "Contraseña actualizada correctamente." : "Credenciales incorrectas o usuario inexistente."
                );

                response.getWriter().write(gson.toJson(json));
                return;
            }

            JsonResponseDTO json = new JsonResponseDTO(false, "Acción no reconocida.");
            response.getWriter().write(gson.toJson(json));

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JsonResponseDTO errorJson = new JsonResponseDTO(false, e.getMessage());
            response.getWriter().write(gson.toJson(errorJson));
            System.out.println(e.getMessage());
        }
    }
}
