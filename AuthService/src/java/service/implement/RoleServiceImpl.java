/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.implement;

import persistence.dao.RoleDAO;
import service.RoleService;
import service.dto.RoleDTO;
import service.mapper.RoleMapper;

/**
 *
 * @author lion
 */
public class RoleServiceImpl implements RoleService {
    private final RoleDAO roleDAO;
    
    public RoleServiceImpl() {
        roleDAO = RoleDAO.getInstance();
    }

    @Override
    public RoleDTO findByName(String role) throws Exception {
        return RoleMapper.entityToDto(roleDAO.findByName(role).get());
    }
    
}
