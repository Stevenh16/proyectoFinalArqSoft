/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service.dto;

/**
 *
 * @author lion
 */
public record UserDTOin (
    String username,
    String password,
    String salt,
    RoleDTO role
){}