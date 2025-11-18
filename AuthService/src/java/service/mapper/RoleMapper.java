/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.mapper;

import model.Role;
import service.dto.RoleDTO;

/**
 *
 * @author lion
 */
public class RoleMapper {
    public static Role dtoToEntity(RoleDTO roleDto) {
        return new Role(
                roleDto.id() != -1 ? roleDto.id() : -1,
                roleDto.name(),
                roleDto.description()
        );
    }
    
    public static RoleDTO entityToDto(Role role) {
        return new RoleDTO(
                role.getId(),
                role.getName(),
                role.getDescription()
        );
    }
}
