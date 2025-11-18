/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import service.dto.RoleDTO;

/**
 *
 * @author lion
 */
public interface RoleService {
    public RoleDTO findByName(String role) throws Exception; 
}
