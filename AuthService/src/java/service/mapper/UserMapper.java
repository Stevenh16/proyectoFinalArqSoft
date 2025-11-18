/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.mapper;

import model.User;
import service.dto.UserAuthDTOout;
import service.dto.UserDTOin;
import service.dto.UserDTOout;

/**
 *
 * @author lion
 */
public class UserMapper {
    
    public static User dtoToEntity(UserDTOin userDto) {
        return new User(
            -1,
            userDto.username(),
            userDto.password(),
            userDto.salt(),
            RoleMapper.dtoToEntity(userDto.role())
        );
    }
    
    public static UserDTOout entityToDto(User user) {
        return new UserDTOout(
                user.getId(),
                user.getUsername(),
                RoleMapper.entityToDto(user.getRole())
        );
    }
    
    public static UserAuthDTOout entityToDtoAuth(User user) {
        return new UserAuthDTOout(
                user.getUsername(),
                user.getHashedPassword(),
                user.getSalt(),
                RoleMapper.entityToDto(user.getRole())
        );
    }
}
