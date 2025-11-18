/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.implement;

import service.AuthService;
import service.dto.RoleDTO;
import service.dto.UserAuthDTOout;
import service.dto.UserDTOin;
import service.dto.UserDTOout;
import util.PasswordUtil;

/**
 *
 * @author lion
 */
public class AuthServiceImpl implements AuthService {

    private final UserServiceImpl userService;
    private final RoleServiceImpl roleService;

    public AuthServiceImpl() {
        this.userService = new UserServiceImpl();
        this.roleService = new RoleServiceImpl();
    }

    @Override
    public UserDTOout register(String username, String password, String rol) throws Exception {
        if (userService.isUsernameTaken(username)) {
            throw new IllegalStateException("El usuario ya existe.");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }

        PasswordData pwd = createHashedPassword(password);
        System.out.println(rol);
        RoleDTO role = roleService.findByName(rol); 

            UserDTOout u = userService.save(
                    new UserDTOin(username, pwd.hash, pwd.salt, role));

            System.out.println("[/AuthService] " + u.toString());

        return u;
    }

    @Override
    public boolean authenticate(String username, String password) throws Exception {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es inválido.");
        }

        UserAuthDTOout user = userService.findToAuth(username);
        if (user == null) {
            throw new SecurityException("El usuario no existe.");
        }

        String hash = PasswordUtil.hashPassword(password, user.salt());
        if (!hash.equals(user.hashedPassword())) {
            throw new SecurityException("Credenciales incorrectas.");
        }

        return true;
    }

    @Override
    public boolean updatePassword(String username, String oldPassword, String newPassword) throws Exception {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es inválido.");
        }

        if (oldPassword == null || newPassword == null) {
            throw new IllegalArgumentException("Las contraseñas no pueden ser nulas.");
        }

        if (oldPassword.equals(newPassword)) {
            throw new IllegalArgumentException("La nueva contraseña no puede ser igual a la anterior.");
        }

        UserAuthDTOout userOut = userService.findToAuth(username);
        if (userOut == null) {
            throw new IllegalStateException("El usuario no existe.");
        }

        String oldHash = PasswordUtil.hashPassword(oldPassword, userOut.salt());
        if (!oldHash.equals(userOut.hashedPassword())) {
            throw new SecurityException("La contraseña actual es incorrecta.");
        }

        PasswordData pwd = createHashedPassword(newPassword);

        return userService.updatePassword(username, pwd.hash, pwd.salt);
    }

    private static class PasswordData {
        final String hash;
        final String salt;
        PasswordData(String hash, String salt) {
            this.hash = hash;
            this.salt = salt;
        }
    }

    private PasswordData createHashedPassword(String password) throws Exception {
        String salt = PasswordUtil.generateSalt();
        String hash = PasswordUtil.hashPassword(password, salt);
        return new PasswordData(hash, salt);
    }
}
