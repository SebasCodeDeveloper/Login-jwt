package com.login.authenticator.repository;

import com.login.authenticator.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad User.
 * Proporciona métodos de acceso a datos para la gestión de usuarios en la base de datos.
 * Utiliza UUID como identificador único para mayor seguridad.
 * * @author SebasCodeDev
 */
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Busca un usuario en la base de datos por su dirección de correo electrónico.
     * Es fundamental para el proceso de carga de detalles de usuario (UserDetailsService).
     * * @param email correo electrónico del usuario.
     * @return un Optional que contiene al usuario si se encuentra, o vacío si no.
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica si ya existe un registro con el email proporcionado.
     * Se utiliza durante el registro para evitar duplicados.
     * * @param email correo electrónico a validar.
     *
     * @return true si el email ya existe, false en caso contrario.
     */
    boolean existsByEmail(String email);
}