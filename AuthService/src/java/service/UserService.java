/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import java.util.List;
import service.dto.UserAuthDTOout;
import service.dto.UserDTOin;
import service.dto.UserDTOout;

/**
 *
 * @author lion
 */
public interface UserService {
    public UserDTOout save(UserDTOin user) throws Exception;
    public UserDTOout findByUsername(String username) throws Exception;
    public List<UserDTOout> listAll() throws Exception;
    public UserDTOout update(UserDTOin user) throws Exception;
    public boolean delete(int id) throws Exception;
    public UserAuthDTOout findToAuth(String username) throws Exception;
    public boolean updatePassword(String username, String hashedPassword, String salt) throws Exception;
    public boolean isUsernameTaken(String username) throws Exception;
}
