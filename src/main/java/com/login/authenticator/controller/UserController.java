package com.login.authenticator.controller;

import com.login.authenticator.model.AuthResponse;
import com.login.authenticator.model.LoginRequest;
import com.login.authenticator.model.RegisterRequest;
import com.login.authenticator.repository.UserRepository;
import com.login.authenticator.security.JwtUtil;
import com.login.authenticator.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación que gestiona el acceso y registro de usuarios.
 * Proporciona endpoints REST para la generación y validación de tokens JWT.
 * * @author SebasCodeDev
 */
@RestController
@CrossOrigin(origins = "*") // Permite el acceso desde el frontend (CORS)
@RequestMapping("/auth")     // Ruta base para los procesos de autenticación
public class UserController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    /**
     * Autentica a un usuario existente y genera un token JWT.
     * * @param loginRequest DTO que contiene las credenciales (email y password).
     * @return ResponseEntity con el objeto AuthResponse que incluye el JWT y datos del usuario.
     * @author SebasCodeDev
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest loginRequest){
        // Delega la validación y generación del token al servicio de usuarios
        AuthResponse authResponse = userService.login(loginRequest);
        return ResponseEntity.ok(authResponse);
    }

    /**
     * Registra un nuevo usuario en la base de datos y realiza un login automático.
     * Al finalizar con éxito, el usuario recibe su token de acceso de inmediato.
     * * @param request DTO con la información de registro (name, email, password).
     * @return ResponseEntity con el AuthResponse tras el registro exitoso.
     * @author SebasCodeDev
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest request) {

        // 1. Procesa el guardado del usuario con la contraseña encriptada
        userService.registerNewUser(request);

        // 2. Realiza el login automático para devolver el token JWT al frontend
        LoginRequest loginRequest = new LoginRequest(request.getEmail(), request.getPassword());
        AuthResponse authResponse = userService.login(loginRequest);

        return ResponseEntity.ok(authResponse);
    }
}