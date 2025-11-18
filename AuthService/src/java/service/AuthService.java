/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import service.dto.UserDTOout;

/**
 *
 * @author lion
 */
public interface AuthService {
    public UserDTOout register(String username, String password, String rol) throws Exception;
    public boolean authenticate(String username, String password) throws Exception;
    public boolean updatePassword(String username, String oldPassword, String password) throws Exception;
}
