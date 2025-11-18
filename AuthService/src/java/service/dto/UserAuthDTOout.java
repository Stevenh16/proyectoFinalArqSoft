/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package service.dto;

/**
 *
 * @author lion
 */
public record UserAuthDTOout(
    String username,
    String hashedPassword,
    String salt,
    RoleDTO role
){}
