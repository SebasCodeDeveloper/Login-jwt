package com.login.authenticator.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Esto es lo que estaba adentro del otro archivo. Ahora tiene su propio espacio.
public record AuthRequest(
        @NotBlank(message = "El email es obligatorio")
        @Email
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {}