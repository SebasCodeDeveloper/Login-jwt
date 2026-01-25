package com.login.authenticator.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Objeto de Transferencia de Datos (DTO) para la solicitud de inicio de sesión.
 * Encapsula las credenciales necesarias para autenticar a un usuario en el sistema.
 * * @author SebasCodeDev
 * @since 2026-01-25
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    /**
     * Correo electrónico del usuario.
     * Debe ser un campo obligatorio y se utiliza como identificador principal.
     */
    @NotBlank(message = "Email is required")
    private String email;

    /**
     * Contraseña del usuario en texto plano enviada desde el cliente.
     * Validada posteriormente contra el hash almacenado en la base de datos.
     */
    @NotBlank(message = "Password is required")
    private String password;
}