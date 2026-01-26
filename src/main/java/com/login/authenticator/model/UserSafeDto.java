package com.login.authenticator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Objeto de Transferencia de Datos (DTO) para la exposición segura de usuarios.
 * Se utiliza para proyectar únicamente los datos públicos del usuario,
 * evitando la fuga de información sensible como contraseñas, roles internos o IDs.
 * * @author SebasCodeDev
 * @since 2026-01-25
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSafeDto {

    /**
     * Nombre completo o alias del usuario para visualización en el perfil.
     */
    private String name;

    /**
     * Correo electrónico del usuario, utilizado como identificador público.
     */
    private String email;
}