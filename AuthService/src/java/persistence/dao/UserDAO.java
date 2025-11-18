/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Role;
import model.User;
import persistence.ConnectionDB;
import java.sql.PreparedStatement;
import java.util.Optional;

/**
 *
 * @author lion
 */
public class UserDAO {
    private final Connection connection;
    private final RoleDAO roleDAO;
    private static UserDAO instance;
    
    private UserDAO() {
        this.connection = ConnectionDB.getInstance().getConexion();
        this.roleDAO = RoleDAO.getInstance();
    }
    
    public static UserDAO getInstance() {
        if(instance == null) instance = new UserDAO();
        return instance;
    }
    
    public Optional<User> insert(User user) throws Exception {
        String sql = "INSERT INTO users (username, hashed_password, salt, id_role) "
                   + "VALUES (?, ?, ?, ?)";

        
        try (PreparedStatement stmt = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getHashedPassword());
            stmt.setString(3, user.getSalt());
            stmt.setInt(4, user.getRole().getId());

            int rows = stmt.executeUpdate();
            if (rows == 0) {
                throw new Exception("No se pudo insertar el usuario.");
            }

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setId(rs.getInt(1));
                }
            }

            return Optional.of(user);
        } catch (SQLException e) {
            throw new SQLException("Error insertando usuario [/UserDAO]. "
                    + e.getMessage(), e);
        }
    }
    
    public Optional<User> update(User user) throws Exception {
        String sql = "UPDATE users SET username = ?, hashed_password = ?, salt = ?, id_role = ? "
                   + "WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getHashedPassword());
            stmt.setString(3, user.getSalt());
            stmt.setInt(4, user.getRole().getId());
            stmt.setInt(5, user.getId());

            int rows = stmt.executeUpdate();
            if (rows == 0) {
                throw new Exception("No se encontró el usuario para actualizar.");
            }
            return Optional.of(user);
        } catch (SQLException e) {
            throw new SQLException("Error actualizando usuario [/UserDAO]. " 
                    + e.getMessage(), e);
        }
    }

    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM users WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new SQLException("Error eliminando usuario [/UserDAO]. " 
                    + e.getMessage(), e);
        }
    }

    public boolean updatePassword(String username, String hashedPassword, String salt) throws Exception {
        String sql = "UPDATE users SET hashed_password = ?, salt = ? "
               + "WHERE username = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, hashedPassword);
            stmt.setString(2, salt);
            stmt.setString(3, username);

            int rows = stmt.executeUpdate();
            if (rows == 0) {
                throw new Exception("No se encontró el usuario para actualizar.");
            }
            
            return rows > 0;
        } catch (SQLException e) {
            throw new SQLException("Error actualizando contraseña de usuario [/UserDAO]. " 
                    + e.getMessage(), e);
        }
    }

    public Optional<User> findByUsername(String username) throws Exception {
        if (username == null || username.isBlank()) {
            throw new Exception("El username no puede estar vacío.");
        }

        User user = new User();

        String sql = "SELECT id, username, hashed_password, salt, id_role "
                   + "FROM users WHERE username = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setHashedPassword(rs.getString("hashed_password"));
                    user.setSalt(rs.getString("salt"));
                    user.setRole(getRole(rs.getInt("id_role")));
                } else {
                    throw new Exception("Usuario no encontrado");
                }
            }
        } catch (SQLException e) {
            throw new SQLException(
                "Error buscando usuario por username [/UserDAO]. " + e.getMessage(), e
            );
        }
        return Optional.of(user);
    }
    
    public List<User> listAll() throws Exception {
        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try (ResultSet rs = connection.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                User user=  new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setHashedPassword(rs.getString("hashed_password"));
                user.setSalt(rs.getString("salt"));
                user.setRole(getRole(rs.getInt("id_role")));
                users.add(user);
            }
        } catch (SQLException e) {
            throw new SQLException(
                "Error listando usuarios [/UserDAO]. " + e.getMessage(), e
            );
        }

        return users;
    }
    
    private Role getRole(int id) throws Exception{
        return roleDAO.findByID(id).get();
    }

    public boolean isUsernameTaken(String username) throws Exception {
        String query = "SELECT COUNT(*) FROM users WHERE username = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, username);
        
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            int count = rs.getInt(1);
            return count > 0;
        } else {
            return false;
        }
    }
}
