package com.login.authenticator.service.impl;

import com.login.authenticator.entity.User;
import com.login.authenticator.model.LoginDto;
import com.login.authenticator.repository.UserRepository;
import com.login.authenticator.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder; // Asegúrate de tener esta importación
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Agregado para AUTH-8

    // Inyección por constructor respetando tu estilo
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginDto create(LoginDto rq) {
        /*
         * Busca un usuario con el mismo email
         */
        Optional<User> usuarioExistente = userRepository.findByEmail(rq.getEmail());

        // Si el usuario ya existe, se detiene el proceso
        if (usuarioExistente.isPresent()) {
            throw new RuntimeException("Ya hay un usuario creado con este correo");
        }

        // Crea entidad User y mapear datos desde el DTO
        User user = new User();
        user.setName(rq.getName());
        user.setEmail(rq.getEmail());

        // --- CAMBIO PARA AUTH-8 ---
        // Encriptamos el password que viene en el DTO antes de setearlo en la entidad
        String passwordEncriptada = passwordEncoder.encode(rq.getPassword());
        user.setPassword(passwordEncriptada);
        // --------------------------

        // Guarda el usuario en la base de datos
        User userSaved = userRepository.save(user);

        // Crea el DTO de respuesta
        LoginDto userDto = new LoginDto();
        userDto.setName(userSaved.getName());
        userDto.setEmail(userSaved.getEmail());

        return userDto;
    }
}