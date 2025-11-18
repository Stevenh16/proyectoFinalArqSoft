/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence.dao;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Role;
import persistence.ConnectionDB;

/**
 *
 * @author lion
 */
public class RoleDAO {
    private final Connection connection;
    private static RoleDAO instance;
    
    private RoleDAO() {
        this.connection = ConnectionDB.getInstance().getConexion();
    }
    
    public static RoleDAO getInstance() {
        if(instance == null) instance = new RoleDAO();
        return instance;
    }

    public Optional<Role> insert(Role role) throws Exception {
        String sql = "INSERT INTO roles (name, description) "
                     + "VALUES ( ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, role.getName());
            stmt.setString(2, role.getDescription());
            
            int rows = stmt.executeUpdate();
            if (rows == 0) {
                throw new Exception("No se pudo insertar el rol.");
            }

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    role.setId(rs.getInt(1));
                }
            }

            return Optional.of(role);            
        } catch (SQLException e) {
            throw new SQLException("Error insertando rol [/RolDAO]. " 
                    + e.getMessage(), e);
        }
    }
    
    public Optional<Role> findByID(int id) throws Exception {
        Role role = new Role();
        String sql = "SELECT id, name, description FROM roles WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    role.setId(rs.getInt("id"));
                    role.setName(rs.getString("name"));
                    role.setDescription(rs.getString("description"));
                } else {
                    throw new Exception("Rol no encontrado.");
                }
            }
        } catch (SQLException e){
            throw new SQLException("Error buscando rol por id. " + e.getMessage(), e);
        }

        return Optional.of(role);
    }
    
    public Optional<Role> findByName(String name) throws Exception{
        Role role = new Role();
        System.out.println(name);
        String sql = "SELECT id, name, description FROM roles WHERE name = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, name);
        
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                role.setId(rs.getInt("id"));
                role.setName(rs.getString("name"));
                role.setDescription(rs.getString("description"));
            } else {
                throw new Exception("Rol no encontrado");
            }
        } catch (SQLException e){
            throw new Exception("Error buscando rol por nombre. " + e.getMessage(), e);
        }

        return Optional.of(role);
    }
    
    public List<Role> listAll() throws Exception{
        List<Role> roles = new ArrayList<>();

        String sql = "SELECT * FROM roles";

        try (ResultSet rs = connection.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                Role role=  new Role();
                role.setId(rs.getInt("id"));
                role.setName(rs.getString("name"));
                role.setDescription(rs.getString("description"));
                roles.add(role);
            }
        } catch (SQLException e) {
            throw new SQLException("Error al listar roles. " + e.getMessage(), e);
        }

        return roles;
    }
}
