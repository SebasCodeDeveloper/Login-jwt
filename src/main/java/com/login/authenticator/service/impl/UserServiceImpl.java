package com.login.authenticator.service.impl;

import com.login.authenticator.entity.User;
import com.login.authenticator.exception.UserException;
import com.login.authenticator.model.AuthResponse;
import com.login.authenticator.model.LoginRequest;
import com.login.authenticator.model.RegisterRequest;
import com.login.authenticator.model.UserSafeDto;
import com.login.authenticator.repository.UserRepository;
import com.login.authenticator.security.JwtUtil;
import com.login.authenticator.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Implementación de los servicios de usuario.
 * Gestiona la lógica de negocio para la autenticación y el registro de nuevos usuarios,
 * asegurando la integridad de los datos y la seguridad de las credenciales.
 * * @author SebasCodeDev
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * Procesa la autenticación de un usuario.
     * Valida las credenciales contra el AuthenticationManager y genera un token JWT
     * junto con la información segura del usuario (UserSafeDto).
     * * @param loginRequest DTO con email y contraseña.
     *
     * @return AuthResponse conteniendo el token de acceso y datos del usuario.
     * @throws UserException si las credenciales son inválidas o el usuario no existe.
     */
    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        try {
            // Intento de autenticación oficial de Spring Security
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            log.error("Fallo de autenticación para: {}", loginRequest.getEmail());
            throw new UserException("Invalid credentials", UserException.Type.INVALID_CREDENTIALS);
        }

        // Recuperación de detalles del usuario para la generación del token
        UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getEmail());

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserException("User not found", UserException.Type.NOT_FOUND));

        // Generación de la respuesta de seguridad
        String token = jwtUtil.generateToken(userDetails.getUsername());
        UserSafeDto safeUser = new UserSafeDto(user.getName(), user.getEmail());

        return new AuthResponse(safeUser, token);
    }

    /**
     * Crea un nuevo registro de usuario en el sistema.
     * Realiza validaciones de duplicidad y encripta la contraseña antes de persistir.
     *
     * @param request Datos de registro (nombre, email, password).
     * @return La entidad User persistida.
     * @throws UserException si el email ya se encuentra registrado.
     */
    @Override
    public User registerNewUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Intento de registro con email duplicado: {}", request.getEmail());
            throw new UserException(
                    request.getEmail() + " is already registered",
                    UserException.Type.EMAIL_IN_USE
            );
        }

        // Creación y mapeo de la entidad
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        // Hash de la contraseña mediante BCrypt
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);
    }
}