package com.login.authenticator.service;

import com.login.authenticator.entity.User;
import com.login.authenticator.model.AuthResponse;
import com.login.authenticator.model.LoginRequest;
import com.login.authenticator.model.RegisterRequest;

/**
 * Interfaz de servicio para la gestión de usuarios y seguridad.
 * Define las operaciones permitidas para el registro de cuentas nuevas
 * y la autenticación de usuarios existentes mediante JWT.
 * * @author SebasCodeDev
 */
public interface UserService {


    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param request los datos de registro del usuario
     * @return el usuario registrado
     */
    User registerNewUser(RegisterRequest request);

    /**
     * Autentica un suario en el sistema
     *
     * @param loginRequest los datos de autenticación del usuario
     * @return AuthResponse
     */
    AuthResponse login(LoginRequest loginRequest);

}
