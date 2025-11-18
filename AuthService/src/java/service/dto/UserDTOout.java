/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.dto;

import service.dto.RoleDTO;

/**
 *
 * @author lion
 */
public record UserDTOout (
    int id,
    String username,
    RoleDTO role
){}
