package com.login.authenticator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Objeto de Transferencia de Datos (DTO) para la respuesta de autenticación.
 * Se utiliza para enviar de vuelta al cliente la información básica del usuario
 * y el token JWT generado tras un login o registro exitoso.
 * * @author SebasCodeDev
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    /**
     * Información segura del usuario (nombre y email).
     * Excluye datos sensibles como la contraseña o el ID interno.
     */
    private UserSafeDto user;

    /**
     * Token de acceso JWT firmado para ser utilizado en peticiones subsecuentes.
     */
    private String token;
}