/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.implement;

import java.util.ArrayList;
import java.util.List;
import model.User;
import persistence.dao.UserDAO;
import service.UserService;
import service.dto.UserAuthDTOout;
import service.dto.UserDTOin;
import service.dto.UserDTOout;
import service.mapper.UserMapper;

/**
 *
 * @author lion
 */
public class UserServiceImpl implements UserService {
    private final UserDAO userDAO;
    
    public UserServiceImpl() {
        userDAO = UserDAO.getInstance();
    }

    @Override
    public UserDTOout save(UserDTOin user) throws Exception {
        return UserMapper.entityToDto(
                userDAO.insert(UserMapper.dtoToEntity(user))
                .get()
        );
    }

    @Override
    public UserDTOout findByUsername(String username) throws Exception {
        return UserMapper.entityToDto(
                userDAO.findByUsername(username).get()
        );
    }

    @Override
    public List<UserDTOout> listAll() throws Exception {
        ArrayList<UserDTOout> usersOut = new ArrayList<>();
        for(User u : userDAO.listAll()) {
            usersOut.add(UserMapper.entityToDto(u));
        }
        return usersOut;
    }

    @Override
    public UserDTOout update(UserDTOin user) throws Exception {
        return UserMapper.entityToDto(
                userDAO.update(UserMapper.dtoToEntity(user))
                .get()
        );
    }
    
    @Override
    public boolean delete(int id) throws Exception {
        return userDAO.delete(id);
    }
    
    @Override
    public UserAuthDTOout findToAuth(String username) throws Exception{
        return UserMapper.entityToDtoAuth(
                userDAO.findByUsername(username)
                .get()
        );
    }
    
    @Override
    public boolean updatePassword(String username, String hashedPassword, String salt) throws Exception {
        return userDAO.updatePassword(username, hashedPassword, salt);
    }
    
    @Override
    public boolean isUsernameTaken(String username) throws Exception{
        return userDAO.isUsernameTaken(username);
    }
}
